package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class PushSelfInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_PUSHSELF;

    // K = U argument used as index to `kstr'
    public int U;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public PushSelfInstruction fromInt(AbstractLuaVersion version, int instruction) {
        PushSelfInstruction inst = new PushSelfInstruction();
        inst.U = LuaVersion40.getU(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion40.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion40.setU(instruction, this.U);
        return instruction;
    }
}
