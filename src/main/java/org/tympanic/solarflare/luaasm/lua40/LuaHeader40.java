package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.common.AbstractLuaHeader;
import org.tympanic.solarflare.luaasm.file.LuaCFile;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class LuaHeader40 extends AbstractLuaHeader {
    byte[] magic = new byte[4];
    int version = 0;
    int endianness = 0;
    int sizeOfInt = 0;
    int sizeOfSizeT = 0;
    int sizeOfInstruction = 0;
    int sizeINSTRUCTION = 0; // different from size of instruction
    int sizeOP = 0;
    int sizeB = 0;
    int sizeOfLuaNumber = 0;
    long TESTNUMBER = 0;

    @Override
    public int getVersion() {
        return this.version;
    }

    @Override
    public int getEndianness() {
        return this.endianness;
    }

    @Override
    public int getSizeOfInt() {
        return this.sizeOfInt;
    }

    @Override
    public int getSizeOfSizeT() {
        return this.sizeOfSizeT;
    }

    @Override
    public int getSizeOfInstruction() {
        return this.sizeOfInstruction;
    }

    @Override
    public int getSizeOfLuaNumber() {
        return this.sizeOfLuaNumber;
    }

    @Override
    public byte[] getMagic() {
        return this.magic;
    }

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        buffer.get(this.magic);
        this.version = buffer.get() & 0xFF;
        this.endianness = buffer.get() & 0xFF;
        this.sizeOfInt = buffer.get() & 0xFF;
        this.sizeOfSizeT = buffer.get() & 0xFF;
        this.sizeOfInstruction = buffer.get() & 0xFF;
        this.sizeINSTRUCTION = buffer.get() & 0xFF;
        this.sizeOP = buffer.get() & 0xFF;
        this.sizeB = buffer.get() & 0xFF;
        this.sizeOfLuaNumber = buffer.get() & 0xFF;
        if (this.sizeOfLuaNumber == 4) {
            this.TESTNUMBER = LuaCFile.readU32(buffer, this.endianness == 1);
        } else {
            this.TESTNUMBER = LuaCFile.readU64(buffer, this.endianness == 1);
        }
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        buffer.put(magic);
        buffer.put((byte) version);
        buffer.put((byte) endianness);
        buffer.put((byte) sizeOfInt);
        buffer.put((byte) sizeOfSizeT);
        buffer.put((byte) sizeOfInstruction);
        buffer.put((byte) sizeINSTRUCTION);
        buffer.put((byte) sizeOP);
        buffer.put((byte) sizeB);
        buffer.put((byte) sizeOfLuaNumber);

        buffer.order(endianness == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        if (sizeOfLuaNumber == 4) {
            buffer.putInt((int) TESTNUMBER);
        } else {
            buffer.putLong(TESTNUMBER);
        }
        // should be fine not to swap back
    }
}
