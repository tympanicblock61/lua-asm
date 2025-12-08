package org.tympanic.solarflare.luaasm.common;

import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.InstructionVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaVersion;
import org.tympanic.solarflare.luaasm.lua51.LuaFunction51;
import org.tympanic.solarflare.luaasm.file.LuaVector;

public abstract class LuaVisitor {

    public LuaFunction topLevel;
    public LuaVersion version;
    public LuaFunction currentFunction;
    public LuaVector<Instruction> currentList;
    public int currentIndex;
    public Instruction currentInstruction;

    public LuaVisitor() {
    }

    public LuaVisitor(LuaVersion version) {
        this.version = version;
    }

    public final void visit(LuaFunction root) {
        this.topLevel = root;
        walkFunction(root);
    }

    protected void walkFunction(LuaFunction fn) {
        this.currentFunction = fn;
        this.currentList = fn.getCode();

        for (currentIndex = 0; currentIndex < currentList.values.length; currentIndex++) {
            currentInstruction = currentList.values[currentIndex];
            dispatchInstruction(currentInstruction);
        }

        for (LuaFunction child : fn.getConstants().getProtoTypes().values) {
            walkFunction(child);
        }
    }

    protected void dispatchInstruction(Instruction insn) {
        if (this instanceof InstructionVisitor iv) {
            iv.visitInstruction(insn);
        }

        version.dispatchToVersionVisitor(this, insn);
    }

    public void insertBefore(Instruction newInsn) {
        currentList.add(currentIndex, newInsn);
        currentIndex++;
    }

    public void insertAfter(Instruction newInsn) {
        currentList.add(currentIndex + 1, newInsn);
    }

    public void replaceWith(Instruction newInsn) {
        currentList.set(currentIndex, newInsn);
        currentInstruction = newInsn;
    }

    public void remove() {
        currentList.remove(currentIndex);
        currentIndex--;
    }
}
