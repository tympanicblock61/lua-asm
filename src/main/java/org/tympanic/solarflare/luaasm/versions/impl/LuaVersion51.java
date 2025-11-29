package org.tympanic.solarflare.luaasm.versions.impl;

import org.tympanic.solarflare.luaasm.LuaHeader;
import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.instructions.lua51.*;
import org.tympanic.solarflare.luaasm.versions.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.visit.LuaVisitor;
import org.tympanic.solarflare.luaasm.visit.versions.Lua51Visitor;

public class LuaVersion51 extends AbstractLuaVersion {
    public static int versionNumber = 0x51;

    int INT_MAX;
    int LUAI_BITSINT;
    int LUAI_UINT32; //byte length
    int LUAI_INT32;
    int LUAI_MAXINT32;
    int LUAI_UMEM;
    int LUAI_MEM;

    // sizes
    public static final int SIZE_C  = 9;
    public static final int SIZE_B  = 9;
    public static final int SIZE_Bx = SIZE_C + SIZE_B;
    public static final int SIZE_A  = 8;
    public static final int SIZE_OP = 6;


    // positions
    public static final int POS_OP = 0;
    public static final int POS_A  = POS_OP + SIZE_OP;
    public static final int POS_C  = POS_A + SIZE_A;
    public static final int POS_B  = POS_C + SIZE_C;
    public static final int POS_Bx = POS_C;

    // limits
    public static final int MAXARG_Bx  = (1 << SIZE_Bx) - 1;
    public static final int MAXARG_sBx = MAXARG_Bx >> 1;

    public static final int MAXARG_A = (1 << SIZE_A) - 1;
    public static final int MAXARG_B = (1 << SIZE_B) - 1;
    public static final int MAXARG_C = (1 << SIZE_C) - 1;

    // RK constants
    public static final int BITRK      = 1 << (SIZE_B - 1);
    public static final int MAXINDEXRK = BITRK - 1;

    // special register
    public static final int NO_REG = MAXARG_A;

    public enum Lua51Opcodes implements Opcode {
        /*----------------------------------------------------------------------*
         * name            args    description                                 *
         *----------------------------------------------------------------------*/
        OP_MOVE,        // A B     R(A) := R(B)
        OP_LOADK,       // A Bx    R(A) := Kst(Bx)
        OP_LOADBOOL,    // A B C   R(A) := (Bool)B; if (C) pc++
        OP_LOADNIL,     // A B     R(A) := ... := R(B) := nil
        OP_GETUPVAL,    // A B     R(A) := UpValue[B]

        OP_GETGLOBAL,   // A Bx    R(A) := Gbl[Kst(Bx)]
        OP_GETTABLE,    // A B C   R(A) := R(B)[RK(C)]

        OP_SETGLOBAL,   // A Bx    Gbl[Kst(Bx)] := R(A)
        OP_SETUPVAL,    // A B     UpValue[B] := R(A)
        OP_SETTABLE,    // A B C   R(A)[RK(B)] := RK(C)

        OP_NEWTABLE,    // A B C   R(A) := {} (size = B,C)

        OP_SELF,        // A B C   R(A+1) := R(B); R(A) := R(B)[RK(C)]

        OP_ADD,         // A B C   R(A) := RK(B) + RK(C)
        OP_SUB,         // A B C   R(A) := RK(B) - RK(C)
        OP_MUL,         // A B C   R(A) := RK(B) * RK(C)
        OP_DIV,         // A B C   R(A) := RK(B) / RK(C)
        OP_MOD,         // A B C   R(A) := RK(B) % RK(C)
        OP_POW,         // A B C   R(A) := RK(B) ^ RK(C)
        OP_UNM,         // A B     R(A) := -R(B)
        OP_NOT,         // A B     R(A) := not R(B)
        OP_LEN,         // A B     R(A) := length of R(B)

        OP_CONCAT,      // A B C   R(A) := R(B).. ... ..R(C)

        OP_JMP,         // sBx     pc += sBx

        OP_EQ,          // A B C   if ((RK(B) == RK(C)) ~= A) then pc++
        OP_LT,          // A B C   if ((RK(B) <  RK(C)) ~= A) then pc++
        OP_LE,          // A B C   if ((RK(B) <= RK(C)) ~= A) then pc++

        OP_TEST,        // A C     if not (R(A) <=> C) then pc++
        OP_TESTSET,     // A B C   if (R(B) <=> C) then R(A) := R(B) else pc++

        OP_CALL,        // A B C   R(A),... := R(A)(R(A+1),...,R(A+B-1))
        OP_TAILCALL,    // A B C   return R(A)(...)
        OP_RETURN,      // A B     return R(A), ... ,R(A+B-2)

        OP_FORLOOP,     // A sBx   R(A)+=R(A+2); if R(A) <?= R(A+1) then {pc+=sBx; R(A+3)=R(A)}
        OP_FORPREP,     // A sBx   R(A)-=R(A+2); pc+=sBx

        OP_TFORLOOP,    // A C     R(A+3),... := R(A)(R(A+1), R(A+2)); if R(A+3) ~= nil then R(A+2)=R(A+3) else pc++
        OP_SETLIST,     // A B C   R(A)[(C-1)*FPF+i] := R(A+i), 1 <= i <= B

        OP_CLOSE,       // A       close all variables in the stack up to (>=) R(A)
        OP_CLOSURE,     // A Bx    R(A) := closure(KPROTO[Bx], R(A), ... ,R(A+n))

        OP_VARARG      // A B     R(A), R(A+1), ..., R(A+B-1) = vararg
    }

    public LuaVersion51() {
        super();
        registerInstructions();
    }

    @Override
    public void setImportantValues(LuaHeader header) {
        INT_MAX = (1 << (header.intSize * 8 - 1)) - 1;

        if (INT_MAX-20 < 32760) {
            LUAI_BITSINT = 16;
        } else if (INT_MAX > 2147483640L) {
            LUAI_BITSINT = 32;
        } else return;

        /*
        #if LUAI_BITSINT >= 32
        #define LUAI_UINT32     unsigned int
        #define LUAI_INT32      int
        #define LUAI_MAXINT32   INT_MAX
        #define LUAI_UMEM       size_t
        #define LUAI_MEM        ptrdiff_t
        #else
        // 16-bit ints //
        #define LUAI_UINT32     unsigned long
        #define LUAI_INT32      long
        #define LUAI_MAXINT32   LONG_MAX
        #define LUAI_UMEM       unsigned long
        #define LUAI_MEM        long
        #endif
         */

        if (LUAI_BITSINT >= 32) {
            LUAI_UINT32 = 4;
            LUAI_INT32 = 4;
            LUAI_MAXINT32 = INT_MAX;
            LUAI_UMEM = header.sizeT;
            //LUAI_MEM =
        } else {
            // do later
        }
    }

    @Override
    public void registerInstructions() {
        this.instruction.register(MoveInstruction.opcode, new MoveInstruction());
        this.instruction.register(LoadConstantInstruction.opcode, new LoadConstantInstruction());
        this.instruction.register(LoadBoolInstruction.opcode, new LoadBoolInstruction());
        this.instruction.register(LoadNilInstruction.opcode, new LoadNilInstruction());
        this.instruction.register(GetUpValueInstruction.opcode, new GetUpValueInstruction());
        this.instruction.register(GetGlobalInstruction.opcode, new GetGlobalInstruction());
        this.instruction.register(GetTableInstruction.opcode, new GetTableInstruction());
        this.instruction.register(SetGlobalInstruction.opcode, new SetGlobalInstruction());
        this.instruction.register(SetUpValueInstruction.opcode, new SetUpValueInstruction());
        this.instruction.register(SetTableInstruction.opcode, new SetTableInstruction());
        this.instruction.register(NewTableInstruction.opcode, new NewTableInstruction());
        this.instruction.register(SelfInstruction.opcode, new SelfInstruction());
        this.instruction.register(AdditionInstruction.opcode, new AdditionInstruction());
        this.instruction.register(SubtractionInstruction.opcode, new SubtractionInstruction());
        this.instruction.register(MultiplicationInstruction.opcode, new MultiplicationInstruction());
        this.instruction.register(DivisionInstruction.opcode, new DivisionInstruction());
        this.instruction.register(ModInstruction.opcode, new ModInstruction());
        this.instruction.register(PowerInstruction.opcode, new PowerInstruction());
        this.instruction.register(UNMInstruction.opcode, new UNMInstruction());
        this.instruction.register(NotInstruction.opcode, new NotInstruction());
        this.instruction.register(LengthInstruction.opcode, new LengthInstruction());
        this.instruction.register(ConCatenationInstruction.opcode, new ConCatenationInstruction());
        this.instruction.register(JumpInstruction.opcode, new JumpInstruction());
        this.instruction.register(EqualInstruction.opcode, new EqualInstruction());
        this.instruction.register(LessThanInstruction.opcode, new LessThanInstruction());
        this.instruction.register(LessThanEqualInstruction.opcode, new LessThanEqualInstruction());
        this.instruction.register(TestInstruction.opcode, new TestInstruction());
        this.instruction.register(TestSetInstruction.opcode, new TestSetInstruction());
        this.instruction.register(CallInstruction.opcode, new CallInstruction());
        this.instruction.register(TailCallInstruction.opcode, new TailCallInstruction());
        this.instruction.register(ReturnInstruction.opcode, new ReturnInstruction());
        this.instruction.register(ForLoopInstruction.opcode, new ForLoopInstruction());
        this.instruction.register(ForPrepInstruction.opcode, new ForPrepInstruction());
        this.instruction.register(TForLoopInstruction.opcode, new TForLoopInstruction());
        this.instruction.register(SetListInstruction.opcode, new SetListInstruction());
        this.instruction.register(CloseInstruction.opcode, new CloseInstruction());
        this.instruction.register(ClosureInstruction.opcode, new ClosureInstruction());
        this.instruction.register(VarArgInstruction.opcode, new VarArgInstruction());
    }

    @Override
    public Class<? extends Enum<? extends Opcode>> getOpcodes() {
        return Lua51Opcodes.class;
    }

    @Override
    public Opcode getOpcode(int instruction) {
        int idx = getOpcodeIndex(instruction);

        Opcode[] vals = LuaVersion51.Lua51Opcodes.values();
        if (idx >= vals.length) {
            throw new IllegalArgumentException("Opcode index out of range: " + idx);
        }
        return vals[idx];
    }

    @Override
    public int getVersionNumber() {
        return LuaVersion51.versionNumber;
    }

    @Override
    public void dispatchToVersionVisitor(LuaVisitor visitor, Instruction instruction) {
        if (visitor instanceof Lua51Visitor vi) {
            switch ((Lua51Opcodes) instruction.getOpcode()) {
                case OP_MOVE -> vi.visitMOVE((MoveInstruction) instruction);
                case OP_GETGLOBAL -> vi.visitGETGLOBAL((GetGlobalInstruction) instruction);
                case OP_LOADK -> vi.visitLOADK((LoadConstantInstruction) instruction);
            }
        }
    }

    // mask helpers
    private static int mask1(int n, int p) { return ((~(~0 << n)) << p); }
    private static int mask0(int n, int p) { return ~mask1(n, p); }



    // GET opcode + args
    public static int getOpcodeIndex(int i) { return (i >>> POS_OP) & ((1 << SIZE_OP) - 1); }

    public static int getA(int i) { return (i >>> POS_A) & ((1 << SIZE_A) - 1); }
    public static int getB(int i) { return (i >>> POS_B) & ((1 << SIZE_B) - 1); }
    public static int getC(int i) { return (i >>> POS_C) & ((1 << SIZE_C) - 1); }

    public static int getBx(int i)  { return (i >>> POS_Bx) & ((1 << SIZE_Bx) - 1); }
    public static int getsBx(int i) { return getBx(i) - MAXARG_sBx; }

    // SET opcode + args
    public static int setOpcode(int i, int opcode) {
        return (i & mask0(SIZE_OP, POS_OP)) | ((opcode << POS_OP) & mask1(SIZE_OP, POS_OP));
    }

    public static int setA(int i, int a) {
        return (i & mask0(SIZE_A, POS_A)) | ((a << POS_A) & mask1(SIZE_A, POS_A));
    }

    public static int setB(int i, int b) {
        return (i & mask0(SIZE_B, POS_B)) | ((b << POS_B) & mask1(SIZE_B, POS_B));
    }

    public static int setC(int i, int c) {
        return (i & mask0(SIZE_C, POS_C)) | ((c << POS_C) & mask1(SIZE_C, POS_C));
    }

    public static int setBx(int i, int bx) {
        return (i & mask0(SIZE_Bx, POS_Bx)) | ((bx << POS_Bx) & mask1(SIZE_Bx, POS_Bx));
    }

    public static int setsBx(int i, int sbx) {
        return setBx(i, sbx + MAXARG_sBx);
    }

    // CREATE instruction
    public static int createABC(int o, int a, int b, int c) {
        return (o << POS_OP)
                | (a << POS_A)
                | (b << POS_B)
                | (c << POS_C);
    }

    public static int createABx(int o, int a, int bx) {
        return (o << POS_OP)
                | (a << POS_A)
                | (bx << POS_Bx);
    }

    public static boolean isK(int x) { return (x & BITRK) != 0; }
    public static int indexK(int r) { return r & ~BITRK; }
    public static int rkAsk(int x) { return x | BITRK; }
}
