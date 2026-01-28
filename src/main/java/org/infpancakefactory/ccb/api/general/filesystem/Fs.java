package org.infpancakefactory.ccb.api.general.filesystem;

import java.io.*;
import java.nio.file.Files;

public class Fs {
    public static boolean replaceDir(String from, String to) {
        try {
            copyDir(new File(System.getProperty("user.dir") + from), new File(System.getProperty("user.dir") + to));
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void copyDir(File src, File dst) throws IOException {
        if (!src.exists()) return;

        if (!dst.exists()) dst.mkdirs();

        for (File f : src.listFiles()) {
            File d = new File(dst, f.getName());

            if (f.isDirectory()) {
                copyDir(f, d);
            } else {
                copy(f, d);
            }
        }
    }

    public static boolean copyAndReplaceFile(String src, String dst) {
        try {
            copy(
                    new File(System.getProperty("user.dir") + src),
                    new File(System.getProperty("user.dir") + dst)
            );
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean removeFiles(String src) {
        try {
            Files.delete(new File(System.getProperty("user.dir") + src).toPath());
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static void copy(File src, File dst) throws IOException {
        dst.getParentFile().mkdirs();

        try (InputStream in = new FileInputStream(src);
             OutputStream out = new FileOutputStream(dst)) {

            byte[] buf = new byte[8192];
            int len;
            while ((len = in.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
        }
    }

    public static boolean isFileExists(String f) {
        return new File(System.getProperty("user.dir") + f).exists();
    }

    public static boolean dirCopy(String path, String dest) {
        return replaceDir(path, dest);
    }
}
