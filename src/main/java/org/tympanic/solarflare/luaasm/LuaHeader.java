package org.tympanic.solarflare.luaasm;

public class LuaHeader {
    public byte[] signature = new byte[4];
    public int version;
    public int format;
    public int endianness;
    public int intSize;
    public int sizeT;
    public int instructionSize;
    public int numberSize;
    public int isIntegral;

    //TODO remove parsing from LuaCFile into this file
}
