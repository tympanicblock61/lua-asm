package org.tympanic.solarflare.luaasm.versions;

import org.tympanic.solarflare.luaasm.LuaHeader;
import org.tympanic.solarflare.luaasm.instructions.Opcode;
import org.tympanic.solarflare.luaasm.versions.impl.LuaVersion51;

import java.util.HashMap;

public class LuaVersions {
    private static boolean initVersions = false;
    private static final HashMap<Integer, LuaVersion> versions = new HashMap<>();

    public LuaVersions() {
        if (!initVersions) {
            registerVersions();
        }
    }

    public void registerVersions() {
        versions.put(LuaVersion51.versionNumber, new LuaVersion51());
    }

    public LuaVersion getVersion(LuaHeader header) {
        if (versions.containsKey(header.version)) {
            try {
                LuaVersion version = versions.get(header.version);
                version.setImportantValues(header);
                return version;
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("could not create new instance of version for: " + header.version);
            }
        }
        return null;
    }
}
