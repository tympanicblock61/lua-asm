package org.tympanic.solarflare.luaasm;

import java.nio.ByteBuffer;

public class LuaConstants {
    public LuaVector<LuaConstant> constants;
    public LuaFunction[] protos;

    public void loadFromFile(LuaCFile file, ByteBuffer buffer) {
        this.constants = new LuaVector<>(LuaConstant.class);
        this.constants.loadFromFile(file, buffer);
        this.protos = new LuaFunction[(int)LuaCFile.readU32(buffer, file.header.endianness == 1)];
        for (int i = 0; i<protos.length; i++) {
            this.protos[i] = new LuaFunction();
            this.protos[i].loadFromFile(file, buffer);
        }
    }
}