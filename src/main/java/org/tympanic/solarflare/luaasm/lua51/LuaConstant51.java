package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaWritable;
import org.tympanic.solarflare.luaasm.file.LuaCFile;

import java.nio.ByteBuffer;

public class LuaConstant51 implements LuaWritable {
    public byte type;
    public Object data;

    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.type = (byte) (buffer.get() & 0xFF);
        this.data = switch (type) {
            case 1 -> (byte) (buffer.get() & 0xFF);
            case 3 -> LuaCFile.readLuaNumber(file.header, buffer);
            case 4 -> LuaCFile.LoadString(file.header, buffer);
            default -> null;
        };
    }

    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        buffer.put(type);
        switch (type) {
            case 1: buffer.put((Byte) data);
            case 2: LuaCFile.writeLuaNumber(file.header, buffer, (Long)data);
            case 4: LuaCFile.writeString(file.header, buffer, (String) data);
        }
    }

    @Override
    public String toString() {
        return "LuaConstant{" +
                "type=" + type +
                ", data=" + data +
                '}';
    }
}