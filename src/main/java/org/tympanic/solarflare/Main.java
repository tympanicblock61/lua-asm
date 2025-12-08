package org.tympanic.solarflare;

import dev.puzzleshq.solarflare.carutil.CoronaArchive;
import dev.puzzleshq.solarflare.carutil.io.CoronaArchiveReader;
import org.tympanic.solarflare.luaasm.common.interfaces.LuaFunction;
import org.tympanic.solarflare.luaasm.file.LuaCFile;
import org.tympanic.solarflare.luaasm.common.interfaces.Instruction;
import org.tympanic.solarflare.luaasm.file.LuaVector;
import org.tympanic.solarflare.luaasm.lua40.Lua40Opcodes;
import org.tympanic.solarflare.luaasm.lua40.Lua40Visitor;
import org.tympanic.solarflare.luaasm.lua40.LuaFunction40;
import org.tympanic.solarflare.luaasm.lua40.instructions.*;
import org.tympanic.solarflare.luaasm.lua51.*;
import org.tympanic.solarflare.luaasm.lua51.instructions.LoadConstantInstruction;
import org.tympanic.solarflare.luaasm.lua51.instructions.MoveInstruction;
import org.tympanic.solarflare.luaasm.common.AbstractLuaVersion;
import org.tympanic.solarflare.luaasm.common.interfaces.InstructionVisitor;
import org.tympanic.solarflare.luaasm.common.LuaVisitor;
import org.tympanic.solarflare.luaasm.tools.GetValuesExample40;
import org.tympanic.solarflare.luaasm.tools.Lua51MatchesVisitor;
import org.tympanic.solarflare.luaasm.tools.Lua51PrintVisitor;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException, URISyntaxException {

        File runDir = new File(".").getAbsoluteFile();
        File car = new File(runDir, "libs/resource.car");
        File output = new File(runDir, "libs/output");
        File jar = new File(runDir, "libs/unluac.jar");
        CoronaArchive archive = CoronaArchiveReader.fromFile(car);
        //archive.extractTo(output);

        File original = new File(runDir, "libs/test.lu");
        testMatches(original, new File(runDir, "libs/tests"));

        File in = new File(runDir, "libs/test.lu");
        File out = new File(runDir, "libs/test_out.lu");

        LuaCFile file = new LuaCFile();
//        file.fromFile(in);
//        file.visit(new Lua51PrintVisitor()); // does nothing just prints
//        file.toFile(out);
//
//        System.out.println("in vs out comparison");
//        System.out.println(Files.size(in.toPath()));
//        System.out.println(Files.size(out.toPath()));
//
//
//
        file = new LuaCFile();
        file.fromFile(new File(runDir, "libs/lua40.lu"));
        file.visit(new GetValuesExample40());
//
//        file = new LuaCFile();
//        file.fromFile(new File(runDir, "libs/output/main.lu"));
//        file.visit(new Lua51PrintVisitor());
//
//
//        System.out.println("sus file ahead");
//        file = new LuaCFile();
//        file.fromFile(new File(runDir, "libs/test.lu.B4480.luac"));
//        file.visit(new Lua51PrintVisitor());
//        // runs fine
//
//        System.out.println("sus file ahead");
//        file = new LuaCFile();
//        file.fromFile(new File(runDir, "libs/test.lu.B4440.luac"));
//        file.visit(new Lua51PrintVisitor());
//        System.out.println(Arrays.toString(((LuaConstants51) file.topLevelFunction.getConstants()).constants.values));
//
//        System.out.println("sus file ahead");
//        file = new LuaCFile();
//        file.fromFile(new File(runDir, "libs/test.lu.B4404.luac"));
//        file.visit(new Lua51PrintVisitor());
//        System.out.println(Arrays.toString(((LuaConstants51) file.topLevelFunction.getConstants()).constants.values));

    }

    public static void testMatches(File orig, File folder) {
        LuaCFile original = new LuaCFile();
        original.fromFile(orig);

        Lua51MatchesVisitor matches = new Lua51MatchesVisitor(original);
        LuaCFile others = new LuaCFile();

        for (File f : folder.listFiles()) {
            matches.depth = -1;
            matches.i = 0;
            matches.matches = true;
            others.visitor = null;

            others.fromFile(f);
            others.visit(matches);

            if (matches.matches) {
                System.out.println(orig.getName() + " matches " + f.getName());
            }
        }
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