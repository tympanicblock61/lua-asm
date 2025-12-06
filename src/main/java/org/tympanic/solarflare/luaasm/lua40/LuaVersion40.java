package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.common.*;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaHeader;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.lua40.instructions.*;
import org.tympanic.solarflare.luaasm.lua51.LuaHeader51;

import java.nio.ByteBuffer;

public class LuaVersion40 extends AbstractLuaVersion {
    public static int versionNumber = 0x40;

    public static int SIZE_INSTRUCTION = 32;
    public static int SIZE_B = 9;
    public static int SIZE_OP = 6;
    public static int SIZE_U = (SIZE_INSTRUCTION-SIZE_OP);
    public static int POS_U = SIZE_OP;
    public static int POS_B = SIZE_OP;
    public static int SIZE_A = (SIZE_INSTRUCTION-(SIZE_OP+SIZE_B));
    public static int POS_A = (SIZE_OP+SIZE_B);

    public int INT_MAX = 0;
    public int MAX_INT = 0;
    public int BITS_INT = 0;
    public int MAXARG_U = 0;
    public int MAXARG_S = 0;

    public LuaVersion40() {
        super();
        this.registerInstructions();
    }

    @Override
    public void setImportantValues(LuaHeader header) {
        /*
        #ifndef BITS_INT
            * avoid overflows in comparison *
            #if INT_MAX-20 < 32760
                #define BITS_INT        16
            #else
                #if INT_MAX > 2147483640L
                    * machine has at least 32 bits *
                    #define BITS_INT        32
                #else
                    #error "you must define BITS_INT with number of bits in an integer"
                #endif
            #endif
        #endif
        */
        INT_MAX = Math.toIntExact(maxIntForBytes(header.getSizeOfInt()));
        MAX_INT = INT_MAX-2;
        if (INT_MAX-20 < 32760) {
            BITS_INT = 16;
        } else {
            if (INT_MAX > 2147483640L) {
                BITS_INT = 32;
            } else {
                throw new RuntimeException("you must define BITS_INT with number of bits in an integer");
            }
        }

        /*
        #if SIZE_U < BITS_INT-1
            #define MAXARG_U        ((1<<SIZE_U)-1)
            #define MAXARG_S        (MAXARG_U>>1)
        #else
            #define MAXARG_U        MAX_INT
            #define MAXARG_S        MAX_INT
        #endif
        */
        if (SIZE_U < BITS_INT-1) {
            MAXARG_U = ((1<<SIZE_U)-1);
            MAXARG_S = (MAXARG_U>>1);
        } else {
            MAXARG_U = MAX_INT;
            MAXARG_S = MAX_INT;
        }
    }

    @Override
    public void registerInstructions() {
        this.instructions.register(EndInstruction.opcode, new EndInstruction());
        this.instructions.register(ReturnInstruction.opcode, new ReturnInstruction());
        this.instructions.register(CallInstruction.opcode, new CallInstruction());
        this.instructions.register(TailCallInstruction.opcode, new TailCallInstruction());
        this.instructions.register(PushNilInstruction.opcode, new PushNilInstruction());
    }

    @Override
    public Class<? extends Enum<? extends Opcode>> getOpcodes() {
        return null;
    }

    @Override
    public Opcode getOpcode(int instruction) {
        int idx = getOpcodeIndex(instruction);
        Opcode[] vals = Lua40Opcodes.values();
        if (idx >= vals.length) {
            throw new IllegalArgumentException("Opcode index out of range: " + idx);
        }
        return vals[idx];
    }

    @Override
    public int getVersionNumber() {
        return versionNumber;
    }

    @Override
    public void dispatchToVersionVisitor(LuaVisitor visitor, Instruction instruction) {
        if (visitor instanceof Lua40Visitor vi) {
            switch ((Lua40Opcodes) instruction.getOpcode()) {
                case OP_END -> vi.visitEND((EndInstruction) instruction);
            }
        }
    }



    public static int Mask1(int n, int p) {
        return ((~((~0)<<n))<<p);
    }

    public static int Mask0(int n, int p) {
        return (~Mask1(n,p));
    }

    public static int getOpcodeIndex(int instruction) {
        return (instruction)&Mask1(SIZE_OP,0);
    }

    public static int setOpcode(int instruction, int opcode) {
        return ((instruction)&Mask0(SIZE_OP,0)) | opcode;
    }

    public static int getU(int instruction) {
        return instruction>>POS_U;
    }

    public static int setU(int instruction, int u) {
        return ((instruction)&Mask0(SIZE_U,POS_U)) | ((u)<<POS_U);
    }

    public int getS(int instruction) {
        return (getU(instruction)-MAXARG_S);
    }

    public int setS(int instruction, int s) {
        return setU(instruction,(s)+MAXARG_S);
    }

    public static int getA(int instruction) {
        return instruction>>POS_A;
    }

    public static int setA(int instruction, int a) {
        return (instruction&Mask0(SIZE_A,POS_A)) | (a<<POS_A);
    }

    public static int getB(int instruction) {
        return (instruction>>POS_B) & Mask1(SIZE_B,0);
    }

    public static int setB(int instruction, int b) {
        return (instruction&Mask0(SIZE_B,POS_B)) | (b<<POS_B);
    }

    /*
        #define CREATE_0(o)      ((Instruction)(o))
        #define CREATE_U(o,u)    ((Instruction)(o) | ((Instruction)(u)<<POS_U))
        #define CREATE_S(o,s)   CREATE_U((o),(s)+MAXARG_S)
        #define CREATE_AB(o,a,b) ((Instruction)(o) | ((Instruction)(a)<<POS_A) \
        |  ((Instruction)(b)<<POS_B))
    */

    public static long maxIntForBytes(int bytes) {
        return (1L << (bytes * 8)) - 1;
    }

    @Override
    public LuaHeader readHeader(ByteBuffer buffer) {
        LuaHeader40 header = new LuaHeader40();
        header.readFromFile(null, buffer);
        return header;
    }

    @Override
    public LuaFunction readFunction(LuaCFile file, ByteBuffer buffer) {
        LuaFunction40 function = new LuaFunction40();
        function.readFromFile(file, buffer);
        return function;
    }
}
