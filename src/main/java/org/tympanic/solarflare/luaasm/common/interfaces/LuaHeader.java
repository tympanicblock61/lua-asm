package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.file.LuaCFile;

import java.nio.ByteBuffer;

public interface LuaHeader extends LuaWritable {
    /*
    common in 4.0 - 5.1
    magic
    endianness
    size of int
    size of size t
    size of instruction
    size of lua number
     */

    int getVersion();
    byte[] getMagic();
    int getEndianness();
    int getSizeOfInt();
    int getSizeOfSizeT();
    int getSizeOfInstruction();
    int getSizeOfLuaNumber();
}
