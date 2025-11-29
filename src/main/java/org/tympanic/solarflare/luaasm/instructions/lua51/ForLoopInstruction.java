package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class ForLoopInstruction implements Instruction {
    public static final Opcode opcode = LuaVersion51.Lua51Opcodes.OP_FORLOOP;

    int A;
    int sBx;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public ForLoopInstruction fromInt(int instruction) {
        ForLoopInstruction inst = new ForLoopInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.sBx = LuaVersion51.getsBx(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setsBx(instruction, this.sBx);
        return instruction;
    }
}
