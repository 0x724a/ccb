package org.infpancakefactory.ccb.api.general.network.download;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Download {
    public static boolean downloadToPath(String dir, String fileName, String downloadLink) {
        try {
            Files.createDirectory(Paths.get(System.getProperty("user.dir") + dir));
        } catch (IOException ignored) {}
        try (InputStream in = new URL(downloadLink).openStream();
             FileOutputStream out = new FileOutputStream(System.getProperty("user.dir") + dir + fileName);
        ) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            return true;
        } catch (
                IOException e
        ) {
            e.printStackTrace();
            return false;
        }
    }
}
