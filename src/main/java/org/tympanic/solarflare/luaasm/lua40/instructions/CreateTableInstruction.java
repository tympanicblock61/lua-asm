package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class CreateTableInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_CREATETABLE;

    public int U;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public CreateTableInstruction fromInt(AbstractLuaVersion version, int instruction) {
        CreateTableInstruction inst = new CreateTableInstruction();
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
