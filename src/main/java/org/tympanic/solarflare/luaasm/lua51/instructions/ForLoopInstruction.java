package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

import java.util.Objects;

public class ForLoopInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_FORLOOP;

    public int A;
    public int sBx;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public ForLoopInstruction fromInt(AbstractLuaVersion version, int instruction) {
        ForLoopInstruction inst = new ForLoopInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.sBx = LuaVersion51.getsBx(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setsBx(instruction, this.sBx);
        return instruction;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ForLoopInstruction that)) return false;
        return A == that.A && sBx == that.sBx;
    }

    @Override
    public int hashCode() {
        return Objects.hash(A, sBx);
    }
}
