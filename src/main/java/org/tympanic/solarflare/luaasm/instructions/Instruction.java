package org.tympanic.solarflare.luaasm.instructions;

public interface Instruction {
    Opcode getOpcode();
    Instruction fromInt(int instruction);
    int toInt();
}
