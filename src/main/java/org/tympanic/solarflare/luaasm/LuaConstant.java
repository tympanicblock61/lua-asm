package org.tympanic.solarflare.luaasm;

import java.nio.ByteBuffer;

public class LuaConstant {
    byte type;
    Object data;

    public void loadFromFile(LuaCFile file, ByteBuffer buffer) {
        this.type = (byte) (buffer.get() & 0xFF);
        this.data = switch (type) {
            case 1 -> (byte) (buffer.get() & 0xFF);
            case 3 -> buffer.getDouble();
            case 4 -> LuaCFile.LoadString(buffer, file.header.sizeT);
            default -> null;
        };
    }

    @Override
    public String toString() {
        return "LuaConstant{" +
                "type=" + type +
                ", data=" + data +
                '}';
    }
}