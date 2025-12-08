package org.tympanic.solarflare.luaasm.lua51;

import org.tympanic.solarflare.luaasm.lua51.instructions.*;

public interface Lua51Visitor {
    default void visitMOVE(MoveInstruction instruction) {}
    default void visitLOADK(LoadConstantInstruction instruction) {}
    default void visitLOADBOOL(LoadBoolInstruction instruction) {}
    default void visitLOADNIL(LoadNilInstruction instruction) {}
    default void visitGETUPVAL(GetUpValueInstruction instruction) {}
    default void visitGETGLOBAL(GetGlobalInstruction instruction) {}
    default void visitGETTABLE(GetTableInstruction instruction) {}
    default void visitSETGLOBAL(SetGlobalInstruction instruction) {}
    default void visitSETUPVAL(SetUpValueInstruction instruction) {}
    default void visitSETTABLE(SetTableInstruction instruction) {}
    default void visitNEWTABLE(NewTableInstruction instruction) {}
    default void visitSELF(SelfInstruction instruction) {}
    default void visitADD(AdditionInstruction instruction) {}
    default void visitSUB(SubtractionInstruction instruction) {}
    default void visitMUL(MultiplicationInstruction instruction) {}
    default void visitDIV(DivisionInstruction instruction) {}
    default void visitMOD(ModInstruction instruction) {}
    default void visitPOW(PowerInstruction instruction) {}
    default void visitUNM(UNMInstruction instruction) {}
    default void visitNOT(NotInstruction instruction) {}
    default void visitLEN(LengthInstruction instruction) {}
    default void visitCONCAT(ConCatenationInstruction instruction) {}
    default void visitJMP(JumpInstruction instruction) {}
    default void visitEQ(EqualInstruction instruction) {}
    default void visitLT(LessThanInstruction instruction) {}
    default void visitLE(LessThanEqualInstruction instruction) {}
    default void visitTEST(TestInstruction instruction) {}
    default void visitTESTSET(TestSetInstruction instruction) {}
    default void visitCALL(CallInstruction instruction) {}
    default void visitTAILCALL(TailCallInstruction instruction) {}
    default void visitRETURN(ReturnInstruction instruction) {}
    default void visitFORLOOP(ForLoopInstruction instruction) {}
    default void visitFORPREP(ForPrepInstruction instruction) {}
    default void visitTFORLOOP(TForLoopInstruction instruction) {}
    default void visitSETLIST(SetListInstruction instruction) {}
    default void visitCLOSE(CloseInstruction instruction) {}
    default void visitCLOSURE(ClosureInstruction instruction) {}
    default void visitVARARG(VarArgInstruction instruction) {}
}

