package org.tympanic.solarflare.luaasm.lua40.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;

public class SetTableInstruction implements Instruction {
    public static final Opcode opcode = Lua40Opcodes.OP_SETTABLE;

    public int A;
    public int B;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public SetTableInstruction fromInt(AbstractLuaVersion version, int instruction) {
        SetTableInstruction inst = new SetTableInstruction();
        inst.A = LuaVersion40.getA(instruction);
        inst.B = LuaVersion40.getB(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion40.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion40.setA(instruction, this.A);
        instruction = LuaVersion40.setB(instruction, this.B);
        return instruction;
    }
}
