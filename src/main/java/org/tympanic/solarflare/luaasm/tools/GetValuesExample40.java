package org.tympanic.solarflare.luaasm.tools;

import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.common.interfaces.InstructionVisitor;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.lua40.Lua40Visitor;
import org.tympanic.solarflare.luaasm.lua40.LuaFunction40;
import org.tympanic.solarflare.luaasm.lua40.instructions.*;

public class GetValuesExample40 extends LuaVisitor implements InstructionVisitor, Lua40Visitor {
    @Override
    protected void walkFunction(LuaFunction fn) {
        System.out.println("lua 4.0 enter function");
        super.walkFunction(fn);
        System.out.println("lua 4.0 exit function");
    }

    Instruction lastInsn = null;

    @Override
    public void visitInstruction(Instruction insn) {
        //System.out.println(insn);
    }

    @Override
    public void visitSETLOCAL(SetLocalInstruction instruction) {
        //System.out.println("set local");
    }

    @Override
    public void visitSETGLOBAL(SetGlobalInstruction insn) {
        lastInsn = currentList.values[currentIndex-1];
        if (lastInsn == null) return;
        if (currentFunction instanceof LuaFunction40 fn) {
            String varName = fn.luaConstants.StringConstants.get(insn.U);

            String value = null;
            if (lastInsn instanceof PushStringInstruction ps) {
                value = fn.luaConstants.StringConstants.get(ps.U);
            }
            if (lastInsn instanceof PushIntInstruction pi) {
                value = String.valueOf(pi.S);
            }
            if (lastInsn instanceof PushNumInstruction pn) {
                value = String.valueOf(pn.U);
            }
            if (lastInsn instanceof PushNilInstruction) {
                value = "nil";
            }
            if (lastInsn instanceof PushNegNumInstruction pnn) {
                value = String.valueOf(-(pnn.U));
            }
            if (lastInsn instanceof PushUpValueInstruction pus) {
                value = "UpValue: "+pus.U;
            }
            if (lastInsn instanceof  PushSelfInstruction ps) {
                value = "self: "+ps.U;
            }
            if (lastInsn instanceof GetGlobalInstruction gg) {
                value = ((LuaFunction40)topLevel).luaConstants.StringConstants.values[gg.U];
            }
            if (lastInsn instanceof GetLocalInstruction gl) {
                value = fn.debugInfo.localVars.values[gl.U].varName;
            }
            if (lastInsn instanceof CallInstruction c) {
                value = "call: a: "+c.A+": b: "+c.B;
            }

            System.out.println(lastInsn.getClass().getSimpleName());
            System.out.println("[SETGLOBAL] " + varName + " = " + value);
        }
    }


}

