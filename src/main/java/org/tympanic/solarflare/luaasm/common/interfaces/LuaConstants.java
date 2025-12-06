package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.file.LuaVector;

public interface LuaConstants extends LuaWritable {
    LuaVector<LuaFunction> getProtoTypes();
}
