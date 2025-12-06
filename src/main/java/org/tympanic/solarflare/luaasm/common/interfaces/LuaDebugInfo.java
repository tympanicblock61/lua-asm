package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaLocalVar;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;

public interface LuaDebugInfo extends LuaWritable {
    LuaVector<LuaLocalVar> getLocalVariables();
}
