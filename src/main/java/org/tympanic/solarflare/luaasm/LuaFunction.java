package org.tympanic.solarflare.luaasm;


import org.tympanic.solarflare.luaasm.instructions.Instruction;

import java.nio.ByteBuffer;

public class LuaFunction {
    public String source = null;
    public int lineDefined;
    public int lastLineDefined;
    public byte nups; // number of up values
    public byte numparams;
    public byte isVararg;
    public byte maxStackSize;
    public LuaVector<Instruction> code; // used to be Integer
    public LuaConstants luaConstants; // constants, prototypes
    public LuaDebugInfo debugInfo; // line info, local variables, upvalues

    public void loadFromFile(LuaCFile file, ByteBuffer buffer) {
        this.source = LuaCFile.LoadString(buffer, file.header.sizeT);
        this.lineDefined = (int) LuaCFile.readU32(buffer, file.header.endianness == 1);
        this.lastLineDefined = (int) LuaCFile.readU32(buffer, file.header.endianness == 1);
        this.nups = (byte) (buffer.get() & 0xFF);
        this.numparams = (byte) (buffer.get() & 0xFF);
        this.isVararg = (byte) (buffer.get() & 0xFF);
        this.maxStackSize = (byte) (buffer.get() & 0xFF);
        this.code = new LuaVector<>(Instruction.class);
        this.code.loadFromFile(file, buffer);
        this.luaConstants = new LuaConstants();
        this.luaConstants.loadFromFile(file, buffer);
        this.debugInfo = new LuaDebugInfo();
        this.debugInfo.loadFromFile(file, buffer);
    }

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
}
