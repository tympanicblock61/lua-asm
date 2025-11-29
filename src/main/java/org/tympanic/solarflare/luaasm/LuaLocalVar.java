package org.tympanic.solarflare.luaasm;

import java.nio.ByteBuffer;

public class LuaLocalVar {
    String varName;
    int startpc;
    int endpc;

    public void loadFromFile(LuaCFile file, ByteBuffer buffer) {
        this.varName = LuaCFile.LoadString(buffer, file.header.sizeT);
        this.startpc = (int)LuaCFile.readU32(buffer, file.header.endianness == 1);
        this.endpc = (int)LuaCFile.readU32(buffer, file.header.endianness == 1);
    }

    @Override
    public String toString() {
        return "LuaLocalVar{" +
                "varName='" + varName + '\'' +
                ", startpc=" + startpc +
                ", endpc=" + endpc +
                '}';
    }
}