package org.tympanic.solarflare.luaasm.common;

import org.tympanic.solarflare.luaasm.common.interfaces.LuaVersion;
import org.tympanic.solarflare.luaasm.lua40.LuaVersion40;
import org.tympanic.solarflare.luaasm.lua51.LuaVersion51;

import java.util.HashMap;

public class LuaVersions {
    private static boolean initVersions = false;
    public static final HashMap<Integer, LuaVersion> versions = new HashMap<>();

    public LuaVersions() {
        if (!initVersions) {
            registerVersions();
        }
    }

    public void registerVersions() {
        versions.put(LuaVersion40.versionNumber, new LuaVersion40());
        versions.put(LuaVersion51.versionNumber, new LuaVersion51());

        initVersions = true;
    }

    public LuaVersion getVersion(int version) {
        if (versions.containsKey(version)) {
            try {
                LuaVersion lVersion = versions.get(version);
                //lVersion.setImportantValues(version);
                return lVersion;
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("could not create new instance of version for: " + version);
            }
        }
        return null;
    }
}
