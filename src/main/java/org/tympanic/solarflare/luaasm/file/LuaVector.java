package org.tympanic.solarflare.luaasm.file;

import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaWritable;
import org.tympanic.solarflare.luaasm.lua51.LuaConstant51;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class LuaVector<T> implements LuaWritable {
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
    @Override
    public void readFromFile(LuaCFile file, ByteBuffer buffer) {
        size = LuaCFile.readInt(file.header, buffer);

        values = (T[]) Array.newInstance(type, size);
        for (int i = 0; i<size; i++) {
            if (type == String.class) {
                values[i] = (T) LuaCFile.LoadString(file.header, buffer);
            } else if (type == Integer.class) {
                values[i] = (T)(Integer)LuaCFile.readInt(file.header, buffer);
            } else if (type == LuaConstant51.class) {
                values[i] = (T)(new LuaConstant51());
                ((LuaConstant51)values[i]).readFromFile(file, buffer);
            } else if (type == LuaLocalVar.class) {
                values[i] = (T)(new LuaLocalVar());
                ((LuaLocalVar)values[i]).readFromFile(file, buffer);
            } else if (type == Instruction.class) {
                int instruction = LuaCFile.readInt(file.header, buffer);
                values[i] = (T) file.luaVersion.instructions.fromInt(instruction);
            } else if (type == LuaFunction.class) {
                values[i] = (T) file.luaVersion.readFunction(file, buffer);
            }
        }
    }

    @Override
    public void writeToFile(LuaCFile file, ByteBuffer buffer) {
        LuaCFile.writeInt(file.header, buffer, this.values.length);
        for (T value : values) {
            if (type == String.class) {
                LuaCFile.writeString(file.header, buffer, (String) value);
                //values[i] = (T) LuaCFile.LoadString(file.header, buffer);
            } else if (type == Integer.class) {
                LuaCFile.writeInt(file.header, buffer, (Integer)value);
                //values[i] = (T)(Integer)LuaCFile.readInt(file.header, buffer);
            } else if (type == LuaConstant51.class) {
                ((LuaConstant51)value).writeToFile(file, buffer);
                //values[i] = (T)(new LuaConstant51());
                //((LuaConstant51)values[i]).loadFromFile(file, buffer);
            } else if (type == LuaLocalVar.class) {
                ((LuaLocalVar)value).writeToFile(file, buffer);
                //values[i] = (T)(new LuaLocalVar());
                //((LuaLocalVar)values[i]).loadFromFile(file, buffer);
            } else if (type == Instruction.class) {
                LuaCFile.writeInt(file.header, buffer, ((Instruction)value).toInt(file.luaVersion));
                //int instruction = LuaCFile.readInt(file.header, buffer);
                //values[i] = (T) file.luaVersion.instruction.fromInt(instruction);
            } else if (type == LuaFunction.class) {
                ((LuaFunction)value).writeToFile(file, buffer);
                //values[i] = (T) file.luaVersion.readFunction(file, buffer);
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
