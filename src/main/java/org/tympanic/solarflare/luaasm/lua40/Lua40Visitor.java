package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.lua40.instructions.EndInstruction;

public interface Lua40Visitor {
    void visitEND(EndInstruction instruction);
}
