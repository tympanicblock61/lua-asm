package org.tympanic.solarflare;

import dev.puzzleshq.solarflare.carutil.CoronaArchive;
import dev.puzzleshq.solarflare.carutil.io.CoronaArchiveReader;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.lua51.LuaConstants51;
import org.tympanic.solarflare.luaasm.lua51.instructions.GetGlobalInstruction;
import org.tympanic.solarflare.luaasm.lua51.instructions.LoadConstantInstruction;
import org.tympanic.solarflare.luaasm.lua51.instructions.MoveInstruction;
import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.InstructionVisitor;
import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.lua51.Lua51Visitor;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, URISyntaxException {

        File runDir = new File(".").getAbsoluteFile();
        File car = new File(runDir, "libs/resource.car");
        File output = new File(runDir, "libs/output");
        File jar = new File(runDir, "libs/unluac.jar");
        CoronaArchive archive = CoronaArchiveReader.fromFile(car);
        //archive.extractTo(output);

        File in = new File(runDir, "libs/test.lu");
        File out = new File(runDir, "libs/test_out.lu");

        LuaCFile file = new LuaCFile();
        file.fromFile(in);
        file.visit(new Lua51Visitor()); // does nothing just prints
        file.toFile(out);

        System.out.println("in vs out comparison");
        System.out.println(Files.size(in.toPath()));
        System.out.println(Files.size(out.toPath()));



        file = new LuaCFile();
        file.fromFile(new File(runDir, "libs/lua40.lu"));
        file.visit(new Lua40Visitor());

        file = new LuaCFile();
        file.fromFile(new File(runDir, "libs/output/main.lu"));
        file.visit(new Lua51Visitor());


        System.out.println("sus file ahead");
        file = new LuaCFile();
        file.fromFile(new File(runDir, "libs/test.lu.B4480.luac"));
        file.visit(new Lua51Visitor());
        // runs fine

        System.out.println("sus file ahead");
        file = new LuaCFile();
        file.fromFile(new File(runDir, "libs/test.lu.B4440.luac"));
        file.visit(new Lua51Visitor());
        System.out.println(Arrays.toString(((LuaConstants51) file.topLevelFunction.getConstants()).constants.values));

        System.out.println("sus file ahead");
        file = new LuaCFile();
        file.fromFile(new File(runDir, "libs/test.lu.B4404.luac"));
        file.visit(new Lua51Visitor());
        System.out.println(Arrays.toString(((LuaConstants51) file.topLevelFunction.getConstants()).constants.values));

    }

    static class Lua40Visitor extends LuaVisitor implements InstructionVisitor {

        @Override
        public void visitInstruction(Instruction insn) {
            if (insn != null) System.out.println("lua4.0 instruction: "+insn.getClass().getSimpleName());
            else System.out.println((Object) null);
        }
    }

    static class Lua51Visitor extends LuaVisitor implements InstructionVisitor {
        int i = 0;
        LuaCFile file;

        Lua51Visitor(LuaCFile original) {
            this.file = original;
            this.currentFunction = original.topLevelFunction;

        }

        protected void walkFunction(LuaFunction fn) {
            System.out.println("new function");
            super.walkFunction(fn);
            System.out.println("exit function");
        }
        @Override
        public void visitInstruction(Instruction insn) {
            if (insn != null) System.out.println("lua5.1 instruction: "+i+": "+insn.getClass().getSimpleName());
            else System.out.println((Object) null);
            i++;
        }
    }

    public static Instruction[] getInstructions(AbstractLuaVersion version, Integer[] instructions) {
        Instruction[] insts = new Instruction[instructions.length];
        for (int i = 0; i<instructions.length; i++) {
            insts[i] = version.instructions.fromInt(instructions[i]);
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