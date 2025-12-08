package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class LForPrepInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_LFORPREP;

    // J = S argument used as jump offset (relative to pc of next instruction)
    public long S;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public LForPrepInstruction fromInt(AbstractLuaVersion version, int instruction) {
        LForPrepInstruction inst = new LForPrepInstruction();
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
