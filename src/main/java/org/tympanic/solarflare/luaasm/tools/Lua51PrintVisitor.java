package org.tympanic.solarflare.luaasm.tools;

import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.InstructionVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;

public class Lua51PrintVisitor extends LuaVisitor implements InstructionVisitor {
    int i = 0;

    @Override
    protected void walkFunction(LuaFunction fn) {
        System.out.println("lua 5.1 enter function");
        super.walkFunction(fn);
        i++;
        System.out.println("lua 5.1 exit function");
    }

    @Override
    public void visitInstruction(Instruction insn) {
        if (insn != null){
            System.out.println("Lua 5.1 instruction: "+i+": "+insn.getClass().getSimpleName());
        } else {
            System.out.println("Lua 5.1 instruction: "+i+": "+null);
        }
    }
}
