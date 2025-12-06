package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaConstants;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;
import java.util.Arrays;

public class LuaConstants51 implements LuaConstants {
    public LuaVector<LuaConstant51> constants = new LuaVector<>(LuaConstant51.class);
    public LuaVector<LuaFunction> protos = new LuaVector<>(LuaFunction.class);

    @Override
    public LuaVector<LuaFunction> getProtoTypes() {
        return this.protos;
    }

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.constants.readFromFile(file, buffer);
        this.protos.readFromFile(file, buffer);
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        this.constants.writeToFile(file, buffer);
        this.constants.writeToFile(file, buffer);
    }
}