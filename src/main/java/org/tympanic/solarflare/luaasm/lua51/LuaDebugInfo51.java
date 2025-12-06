package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaDebugInfo;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaLocalVar;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;

public class LuaDebugInfo51 implements LuaDebugInfo {
    LuaVector<Integer> lineInfo = new LuaVector<>(Integer.class);
    LuaVector<LuaLocalVar> localVariables = new LuaVector<>(LuaLocalVar.class);
    LuaVector<String> upvalues = new LuaVector<>(String.class);

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.lineInfo.readFromFile(file, buffer);
        this.localVariables.readFromFile(file, buffer);
        this.upvalues.readFromFile(file, buffer);
    }

    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        this.lineInfo.writeToFile(file, buffer);
        this.localVariables.writeToFile(file, buffer);
        this.upvalues.writeToFile(file, buffer);
    }

    @Override
    public String toString() {
        return "LuaDebugInfo{" +
                "lineInfo=" + lineInfo +
                ", localVariables=" + localVariables +
                ", upvalues=" + upvalues +
                '}';
    }

    @Override
    public LuaVector<LuaLocalVar> getLocalVariables() {
        return this.localVariables;
    }
}
