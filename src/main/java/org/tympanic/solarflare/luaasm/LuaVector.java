package org.tympanic.solarflare.luaasm;

import org.tympanic.solarflare.luaasm.instructions.Instruction;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class LuaVector<T> {
    public int size;
    public T[] values;
    public Class<T> type;

    public LuaVector(Class<T> type) {
        this.type = type;
        // initial capacity
        this.values = (T[]) Array.newInstance(type, 16);
        this.size = 0;
    }

    private void ensureCapacity(int needed) {
        if (needed <= values.length) return;
        int newCap = Math.max(values.length * 2, needed);
        values = Arrays.copyOf(values, newCap);
    }

    public void add(T value) {
        ensureCapacity(size + 1);
        values[size++] = value;
    }

    public void add(int index, T value) {
        ensureCapacity(size + 1);
        System.arraycopy(values, index, values, index + 1, size - index);
        values[index] = value;
        size++;
    }

    public void set(int index, T value) {
        values[index] = value;
    }

    public void remove(int index) {
        System.arraycopy(values, index + 1, values, index, size - index - 1);
        size--;
    }

    public T get(int index) {
        return values[index];
    }

    public void clear() {
        size = 0;
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(LuaCFile file, ByteBuffer buffer) {
        size = (int)LuaCFile.readU32(buffer, file.header.endianness == 1);
        values = (T[]) Array.newInstance(type, size);
        for (int i = 0; i<size; i++) {
            if (type == String.class) {
                values[i] = (T) LuaCFile.LoadString(buffer, file.header.sizeT);
            } else if (type == Integer.class) {
                values[i] = (T)(Integer)(int) LuaCFile.readU32(buffer, file.header.endianness == 1);
            } else if (type == LuaConstant.class) {
                values[i] = (T)(new LuaConstant());
                ((LuaConstant)values[i]).loadFromFile(file, buffer);
            } else if (type == LuaLocalVar.class) {
                values[i] = (T)(new LuaLocalVar());
                ((LuaLocalVar)values[i]).loadFromFile(file, buffer);
            } else if (type == Instruction.class) {
                int instruction = (int) LuaCFile.readU32(buffer, file.header.endianness == 1);
                values[i] = (T) file.luaVersion.instruction.fromInt(instruction);
            }
        }
    }

    @Override
    public String toString() {
        return "LuaVector[" + size +
                "]{"+ Arrays.toString(values) +
                '}';
    }
}
