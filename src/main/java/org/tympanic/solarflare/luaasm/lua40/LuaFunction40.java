package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaConstants;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaDebugInfo;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;
import java.util.Arrays;

public class LuaFunction40 implements LuaFunction {
    //    LuaString source;
//    if (header.size_of_int == 4) {
//        u32 linedefined;
//        u32 numparams;
//    } else {
//        u64 linedefined;
//        u64 numparams;
//    }
//    u8 is_vararg;
//
//    if (header.size_of_int == 4) {
//        u32 maxstacksize;
//    } else {
//        u64 maxstacksize;
//    }
//
//    LuaDebugInfo debugInfo;
//    LuaConstants luaConstants; // all other functions
//    if (header.size_of_int == 4) {
//        Vector<u32> code;
//    } else {
//        Vector<u64> code;
//    }

    public String source = null;
    public int lineDefined = 0;
    public int numparams = 0;
    public int isVararg = 0;
    public int maxstacksize = 0;
    public LuaDebugInfo40 debugInfo = new LuaDebugInfo40();
    public LuaConstants40 luaConstants = new LuaConstants40();
    public LuaVector<Instruction> code = new LuaVector<>(Instruction.class); // gonna need to add a way to add a custom reader to Vector during call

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
        return this.maxstacksize;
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
        this.numparams = LuaCFile.readInt(file.header, buffer);
        this.isVararg = buffer.get() & 0xFF;
        this.maxstacksize = LuaCFile.readInt(file.header, buffer);
        this.debugInfo.readFromFile(file, buffer);
        this.luaConstants.readFromFile(file, buffer);
        this.code.readFromFile(file, buffer);
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        LuaCFile.writeString(file.header, buffer, this.source == null ? "" : this.source);
        LuaCFile.writeInt(file.header, buffer, this.lineDefined);
        LuaCFile.writeInt(file.header, buffer, this.numparams);
        buffer.put((byte) this.isVararg);
        LuaCFile.writeInt(file.header, buffer, this.maxstacksize);
        this.debugInfo.writeToFile(file, buffer);
        this.luaConstants.writeToFile(file, buffer);
        this.code.writeToFile(file, buffer);
    }

    // oh shit ima have to make abstract clases for versions that dont have fields like those
    // ?? idk maybe im thinking too much
}
