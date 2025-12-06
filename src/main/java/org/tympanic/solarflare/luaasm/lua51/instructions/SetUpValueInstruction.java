package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

public class SetUpValueInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_SETUPVAL;

    int A;
    int B;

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
}
