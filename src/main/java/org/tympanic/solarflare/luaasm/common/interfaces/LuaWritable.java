package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.file.LuaCFile;

import java.nio.ByteBuffer;

public interface LuaWritable {
    void readFromFile(LuaCFile file, ByteBuffer buffer);
    void writeToFile(LuaCFile file, ByteBuffer buffer);
}
