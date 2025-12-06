package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.lua51.instructions.GetGlobalInstruction;
import org.tympanic.solarflare.luaasm.lua51.instructions.LoadConstantInstruction;
import org.tympanic.solarflare.luaasm.lua51.instructions.MoveInstruction;

public interface Lua51Visitor {
    default void visitMOVE(MoveInstruction insn) {}
    default void visitLOADK(LoadConstantInstruction insn) {}
    default void visitGETGLOBAL(GetGlobalInstruction insn) {}
    // TODO all 5.1 opcodes
}

