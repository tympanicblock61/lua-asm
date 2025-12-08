package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

import java.util.Objects;

public class CloseInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_CLOSE;

    public int A;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public CloseInstruction fromInt(AbstractLuaVersion version, int instruction) {
        CloseInstruction inst = new CloseInstruction();
        inst.A = LuaVersion51.getA(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        return instruction;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof CloseInstruction that)) return false;
        return A == that.A;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(A);
    }
}
