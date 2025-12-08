package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaHeader;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.lua51.instructions.*;
import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.LuaVisitor;

import java.nio.ByteBuffer;

public class LuaVersion51 extends AbstractLuaVersion {
    public static int versionNumber = 0x51;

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

    public LuaVersion51() {
        super();
        registerInstructions();
    }

    @Override
    public void setImportantValues(LuaHeader header) {

    }

    @Override
    public void registerInstructions() {
        this.instructions.register(MoveInstruction.opcode, new MoveInstruction());
        this.instructions.register(LoadConstantInstruction.opcode, new LoadConstantInstruction());
        this.instructions.register(LoadBoolInstruction.opcode, new LoadBoolInstruction());
        this.instructions.register(LoadNilInstruction.opcode, new LoadNilInstruction());
        this.instructions.register(GetUpValueInstruction.opcode, new GetUpValueInstruction());
        this.instructions.register(GetGlobalInstruction.opcode, new GetGlobalInstruction());
        this.instructions.register(GetTableInstruction.opcode, new GetTableInstruction());
        this.instructions.register(SetGlobalInstruction.opcode, new SetGlobalInstruction());
        this.instructions.register(SetUpValueInstruction.opcode, new SetUpValueInstruction());
        this.instructions.register(SetTableInstruction.opcode, new SetTableInstruction());
        this.instructions.register(NewTableInstruction.opcode, new NewTableInstruction());
        this.instructions.register(SelfInstruction.opcode, new SelfInstruction());
        this.instructions.register(AdditionInstruction.opcode, new AdditionInstruction());
        this.instructions.register(SubtractionInstruction.opcode, new SubtractionInstruction());
        this.instructions.register(MultiplicationInstruction.opcode, new MultiplicationInstruction());
        this.instructions.register(DivisionInstruction.opcode, new DivisionInstruction());
        this.instructions.register(ModInstruction.opcode, new ModInstruction());
        this.instructions.register(PowerInstruction.opcode, new PowerInstruction());
        this.instructions.register(UNMInstruction.opcode, new UNMInstruction());
        this.instructions.register(NotInstruction.opcode, new NotInstruction());
        this.instructions.register(LengthInstruction.opcode, new LengthInstruction());
        this.instructions.register(ConCatenationInstruction.opcode, new ConCatenationInstruction());
        this.instructions.register(JumpInstruction.opcode, new JumpInstruction());
        this.instructions.register(EqualInstruction.opcode, new EqualInstruction());
        this.instructions.register(LessThanInstruction.opcode, new LessThanInstruction());
        this.instructions.register(LessThanEqualInstruction.opcode, new LessThanEqualInstruction());
        this.instructions.register(TestInstruction.opcode, new TestInstruction());
        this.instructions.register(TestSetInstruction.opcode, new TestSetInstruction());
        this.instructions.register(CallInstruction.opcode, new CallInstruction());
        this.instructions.register(TailCallInstruction.opcode, new TailCallInstruction());
        this.instructions.register(ReturnInstruction.opcode, new ReturnInstruction());
        this.instructions.register(ForLoopInstruction.opcode, new ForLoopInstruction());
        this.instructions.register(ForPrepInstruction.opcode, new ForPrepInstruction());
        this.instructions.register(TForLoopInstruction.opcode, new TForLoopInstruction());
        this.instructions.register(SetListInstruction.opcode, new SetListInstruction());
        this.instructions.register(CloseInstruction.opcode, new CloseInstruction());
        this.instructions.register(ClosureInstruction.opcode, new ClosureInstruction());
        this.instructions.register(VarArgInstruction.opcode, new VarArgInstruction());
    }

    @Override
    public Class<? extends Enum<? extends Opcode>> getOpcodes() {
        return Lua51Opcodes.class;
    }

    @Override
    public Opcode getOpcode(int instruction) {
        int idx = getOpcodeIndex(instruction);

        Opcode[] vals = Lua51Opcodes.values();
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
                case OP_LOADK -> vi.visitLOADK((LoadConstantInstruction) instruction);
                case OP_LOADBOOL -> vi.visitLOADBOOL((LoadBoolInstruction) instruction);
                case OP_LOADNIL -> vi.visitLOADNIL((LoadNilInstruction) instruction);
                case OP_GETUPVAL -> vi.visitGETUPVAL((GetUpValueInstruction) instruction);
                case OP_GETGLOBAL -> vi.visitGETGLOBAL((GetGlobalInstruction) instruction);
                case OP_GETTABLE -> vi.visitGETTABLE((GetTableInstruction) instruction);
                case OP_SETGLOBAL -> vi.visitSETGLOBAL((SetGlobalInstruction) instruction);
                case OP_SETUPVAL -> vi.visitSETUPVAL((SetUpValueInstruction) instruction);
                case OP_SETTABLE -> vi.visitSETTABLE((SetTableInstruction) instruction);
                case OP_NEWTABLE -> vi.visitNEWTABLE((NewTableInstruction) instruction);
                case OP_SELF -> vi.visitSELF((SelfInstruction) instruction);
                case OP_ADD -> vi.visitADD((AdditionInstruction) instruction);
                case OP_SUB -> vi.visitSUB((SubtractionInstruction) instruction);
                case OP_MUL -> vi.visitMUL((MultiplicationInstruction) instruction);
                case OP_DIV -> vi.visitDIV((DivisionInstruction) instruction);
                case OP_MOD -> vi.visitMOD((ModInstruction) instruction);
                case OP_POW -> vi.visitPOW((PowerInstruction) instruction);
                case OP_UNM -> vi.visitUNM((UNMInstruction) instruction);
                case OP_NOT -> vi.visitNOT((NotInstruction) instruction);
                case OP_LEN -> vi.visitLEN((LengthInstruction) instruction);
                case OP_CONCAT -> vi.visitCONCAT((ConCatenationInstruction) instruction);
                case OP_JMP -> vi.visitJMP((JumpInstruction) instruction);
                case OP_EQ -> vi.visitEQ((EqualInstruction) instruction);
                case OP_LT -> vi.visitLT((LessThanInstruction) instruction);
                case OP_LE -> vi.visitLE((LessThanEqualInstruction) instruction);
                case OP_TEST -> vi.visitTEST((TestInstruction) instruction);
                case OP_TESTSET -> vi.visitTESTSET((TestSetInstruction) instruction);
                case OP_CALL -> vi.visitCALL((CallInstruction) instruction);
                case OP_TAILCALL -> vi.visitTAILCALL((TailCallInstruction) instruction);
                case OP_RETURN -> vi.visitRETURN((ReturnInstruction) instruction);
                case OP_FORLOOP -> vi.visitFORLOOP((ForLoopInstruction) instruction);
                case OP_FORPREP -> vi.visitFORPREP((ForPrepInstruction) instruction);
                case OP_TFORLOOP -> vi.visitTFORLOOP((TForLoopInstruction) instruction);
                case OP_SETLIST -> vi.visitSETLIST((SetListInstruction) instruction);
                case OP_CLOSE -> vi.visitCLOSE((CloseInstruction) instruction);
                case OP_CLOSURE -> vi.visitCLOSURE((ClosureInstruction) instruction);
                case OP_VARARG -> vi.visitVARARG((VarArgInstruction) instruction);
            }
        }
    }

    @Override
    public LuaHeader readHeader(ByteBuffer buffer) {
        LuaHeader51 h = new LuaHeader51();
        h.readFromFile(null, buffer);
        return h;
    }

    @Override
    public LuaFunction readFunction(LuaCFile file, ByteBuffer buffer) {
        LuaFunction51 function = new LuaFunction51();
        function.readFromFile(file, buffer);
        return function;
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
