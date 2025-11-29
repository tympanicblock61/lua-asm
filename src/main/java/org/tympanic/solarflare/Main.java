package org.tympanic.solarflare;

import dev.puzzleshq.solarflare.carutil.CoronaArchive;
import dev.puzzleshq.solarflare.carutil.io.CoronaArchiveReader;
import org.tympanic.solarflare.luaasm.LuaCFile;
import org.tympanic.solarflare.luaasm.LuaFunction;
import org.tympanic.solarflare.luaasm.instructions.Instruction;
import org.tympanic.solarflare.luaasm.instructions.lua51.GetGlobalInstruction;
import org.tympanic.solarflare.luaasm.instructions.lua51.LoadConstantInstruction;
import org.tympanic.solarflare.luaasm.instructions.lua51.MoveInstruction;
import org.tympanic.solarflare.luaasm.versions.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.versions.LuaVersion;
import org.tympanic.solarflare.luaasm.versions.LuaVersions;
import org.tympanic.solarflare.luaasm.visit.InstructionVisitor;
import org.tympanic.solarflare.luaasm.visit.LuaVisitor;
import org.tympanic.solarflare.luaasm.visit.versions.Lua51Visitor;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, URISyntaxException {

        File runDir = new File(".").getAbsoluteFile();
        File car = new File(runDir, "libs/resource.car");
        File output = new File(runDir, "libs/output");
        File jar = new File(runDir, "libs/unluac.jar");
        CoronaArchive archive = CoronaArchiveReader.fromFile(car);
        //archive.extractTo(output);

        LuaCFile file = new LuaCFile();
        file.visit(new LuaReplaceGetWithSet());
        file.fromFile(new File(runDir, "libs/output/main.lu"));

        for (Instruction instruction : file.topLevelFunction.code.values) {
            System.out.println(instruction);
        }

//        for (Instruction instruction : getInstructions(version, file.topLevelFunction.code.values)) {
//            if (instruction instanceof LoadConstantInstruction inst) {
//                System.out.println(instruction);
//                System.out.println(file.topLevelFunction.luaConstants.constants.values[inst.Bx]);
//
//            }
//        }


//        for (File file : output.listFiles()) {
//            if (file.isFile()) {
//                List<String> _args = new ArrayList<>();
//                _args.add(file.toString());
//                runJar(jar.toString(), new File(runDir, "libs/decomp/"+basename(file.toString())+".lua").toString(),_args);
//            }
//        }



    }

    static class LuaReplaceGetWithSet extends LuaVisitor implements InstructionVisitor, Lua51Visitor {

        @Override
        protected void walkFunction(LuaFunction fn) {
            super.walkFunction(fn);
        }

        @Override
        public void visitInstruction(Instruction insn) {
            System.out.println("visited generic instruction: "+insn.getClass().getSimpleName());
        }

        @Override
        public void visitMOVE(MoveInstruction insn) {
            System.out.println("visited move instruction: "+insn);
        }

        @Override
        public void visitLOADK(LoadConstantInstruction insn) {
            System.out.println("visited load constant instruction: "+insn);
        }

        @Override
        public void visitGETGLOBAL(GetGlobalInstruction insn) {
            System.out.println("visited get global instruction: "+insn);
        }
    }

    public static Instruction[] getInstructions(AbstractLuaVersion version, Integer[] instructions) {
        Instruction[] insts = new Instruction[instructions.length];
        for (int i = 0; i<instructions.length; i++) {
            insts[i] = version.instruction.fromInt(instructions[i]);
        }
        return insts;
    }


    public static void runJar(String jarPath, String output, List<String> args) {
        List<String> cmd = new ArrayList<>();
        cmd.add("java");
        cmd.add("-jar");
        cmd.add(jarPath);
        cmd.addAll(args);

        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.redirectOutput(ProcessBuilder.Redirect.appendTo(new File(output)));
        try {
            Process p = pb.start();
            int code = p.waitFor();

            System.out.println("Run finished with code: " + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String basename(String path) {
        if (path == null || path.isEmpty()) return path;

        // Normalize separators
        path = path.replace('\\', '/');

        // Strip directory
        int slash = path.lastIndexOf('/');
        String name = (slash >= 0) ? path.substring(slash + 1) : path;

        // Strip extension
        int dot = name.lastIndexOf('.');
        if (dot > 0) name = name.substring(0, dot);

        return name;
    }

}