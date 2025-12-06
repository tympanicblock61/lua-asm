package org.tympanic.solarflare.luaasm.lua51;


import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaConstants;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaDebugInfo;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;

public class LuaFunction51 implements LuaFunction {
    public String source = null;
    public int lineDefined;
    public int lastLineDefined;
    public byte nups; // number of up values
    public byte numparams;
    public byte isVararg;
    public byte maxStackSize;
    public LuaVector<Instruction> code = new LuaVector<>(Instruction.class); // used to be Integer
    public LuaConstants51 luaConstants = new LuaConstants51(); // constants, prototypes
    public LuaDebugInfo51 debugInfo = new LuaDebugInfo51(); // line info, local variables, upvalues

    @Override
    public String toString() {
        return "LuaFunction{" +
                "source='" + source + '\'' +
                ", lineDefined=" + lineDefined +
                ", lastLineDefined=" + lastLineDefined +
                ", nups=" + nups +
                ", numparams=" + numparams +
                ", isVararg=" + isVararg +
                ", maxStackSize=" + maxStackSize +
                ", code=" + code +
                ", luaConstants=" + luaConstants +
                ", debugInfo=" + debugInfo +
                '}';
    }

    @Override
    public String getSource() {
        return this.source;
    }

    @Override
    public int getLineDefined() {
        return this.lineDefined;
    }

    @Override
    public int getNumParams() {
        return this.numparams;
    }

    @Override
    public int getIsVararg() {
        return this.isVararg;
    }

    @Override
    public int getMaxStackSize() {
        return this.maxStackSize;
    }

    @Override
    public LuaVector<Instruction> getCode() {
        return this.code;
    }

    @Override
    public LuaDebugInfo getDebugInfo() {
        return this.debugInfo;
    }

    @Override
    public LuaConstants getConstants() {
        return this.luaConstants;
    }

    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        this.source = LuaCFile.LoadString(file.header, buffer);
        this.lineDefined = LuaCFile.readInt(file.header, buffer);
        this.lastLineDefined = LuaCFile.readInt(file.header, buffer);
        this.nups = (byte) (buffer.get() & 0xFF);
        this.numparams = (byte) (buffer.get() & 0xFF);
        this.isVararg = (byte) (buffer.get() & 0xFF);
        this.maxStackSize = (byte) (buffer.get() & 0xFF);
        this.code.readFromFile(file, buffer);
        this.luaConstants.readFromFile(file, buffer);
        this.debugInfo.readFromFile(file, buffer);
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        LuaCFile.writeString(file.header, buffer, this.source == null ? "" : this.source);
        LuaCFile.writeInt(file.header, buffer, this.lineDefined);
        LuaCFile.writeInt(file.header, buffer, this.lastLineDefined);
        buffer.put(nups);
        buffer.put(numparams);
        buffer.put(isVararg);
        buffer.put(maxStackSize);
        this.code.writeToFile(file, buffer);
        this.luaConstants.writeToFile(file, buffer);
        this.debugInfo.writeToFile(file, buffer);
    }
}
