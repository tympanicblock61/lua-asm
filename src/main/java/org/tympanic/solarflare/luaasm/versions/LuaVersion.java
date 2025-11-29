package org.tympanic.solarflare.luaasm.versions;

import org.tympanic.solarflare.luaasm.LuaHeader;
import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.LuaInstructions;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.visit.LuaVisitor;

import java.util.HashMap;

// LuaVersion specific code
public interface LuaVersion {
    void setImportantValues(LuaHeader header);
    void registerInstructions();
    Class<? extends Enum<? extends Opcode>> getOpcodes();
    Opcode getOpcode(int instruction);
    int getVersionNumber();
    void dispatchToVersionVisitor(LuaVisitor visitor, Instruction instruction);
}
