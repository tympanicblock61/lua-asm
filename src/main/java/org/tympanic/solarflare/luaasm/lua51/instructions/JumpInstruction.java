package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

import java.util.Objects;

public class JumpInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_JMP;

    public int sBx;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public JumpInstruction fromInt(AbstractLuaVersion version, int instruction) {
        JumpInstruction inst = new JumpInstruction();
        inst.sBx = LuaVersion51.getsBx(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setsBx(instruction, this.sBx);
        return instruction;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof JumpInstruction that)) return false;
        return sBx == that.sBx;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sBx);
    }
}
