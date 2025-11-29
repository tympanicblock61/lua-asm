package org.tympanic.solarflare.luaasm.visit;

import org.tympanic.solarflare.luaasm.LuaFunction;
import org.tympanic.solarflare.luaasm.LuaVector;
import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.versions.LuaVersion;

public abstract class LuaVisitor {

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
        walkFunction(root);
    }

    protected void walkFunction(LuaFunction fn) {
        this.currentFunction = fn;
        this.currentList = fn.code;

        for (currentIndex = 0; currentIndex < currentList.values.length; currentIndex++) {
            currentInstruction = currentList.values[currentIndex];
            dispatchInstruction(currentInstruction);
        }

        for (LuaFunction child : fn.luaConstants.protos) {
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
