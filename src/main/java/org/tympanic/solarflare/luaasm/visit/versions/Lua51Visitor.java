package org.tympanic.solarflare.luaasm.visit.versions;

import org.tympanic.solarflare.luaasm.instructions.lua51.GetGlobalInstruction;
import org.tympanic.solarflare.luaasm.instructions.lua51.LoadConstantInstruction;
import org.tympanic.solarflare.luaasm.instructions.lua51.MoveInstruction;

public interface Lua51Visitor {
    default void visitMOVE(MoveInstruction insn) {}
    default void visitLOADK(LoadConstantInstruction insn) {}
    default void visitGETGLOBAL(GetGlobalInstruction insn) {}
    // TODO all 5.1 opcodes
}

