package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

import java.util.Objects;

public class SetUpValueInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_SETUPVAL;

    public int A;
    public int B;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public SetUpValueInstruction fromInt(AbstractLuaVersion version, int instruction) {
        SetUpValueInstruction inst = new SetUpValueInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.B = LuaVersion51.getB(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setB(instruction, this.B);
        return instruction;
    }

    @Override
    public String toString() {
        return "SetUpValueInstruction{" +
                "A=" + A +
                ", B=" + B +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SetUpValueInstruction that)) return false;
        return A == that.A && B == that.B;
    }

    @Override
    public int hashCode() {
        return Objects.hash(A, B);
    }
}
