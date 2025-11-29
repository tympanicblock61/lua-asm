package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class GetGlobalInstruction implements Instruction {
    public static Opcode opcode = LuaVersion51.Lua51Opcodes.OP_GETGLOBAL;
    int A;
    int Bx;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public GetGlobalInstruction fromInt(int instruction) {
        GetGlobalInstruction inst = new GetGlobalInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.Bx = LuaVersion51.getB(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setBx(instruction, this.Bx);
        return instruction;
    }

    @Override
    public String toString() {
        return "GetGlobalInstruction{" +
                "A=" + A +
                ", Bx=" + Bx +
                '}';
    }
}
