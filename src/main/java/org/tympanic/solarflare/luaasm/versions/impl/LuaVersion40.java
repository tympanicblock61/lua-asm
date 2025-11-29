package org.tympanic.solarflare.luaasm.versions.impl;

import org.tympanic.solarflare.luaasm.LuaHeader;
import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.LuaVersion;
import org.tympanic.solarflare.luaasm.visit.LuaVisitor;

public class LuaVersion40 implements LuaVersion {

    @Override
    public void setImportantValues(LuaHeader header) {

    }

    @Override
    public void registerInstructions() {

    }

    @Override
    public Class<? extends Enum<? extends Opcode>> getOpcodes() {
        return null;
    }

    @Override
    public Opcode getOpcode(int instruction) {
        return null;
    }

    @Override
    public int getVersionNumber() {
        return 0;
    }

    @Override
    public void dispatchToVersionVisitor(LuaVisitor visitor, Instruction instruction) {

    }
}
