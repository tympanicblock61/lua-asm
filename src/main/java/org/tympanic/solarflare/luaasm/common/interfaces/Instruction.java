package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;

public interface Instruction{
    Opcode getOpcode();
    Instruction fromInt(AbstractLuaVersion version, int instruction);
    int toInt(AbstractLuaVersion version);
}
