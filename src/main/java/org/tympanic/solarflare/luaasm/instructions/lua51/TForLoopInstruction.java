package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class TForLoopInstruction implements Instruction {
    public static final Opcode opcode = LuaVersion51.Lua51Opcodes.OP_TFORLOOP;

    int A;
    int C;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public TForLoopInstruction fromInt(int instruction) {
        TForLoopInstruction inst = new TForLoopInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.C = LuaVersion51.getC(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setC(instruction, this.C);
        return instruction;
    }
}
