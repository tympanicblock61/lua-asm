package org.tympanic.solarflare.luaasm.visit;

import org.tympanic.solarflare.luaasm.instructions.Instruction;

public interface InstructionVisitor {
    void visitInstruction(Instruction insn);
}
