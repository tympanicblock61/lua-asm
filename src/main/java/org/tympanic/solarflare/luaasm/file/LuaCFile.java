package org.tympanic.solarflare.luaasm.file;

import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaHeader;
import org.tympanic.solarflare.luaasm.common.LuaVersions;
import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.lua51.LuaFunction51;
import org.tympanic.solarflare.luaasm.lua51.LuaHeader51;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

// maybe remove this? idk if its needed
public class LuaCFile {
    public static byte[] LUA_SIGNATURE = new byte[]{0x1B,76,117,97};
    public LuaHeader header;
    public AbstractLuaVersion luaVersion;
    public LuaFunction topLevelFunction;
    public LuaVisitor visitor;

    public void visit(LuaVisitor visitor) {
        this.visitor = visitor;
        if (visitor != null) {
            if (visitor.version == null && this.luaVersion != null) visitor.version = this.luaVersion;
            if (topLevelFunction != null) {
                visitor.visit(topLevelFunction);
            }
        }
    }

    public void fromFile(File file) {
        try (FileChannel ch = FileChannel.open(file.toPath())) {
            ByteBuffer buffer = ch.map(FileChannel.MapMode.READ_ONLY, 0, ch.size()).order(ByteOrder.LITTLE_ENDIAN);
            while (buffer.get() != LUA_SIGNATURE[0] && buffer.hasRemaining());

            int start = buffer.position()-1;
            buffer.position(start);

            // read magic, version, anything else is version specific

            buffer.position(start+4);
            int version = buffer.get() & 0xFF;

            LuaVersions versions = new LuaVersions();
            versions.registerVersions();
            luaVersion = (AbstractLuaVersion) versions.getVersion(version);

            if (luaVersion == null) {
                System.out.println("can not find a valid lua version for the header, meaning its not supported");
                return;
            }

            buffer.position(start);
            this.header = luaVersion.readHeader(buffer);

            luaVersion.setImportantValues(this.header);

            if (!Arrays.equals(header.getMagic(), LUA_SIGNATURE)) {
                System.out.println("not a luac file");
                return;
            }

            if (visitor != null && visitor.version == null) visitor.version = luaVersion;

            buffer.order(this.header.getEndianness() == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);

            topLevelFunction = luaVersion.readFunction(this, buffer);

            if (visitor != null) visitor.visit(topLevelFunction);
        } catch (IOException ignored) {
            ignored.printStackTrace();
        }
    }

    public void toFile(File file) {
        try (FileChannel ch = FileChannel.open(file.toPath(), StandardOpenOption.CREATE, StandardOpenOption.READ, StandardOpenOption.WRITE)) {
            ByteBuffer buffer = ch.map(FileChannel.MapMode.READ_WRITE, 0, 1024 * 2).order(ByteOrder.LITTLE_ENDIAN);
            // TODO need to fix 1024 * 2 allocation


            // write header
            this.header.writeToFile(this, buffer);
            // write everything else :dave:
            this.topLevelFunction.writeToFile(this, buffer);
            System.out.println("should be this size?? :"+buffer.position());
            ch.truncate(buffer.position()); // buffer gets the last written position,

        } catch (IOException ignored) {}

    }

    public static void writeInt(LuaHeader header, ByteBuffer buffer, long value) {
        if (header.getSizeOfInt() == 4) {
            writeU32(buffer, header.getEndianness() == 1, value);
        } else {
            writeU64(buffer, header.getEndianness() == 1, value);
        }
    }
    public static void writeString(LuaHeader header, ByteBuffer buffer, String str) {
        if (str == null) {
            // Write size = 0
            writeInt(header, buffer, 0);
            return;
        }

        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);

        // Write length including null terminator if Lua expects it.
        // If you want EXACT symmetry with LoadString, don't add +1:
        writeInt(header, buffer, bytes.length);

        buffer.put(bytes);
    }
    public static int readInt(LuaHeader header, ByteBuffer buffer) {
        if (header.getSizeOfInt() == 4) {
            return (int) readU32(buffer, header.getEndianness() == 1);
        }
        return (int) readU64(buffer, header.getEndianness() == 1);
    }

    public static double readLuaNumber(LuaHeader header, ByteBuffer buffer) {
        long value = 0;
        boolean isIntSize = header.getSizeOfLuaNumber() == 4;
        if (isIntSize)
            value = readU32(buffer, header.getEndianness() == 1);
        else
            value = readU64(buffer, header.getEndianness() == 1);

        if (!(header instanceof LuaHeader51)) return (double) value;

        LuaHeader51 h51 = (LuaHeader51) header;

        if (h51.isIntegral == 0 && isIntSize)
            return Float.intBitsToFloat((int)value);
        if (h51.isIntegral == 0)
            return Double.longBitsToDouble(value);
        return value;

//        if (header instanceof LuaHeader51 h && h.isIntegral == 1) {
//            if (header.getSizeOfLuaNumber() == 4) {
//                // idk
//            }
//            return buffer.getDouble();
//        }
//        if (header.getSizeOfLuaNumber() == 4) {
//            return readU32(buffer, header.getEndianness() == 1);
//        }
//        return readU64(buffer, header.getEndianness() == 1);

    }

    public static void writeLuaNumber(LuaHeader header, ByteBuffer buffer, long luanumber) {
        if (header.getSizeOfLuaNumber() == 4) {
            writeU32(buffer, header.getEndianness() == 1, luanumber);
        } else {
            writeU64(buffer, header.getEndianness() == 1, luanumber);
        }
    }

    public static int getSizeT(LuaHeader header, ByteBuffer buffer) {
        if (header.getSizeOfSizeT() == 4) {
            return (int) readU32(buffer, header.getEndianness() == 1);
        }
        return (int) readU64(buffer, header.getEndianness() == 1);
    }

    public static String LoadString(LuaHeader header, ByteBuffer buffer) {
        long size;
        if (header.getVersion() >= 0x51) {
            size = getSizeT(header, buffer);
            // 5.1 and above
        } else {
            // 4.0 uses a regular int i believe, + it worked on the file
            size = readInt(header, buffer);
        }
        if (size == 0) return null;
        byte[] bytes = new byte[(int)size];
        buffer.get(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }
    public static void writeU32(ByteBuffer buf, boolean littleEndian, long value) {
        buf.order(littleEndian ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        buf.putInt((int)(value & 0xFFFFFFFFL));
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
    public static void writeU64(ByteBuffer buf, boolean littleEndian, long value) {
        buf.order(littleEndian ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);

        // Interpret the long as an unsigned 64-bit value:
        BigInteger bi = BigInteger.valueOf(value);
        if (bi.signum() < 0) {
            bi = bi.add(BigInteger.ONE.shiftLeft(64));
        }

        // Convert to 8 bytes
        byte[] bytes = bi.toByteArray();

        // Ensure exactly 8 bytes
        byte[] out = new byte[8];
        System.arraycopy(
                bytes,
                Math.max(0, bytes.length - 8),
                out,
                Math.max(0, 8 - bytes.length),
                Math.min(8, bytes.length)
        );

        // Write in selected order
        if (!littleEndian) {
            buf.put(out);
        } else {
            for (int i = 7; i >= 0; i--) buf.put(out[i]);
        }
    }
}
