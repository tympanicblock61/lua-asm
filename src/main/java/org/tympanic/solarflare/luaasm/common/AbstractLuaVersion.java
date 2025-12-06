package org.tympanic.solarflare.luaasm.common;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaVersion;

public abstract class AbstractLuaVersion implements LuaVersion {
    public static final int versionNumber = 0;
    public LuaInstructions instructions;

    public AbstractLuaVersion() {
        this.instructions = new LuaInstructions(this);
    }
}
