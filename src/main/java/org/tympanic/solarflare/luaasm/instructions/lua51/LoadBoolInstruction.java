package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class LoadBoolInstruction implements Instruction {
    public static Opcode opcode = LuaVersion51.Lua51Opcodes.OP_LOADBOOL;
    int A;
    int B;
    int C;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public LoadBoolInstruction fromInt(int instruction) {
        LoadBoolInstruction inst = new LoadBoolInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.B = LuaVersion51.getB(instruction);
        inst.C = LuaVersion51.getC(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setB(instruction, this.B);
        instruction = LuaVersion51.setC(instruction, this.C);
        return instruction;
    }

    @Override
    public String toString() {
        return "LoadBoolInstruction{" +
                "A=" + A +
                ", B=" + B +
                ", C=" + C +
                '}';
    }
}
