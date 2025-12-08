package org.tympanic.solarflare.luaasm.tools;

import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.InstructionVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.lua51.LuaFunction51;

import java.util.*;

public class Lua51MatchesVisitor extends LuaVisitor implements InstructionVisitor {
    public int i = 0;
    public int depth = 0;
    List<LuaFunction> flatList = new ArrayList<>();
    LuaCFile file;
    public boolean matches = true;

    public Lua51MatchesVisitor(LuaCFile original) {
        this.file = original;
        this.depth = -1;
        this.i = 0;


        Deque<LuaFunction> stack = new ArrayDeque<>();
        stack.push(original.topLevelFunction);
        while (!stack.isEmpty()) {
            LuaFunction fn = stack.pop();
            flatList.add(fn);

            LuaFunction[] children = fn.getConstants().getProtoTypes().values;
            for (int i = children.length - 1; i >= 0; i--) {
                stack.push(children[i]);
            }
        }
    }


    protected void walkFunction(LuaFunction fn) {
        if (!matches) return;
        depth+=1;

        LuaFunction51 current = (LuaFunction51) this.flatList.get(depth);
        LuaFunction51 orig = (LuaFunction51) fn;

        if (!Objects.equals(orig.source, current.source)) {
            System.out.println("This File does not match the original 0");
            this.matches = false;
            return;
        }
        if (!Objects.equals(orig.lineDefined, current.lineDefined)) {
            System.out.println("This File does not match the original 1");
            this.matches = false;
            return;
        }
        if (!Objects.equals(orig.lastLineDefined, current.lastLineDefined)) {
            System.out.println("This File does not match the original 2");
            this.matches = false;
            return;
        }
        if (!Objects.equals(orig.nups, current.nups)) {
            System.out.println("This File does not match the original 3");
            this.matches = false;
            return;
        }
        if (!Objects.equals(orig.numparams, current.numparams)) {
            System.out.println("This File does not match the original 4");
            this.matches = false;
            return;
        }
        if (!Objects.equals(orig.isVararg, current.isVararg)) {
            System.out.println("This File does not match the original 5");
            this.matches = false;
            return;
        }
        if (!Objects.equals(orig.maxStackSize, current.maxStackSize)) {
            System.out.println("This File does not match the original 6");
            this.matches = false;
            return;
        }

        if (current.luaConstants.constants.values.length != orig.luaConstants.constants.values.length) {
            System.out.println("This File does not match the original 7");
            this.matches = false;
            return;
        }

        for (int i = 0; i<orig.luaConstants.constants.values.length; i++) {
            if (orig.luaConstants.constants.values[i].type != current.luaConstants.constants.values[i].type) {
                System.out.println("This File does not match the origianl 8");
                this.matches = false;
                return;
            }
            if (!Objects.equals(orig.luaConstants.constants.values[i].data, current.luaConstants.constants.values[i].data)) {
                System.out.println(orig.luaConstants.constants.values[i].data);
                System.out.println(current.luaConstants.constants.values[i].data);
                System.out.println("This File does not match the origianl 9");
                this.matches = false;
                return;
            }
        }

        if (orig.luaConstants.protos.values.length != current.luaConstants.protos.values.length) {
            System.out.println("This File does not match the origianl 11");
            this.matches = false;
            return;
        }

        i = 0;

        super.walkFunction(fn);
    }
    @Override
    public void visitInstruction(Instruction insn) {
        if (!matches) return;
        if (!Objects.equals(this.flatList.get(depth).getCode().values[i], this.currentFunction.getCode().values[i]) && matches) {
            System.out.println(this.flatList.get(depth).getCode().values[i]);
            System.out.println(this.currentFunction.getCode().values[i]);
            System.out.println("This File does not match the original 10");
            this.matches = false;
            return;
        }
        i++;
    }
}
