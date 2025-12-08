package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class DivInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_DIV;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public DivInstruction fromInt(AbstractLuaVersion version, int instruction) {
        return new DivInstruction();
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        return LuaVersion40.setOpcode(0, opcode.ordinal());
    }
}
