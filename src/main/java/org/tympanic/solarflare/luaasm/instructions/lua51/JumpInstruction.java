package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class JumpInstruction implements Instruction {
    public static final Opcode opcode = LuaVersion51.Lua51Opcodes.OP_JMP;

    int sBx;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public JumpInstruction fromInt(int instruction) {
        JumpInstruction inst = new JumpInstruction();
        inst.sBx = LuaVersion51.getsBx(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setsBx(instruction, this.sBx);
        return instruction;
    }
}
