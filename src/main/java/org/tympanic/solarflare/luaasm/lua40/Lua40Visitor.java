package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.lua40.instructions.*;

public interface Lua40Visitor {
    default void visitEND(EndInstruction instruction) {}
    default void visitRETURN(ReturnInstruction instruction) {}
    default void visitCALL(CallInstruction instruction) {}
    default void visitTAILCALL(TailCallInstruction instruction) {}
    default void visitPUSHNIL(PushNilInstruction instruction) {}
    default void visitPOP(PopInstruction instruction) {}
    default void visitPUSHINT(PushIntInstruction instruction) {}
    default void visitPUSHSTRING(PushStringInstruction instruction) {}
    default void visitPUSHNUM(PushNumInstruction instruction) {}
    default void visitPUSHNEGNUM(PushNegNumInstruction instruction) {}
    default void visitPUSHUPVALUE(PushUpValueInstruction instruction) {}
    default void visitGETLOCAL(GetLocalInstruction instruction) {}
    default void visitGETGLOBAL(GetGlobalInstruction instruction) {}
    default void visitGETTABLE(GetTableInstruction instruction) {}
    default void visitGETDOTTED(GetDottedInstruction instruction) {}
    default void visitGETINDEXED(GetIndexedInstruction instruction) {}
    default void visitPUSHSELF(PushSelfInstruction instruction) {}
    default void visitCREATETABLE(CreateTableInstruction instruction) {}
    default void visitSETLOCAL(SetLocalInstruction instruction) {}
    default void visitSETGLOBAL(SetGlobalInstruction instruction) {}
    default void visitSETTABLE(SetTableInstruction instruction) {}
    default void visitSETLIST(SetListInstruction instruction) {}
    default void visitSETMAP(SetMapInstruction instruction) {}
    default void visitADD(AddInstruction instruction) {}
    default void visitADDI(AddIInstruction instruction) {}
    default void visitSUB(SubInstruction instruction) {}
    default void visitMULT(MultInstruction instruction) {}
    default void visitDIV(DivInstruction instruction) {}
    default void visitPOW(PowInstruction instruction) {}
    default void visitCONCAT(ConCatInstruction instruction) {}
    default void visitMINUS(MinusInstruction instruction) {}
    default void visitNOT(NotInstruction instruction) {}
    default void visitJMPNE(JumpNEInstruction instruction) {}
    default void visitJMPEQ(JumpEQInstruction instruction) {}
    default void visitJMPLT(JumpLTInstruction instruction) {}
    default void visitJMPLE(JumpLEInstruction instruction) {}
    default void visitJMPGT(JumpGTInstruction instruction) {}
    default void visitJMPGE(JumpGEInstruction instruction) {}
    default void visitJMPT(JumpTInstruction instruction) {}
    default void visitJMPF(JumpFInstruction instruction) {}
    default void visitJMPONT(JumpONTInstruction instruction) {}
    default void visitJMPONF(JumpONFInstruction instruction) {}
    default void visitJMP(JumpInstruction instruction) {}
    default void visitPUSHNILJMP(PushNilJumpInstruction instruction) {}
    default void visitFORPREP(ForPrepInstruction instruction) {}
    default void visitFORLOOP(ForLoopInstruction instruction) {}
    default void visitLFORPREP(LForPrepInstruction instruction) {}
    default void visitLFORLOOP(LForLoopInstruction instruction) {}
    default void visitCLOSURE(ClosureInstruction instruction) {}
}
