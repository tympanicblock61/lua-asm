package org.tympanic.solarflare.luaasm.common;

import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;

import java.util.HashMap;

public class LuaInstructions {
    public HashMap<Opcode, Instruction> InstructionClasses = new HashMap<>();
    private AbstractLuaVersion version;

    public LuaInstructions(AbstractLuaVersion version) {
        this.version = version;
    }

    public Opcode getOpcode() {
        return null;
    }

    public Instruction fromInt(int instruction) {
        Opcode opcode = version.getOpcode(instruction);
        if (InstructionClasses.containsKey(opcode)) {
            Instruction inst = InstructionClasses.get(opcode);
            return inst.fromInt(version, instruction);
        }
        return null;
    }

    public void register(Opcode opcode, Instruction instruction) {
        this.InstructionClasses.put(opcode, instruction);
    }
}
