package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaConstants;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaVector;
import org.tympanic.solarflare.luaasm.lua51.LuaConstants51;

import java.nio.ByteBuffer;

public class LuaConstants40 implements LuaConstants {
    public LuaVector<String> StringConstants = new LuaVector<>(String.class);
    public LuaVector<Integer> IntegerConstants = new LuaVector<>(Integer.class);
    public LuaVector<LuaFunction> Prototypes = new LuaVector<>(LuaFunction.class);

    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.StringConstants.readFromFile(file, buffer);
        this.IntegerConstants.readFromFile(file, buffer);
        this.Prototypes.readFromFile(file, buffer);
    }

    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        this.StringConstants.writeToFile(file, buffer);
        this.IntegerConstants.writeToFile(file, buffer);
        this.Prototypes.writeToFile(file, buffer);
    }

    @Override
    public LuaVector<LuaFunction> getProtoTypes() {
        return this.Prototypes;
    }
}
