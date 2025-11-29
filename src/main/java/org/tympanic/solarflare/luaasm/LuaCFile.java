package org.tympanic.solarflare.luaasm;

import org.tympanic.solarflare.luaasm.versions.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.versions.LuaVersions;
import org.tympanic.solarflare.luaasm.visit.LuaVisitor;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// maybe remove this? idk if its needed
public class LuaCFile {
    public static int LUAC_HEADERSIZE = 12;
    public static byte[] LUA_SIGNATURE = new byte[]{0x1B,76,117,97};
    public LuaHeader header;
    public AbstractLuaVersion luaVersion;
    public LuaFunction topLevelFunction;
    public LuaVisitor visitor;

    public void visit(LuaVisitor visitor) {
        this.visitor = visitor;
        if (topLevelFunction != null) {
            visitor.visit(topLevelFunction);
        }
    }

    public void fromFile(File file) {
        try (FileChannel ch = FileChannel.open(file.toPath())) {
            ByteBuffer buffer = ch.map(FileChannel.MapMode.READ_ONLY, 0, ch.size()).order(ByteOrder.LITTLE_ENDIAN);
            while (buffer.get() != LUA_SIGNATURE[0] && buffer.hasRemaining());

            int start = buffer.position()-1;
            buffer.position(start);

            header = readHeader(buffer);
            if (!Arrays.equals(header.signature, LUA_SIGNATURE)) {
                System.out.println("not a luac file");
                return;
            }

            LuaVersions versions = new LuaVersions();
            luaVersion = (AbstractLuaVersion) versions.getVersion(header);
            if (luaVersion == null) {
                System.out.println("can not find a valid lua version for the header, meaning its not supported");
                return;
            }
            if (visitor != null && visitor.version == null) visitor.version = luaVersion;

            buffer.order(this.header.endianness == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);

            topLevelFunction = new LuaFunction();
            topLevelFunction.loadFromFile(this, buffer);

            if (visitor != null) visitor.visit(topLevelFunction);
        } catch (IOException ignored) {
            ignored.printStackTrace();
        }
    }

    public static LuaHeader readHeader(ByteBuffer buffer) {
        // lundump.c -> luaU_undump -> LoadHeader -> luaU_header
        LuaHeader h = new LuaHeader();
        buffer.get(h.signature);
        h.version = buffer.get() & 0xFF;
        h.format = buffer.get() & 0xFF;
        h.endianness = buffer.get() & 0xFF; // 1 or 0 ? idk which is little or big
        h.intSize = buffer.get() & 0xFF;
        h.sizeT = buffer.get() & 0xFF;
        h.instructionSize = buffer.get() & 0xFF;
        h.numberSize = buffer.get() & 0xFF;
        h.isIntegral = buffer.get() & 0xFF;
        return h;
    }

    public static String LoadString(ByteBuffer buffer, int sizeT) {
        long size;
        if (sizeT == 4) {
            size = readU32(buffer, true);
        } else {
            size = readU64(buffer, true);
        }

        if (size == 0) return null;
        byte[] bytes = new byte[(int)size];
        buffer.get(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }
    public static long readU32(ByteBuffer buf, boolean littleEndian) {
        buf.order(littleEndian ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        int signed = buf.getInt();
        return signed & 0xFFFFFFFFL;
    }

    public static long readU64(ByteBuffer buf, boolean littleEndian) {
        buf.order(littleEndian ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        long signed = buf.getLong();

        BigInteger val = BigInteger.valueOf(signed);
        if (signed < 0) {
            val = val.add(BigInteger.ONE.shiftLeft(64));
        }
        return val.longValue();
    }
}
