package org.tympanic.solarflare.luaasm.common.interfaces;

import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.file.LuaVector;

import java.nio.ByteBuffer;

public interface LuaFunction extends LuaWritable {
    // common in lua function 4.0 - 5.1
    // source
    // lineDefined
    // numparams
    // isVararg
    // maxstacksize
    // code
    // debuginfo
    // luaconstants

    String getSource();
    int getLineDefined();
    int getNumParams();
    int getIsVararg();
    int getMaxStackSize();
    LuaVector<Instruction> getCode();
    LuaDebugInfo getDebugInfo();
    LuaConstants getConstants();
}
