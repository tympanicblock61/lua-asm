package org.tympanic.solarflare.luaasm.lua40;

import org.tympanic.solarflare.luaasm.common.interfaces.Opcode;

public enum Lua40Opcodes implements Opcode {
    /*----------------------------------------------------------------------
    name            args    stack before    stack after     side effects
    ------------------------------------------------------------------------*/
    OP_END,/*       -       -               (return)        no results      */
    OP_RETURN,/*    U       v_n-v_x(at u)   (return)        returns v_x-v_n */
    OP_CALL,/*      A B     v_n-v_1 f(at a) r_b-r_1         f(v1,...,v_n)   */
    OP_TAILCALL,/*  A B     v_n-v_1 f(at a) (return)        f(v1,...,v_n)   */
    OP_PUSHNIL,/*   U       -               nil_1-nil_u                     */
    OP_POP,/*       U       a_u-a_1         -                               */
    OP_PUSHINT,/*   S       -               (Number)s                       */
    OP_PUSHSTRING,/* K      -               KSTR[k]                         */
    OP_PUSHNUM,/*   N       -               KNUM[n]                         */
    OP_PUSHNEGNUM,/* N      -               -KNUM[n]                        */
    OP_PUSHUPVALUE,/* U     -               Closure[u]                      */
    OP_GETLOCAL,/*  L       -               LOC[l]                          */
    OP_GETGLOBAL,/* K       -               VAR[KSTR[k]]                    */
    OP_GETTABLE,/*  -       i t             t[i]                            */
    OP_GETDOTTED,/* K       t               t[KSTR[k]]                      */
    OP_GETINDEXED,/* L      t               t[LOC[l]]                       */
    OP_PUSHSELF,/*  K       t               t t[KSTR[k]]                    */
    OP_CREATETABLE,/* U     -               newarray(size = u)              */
    OP_SETLOCAL,/*  L       x               -               LOC[l]=x        */
    OP_SETGLOBAL,/* K       x               -               VAR[KSTR[k]]=x  */
    OP_SETTABLE,/*  A B     v a_a-a_1 i t   (pops b values) t[i]=v          */
    OP_SETLIST,/*   A B     v_b-v_1 t       t               t[i+a*FPF]=v_i  */
    OP_SETMAP,/*    U       v_u k_u - v_1 k_1 t     t       t[k_i]=v_i      */
    OP_ADD,/*       -       y x             x+y                             */
    OP_ADDI,/*      S       x               x+s                             */
    OP_SUB,/*       -       y x             x-y                             */
    OP_MULT,/*      -       y x             x*y                             */
    OP_DIV,/*       -       y x             x/y                             */
    OP_POW,/*       -       y x             x^y                             */
    OP_CONCAT,/*    U       v_u-v_1         v1..-..v_u                      */
    OP_MINUS,/*     -       x               -x                              */
    OP_NOT,/*       -       x               (x==nil)? 1 : nil               */
    OP_JMPNE,/*     J       y x             -               (x~=y)? PC+=s   */
    OP_JMPEQ,/*     J       y x             -               (x==y)? PC+=s   */
    OP_JMPLT,/*     J       y x             -               (x<y)? PC+=s    */
    OP_JMPLE,/*     J       y x             -               (x<y)? PC+=s    */
    OP_JMPGT,/*     J       y x             -               (x>y)? PC+=s    */
    OP_JMPGE,/*     J       y x             -               (x>=y)? PC+=s   */
    OP_JMPT,/*      J       x               -               (x~=nil)? PC+=s */
    OP_JMPF,/*      J       x               -               (x==nil)? PC+=s */
    OP_JMPONT,/*    J       x               (x~=nil)? x : - (x~=nil)? PC+=s */
    OP_JMPONF,/*    J       x               (x==nil)? x : - (x==nil)? PC+=s */
    OP_JMP,/*       J       -               -               PC+=s           */
    OP_PUSHNILJMP,/* -      -               nil             PC++;           */
    OP_FORPREP,/*   J                                                       */
    OP_FORLOOP,/*   J                                                       */
    OP_LFORPREP,/*  J                                                       */
    OP_LFORLOOP,/*  J                                                       */
    OP_CLOSURE/*    A B     v_b-v_1         closure(KPROTO[a], v_1-v_b)     */
}
