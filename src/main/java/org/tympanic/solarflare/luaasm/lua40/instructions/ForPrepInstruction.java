package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class ForPrepInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_FORPREP;

    // J = S argument used as jump offset (relative to pc of next instruction)
    public long S;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public ForPrepInstruction fromInt(AbstractLuaVersion version, int instruction) {
        ForPrepInstruction inst = new ForPrepInstruction();
        inst.S = ((LuaVersion40)version).getS(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion40.setOpcode(0, opcode.ordinal());
        instruction = ((LuaVersion40)version).setS(instruction, this.S);
        return instruction;
    }
}
