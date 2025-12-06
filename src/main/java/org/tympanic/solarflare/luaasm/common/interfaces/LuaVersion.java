package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.lua51.LuaHeader51;

import java.nio.ByteBuffer;

// LuaVersion specific code
public interface LuaVersion {
    void setImportantValues(LuaHeader header);
    void registerInstructions();
    Class<? extends Enum<? extends Opcode>> getOpcodes();
    Opcode getOpcode(int instruction);
    int getVersionNumber();
    void dispatchToVersionVisitor(LuaVisitor visitor, Instruction instruction);
    LuaHeader readHeader(ByteBuffer buffer);
    LuaFunction readFunction(LuaCFile file, ByteBuffer buffer);
}
