package com.drake360.emu;

import android.content.Context;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/** Lista os jogos da pasta games/ do app. */
public final class GameLibrary {

    private static final String[] EXTS = {".iso", ".xex"};

    private GameLibrary() {}

    public static File gamesDir(Context ctx) {
        File dir = new File(ctx.getExternalFilesDir(null), "games");
        if (!dir.exists()) dir.mkdirs();
        for (String sub : new String[] {"saves", "cache", "config"}) {
            new File(ctx.getExternalFilesDir(null), sub).mkdirs();
        }
        return dir;
    }

    public static List<File> scan(Context ctx) {
        List<File> out = new ArrayList<>();
        File[] files = gamesDir(ctx).listFiles();
        if (files == null) return out;
        Arrays.sort(files);
        for (File f : files) {
            if (f.isFile() && isGame(f.getName())) out.add(f);
        }
        return out;
    }

    public static boolean isGame(String name) {
        String n = name.toLowerCase(Locale.ROOT);
        for (String e : EXTS) {
            if (n.endsWith(e)) return true;
        }
        return false;
    }
}
