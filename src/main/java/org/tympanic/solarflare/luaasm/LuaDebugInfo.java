package org.tympanic.solarflare.luaasm;

import java.nio.ByteBuffer;

public class LuaDebugInfo {
    LuaVector<Integer> lineInfo;
    LuaVector<LuaLocalVar> localVariables;
    LuaVector<String> upvalues;

    public void loadFromFile(LuaCFile file, ByteBuffer buffer) {
        this.lineInfo = new LuaVector<>(Integer.class);
        this.lineInfo.loadFromFile(file, buffer);
        this.localVariables = new LuaVector<>(LuaLocalVar.class);
        this.localVariables.loadFromFile(file, buffer);
        this.upvalues = new LuaVector<>(String.class);
        this.upvalues.loadFromFile(file, buffer);
    }

    @Override
    public String toString() {
        return "LuaDebugInfo{" +
                "lineInfo=" + lineInfo +
                ", localVariables=" + localVariables +
                ", upvalues=" + upvalues +
                '}';
    }
}
