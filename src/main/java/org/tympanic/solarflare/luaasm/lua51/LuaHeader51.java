package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.common.AbstractLuaHeader;
import org.tympanic.solarflare.luaasm.file.LuaCFile;

import java.nio.ByteBuffer;
import java.util.Arrays;

public class LuaHeader51 extends AbstractLuaHeader {
    public byte[] signature = new byte[4];
    public int version;
    public int format;
    public int endianness;
    public int intSize;
    public int sizeT;
    public int instructionSize;
    public int numberSize;
    public int isIntegral;

    @Override
    public int getVersion() {
        return this.version;
    }

    @Override
    public byte[] getMagic() {
        return this.signature;
    }

    @Override
    public int getEndianness() {
        return this.endianness;
    }

    @Override
    public int getSizeOfInt() {
        return this.intSize;
    }

    @Override
    public int getSizeOfSizeT() {
        return this.sizeT;
    }

    @Override
    public int getSizeOfInstruction() {
        return this.instructionSize;
    }

    @Override
    public int getSizeOfLuaNumber() {
        return this.numberSize;
    }

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        buffer.get(this.signature);
        this.version = buffer.get() & 0xFF;
        this.format = buffer.get() & 0xFF;
        this.endianness = buffer.get() & 0xFF;
        this.intSize = buffer.get() & 0xFF;
        this.sizeT = buffer.get() & 0xFF;
        this.instructionSize = buffer.get() & 0xFF;
        this.numberSize = buffer.get() & 0xFF;
        this.isIntegral = buffer.get() & 0xFF;
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        buffer.put(signature);
        buffer.put((byte) version);
        buffer.put((byte) format);
        buffer.put((byte) endianness);
        buffer.put((byte) intSize);
        buffer.put((byte) sizeT);
        buffer.put((byte) instructionSize);
        buffer.put((byte) numberSize);
        buffer.put((byte) isIntegral);
    }
}
