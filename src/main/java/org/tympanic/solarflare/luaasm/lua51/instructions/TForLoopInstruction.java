package org.tympanic.solarflare.luaasm.lua51.instructions;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;
import org.tympanic.solarflare.luaasm.lua51.Lua51Opcodes;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

public class TForLoopInstruction implements Instruction {
    public static final Opcode opcode = Lua51Opcodes.OP_TFORLOOP;

    int A;
    int C;

    @Override
    public Opcode getOpcode() {
        return opcode;
    }

    @Override
    public TForLoopInstruction fromInt(AbstractLuaVersion version, int instruction) {
        TForLoopInstruction inst = new TForLoopInstruction();
        inst.A = LuaVersion51.getA(instruction);
        inst.C = LuaVersion51.getC(instruction);
        return inst;
    }

    @Override
    public int toInt(AbstractLuaVersion version) {
        int instruction = LuaVersion51.setOpcode(0, opcode.ordinal());
        instruction = LuaVersion51.setA(instruction, this.A);
        instruction = LuaVersion51.setC(instruction, this.C);
        return instruction;
    }
}
