package org.tympanic.solarflare.luaasm.file;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaWritable;

import java.nio.ByteBuffer;

public class LuaLocalVar implements LuaWritable {
    public String varName;
    public int startpc;
    public int endpc;

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.varName = LuaCFile.LoadString(file.header, buffer);
        this.startpc = LuaCFile.readInt(file.header, buffer);
        this.endpc = LuaCFile.readInt(file.header, buffer);
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        LuaCFile.writeString(file.header, buffer, this.varName);
        LuaCFile.writeInt(file.header, buffer, this.startpc);
        LuaCFile.writeInt(file.header, buffer, this.endpc);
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