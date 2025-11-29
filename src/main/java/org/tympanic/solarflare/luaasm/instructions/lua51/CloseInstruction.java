package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class CloseInstruction implements Instruction {
    public static final Opcode opcode = LuaVersion51.Lua51Opcodes.OP_CLOSE;

    int A;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public CloseInstruction fromInt(int instruction) {
        CloseInstruction inst = new CloseInstruction();
        inst.A = LuaVersion51.getA(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        return instruction;
    }
}
