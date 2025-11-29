package org.tympanic.solarflare.luaasm.instructions.lua51;

import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

public class GetUpValueInstruction implements Instruction {
    public static Opcode opcode = LuaVersion51.Lua51Opcodes.OP_GETUPVAL;
    int A;
    int B;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public GetUpValueInstruction fromInt(int instruction) {
        GetUpValueInstruction inst = new GetUpValueInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.B = LuaVersion51.getB(instruction);
        return inst;
    }

    @Override
    public int toInt() {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setB(instruction, this.B);
        return instruction;
    }

    @Override
    public String toString() {
        return "GetUpValueInstruction{" +
                "A=" + A +
                ", B=" + B +
                '}';
    }
}
