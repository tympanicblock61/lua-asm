package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

import java.util.Objects;

public class SetTableInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_SETTABLE;

    public int A;
    public int B;
    public int C;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public SetTableInstruction fromInt(AbstractLuaVersion version, int instruction) {
        SetTableInstruction inst = new SetTableInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.B = LuaVersion51.getB(instruction);
        inst.C = LuaVersion51.getC(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setB(instruction, this.B);
        instruction = LuaVersion51.setC(instruction, this.C);
        return instruction;
    }

    @Override
    public String toString() {
        return "SetTableInstruction{" +
                "A=" + A +
                ", B=" + B +
                ", C=" + C +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SetTableInstruction that)) return false;
        return A == that.A && B == that.B && C == that.C;
    }

    @Override
    public int hashCode() {
        return Objects.hash(A, B, C);
    }
}
