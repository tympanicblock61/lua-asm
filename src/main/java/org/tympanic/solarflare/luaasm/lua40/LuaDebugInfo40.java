package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaDebugInfo;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaLocalVar;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;

public class LuaDebugInfo40 implements LuaDebugInfo {
    public LuaVector<LuaLocalVar> localVars = new LuaVector<>(LuaLocalVar.class);
    public LuaVector<Integer> lineInfo = new LuaVector<>(Integer.class);

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.localVars.readFromFile(file, buffer);
        this.lineInfo.readFromFile(file, buffer);
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        this.localVars.writeToFile(file, buffer);
        this.lineInfo.writeToFile(file, buffer);
    }

    @Override
    public LuaVector<LuaLocalVar> getLocalVariables() {
        return this.localVars;
    }
}
