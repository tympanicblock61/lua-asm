package org.tympanic.solarflare.luaasm.versions;

import org.tympanic.solarflare.luaasm.instructions.LuaInstructions;

public abstract class AbstractLuaVersion implements LuaVersion {
    public static final int versionNumber = 0;
    public LuaInstructions instruction;

    public AbstractLuaVersion() {
        this.instruction = new LuaInstructions(this);
    }
}
