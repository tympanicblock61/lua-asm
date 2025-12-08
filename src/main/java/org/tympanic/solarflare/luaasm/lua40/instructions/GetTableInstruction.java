package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class GetTableInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_GETTABLE;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public GetTableInstruction fromInt(AbstractLuaVersion version, int instruction) {
        return new GetTableInstruction();
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        return LuaVersion40.setOpcode(0, opcode.ordinal());
    }
}
