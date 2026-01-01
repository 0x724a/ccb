package org.infpancakefactory.ccb.tweaks.squareful;

import org.infpancakefactory.ccb.tweaks.lib.Download;
import org.infpancakefactory.ccb.tweaks.lib.Fs;
import org.infpancakefactory.ccb.tweaks.lib.Zip;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;

public class SquarefulSetup {
    public static String dir = "/squareful/";

    public static String mainPack_DownloadLink = "https://cdn.modrinth.com/data/rq4lDGdf/versions/SgkCv96E/Squareful%E6%96%B9%E7%BA%B9v26.0.1.zip";
    public static String mainPack_zipFileName = "main_pack.zip";
    public static String mainPack_unzipDir = "/squareful/main_pack_files/";

    public static String flowerArmor_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/554/XKSP%20%E6%8A%AB%E8%8A%B1%E6%88%B4%E5%8F%B6%20flower%20armor.zip";
    public static String flowerArmor_zipFileName = "flowerArmor.zip";
    public static String flowerArmor_unzipDir = "/squareful/flowerArmor_files/";

    public static String tinyItemFrame_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/556/XKSP%20%E5%BE%AE%E5%B1%95%E7%A4%BA%E6%A1%86%20tiny%20item%20frame.zip";
    public static String tinyItemFrame_zipFileName = "tinyItemFrame.zip";
    public static String tinyItemFrame_unzipDir = "/squareful/tinyItemFrame_files/";

    public static String lightColor_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/551/XKSP%20%E6%B7%A1%E5%BD%A9%E4%BA%AE%E8%89%B2%20light%20color.zip";
    public static String lightColor_zipFileName = "lightColor.zip";
    public static String lightColor_unzipDir = "/squareful/lightColor_files/";

    public static String hollowShulker_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/553/XKSP%20%E9%95%82%E7%A9%BA%E6%BD%9C%E5%BD%B1%20hollow%20shulker.zip";
    public static String hollowShulker_zipFileName = "hollowShulker.zip";
    public static String hollowShulker_unzipDir = "/squareful/hollowShulker_files/";

    public static String altPainting_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/557/XKSP%20%E6%97%A0%E6%8F%8F%E8%BE%B9%E7%94%BB%20alt%20paintings.zip";
    public static String altPainting_zipFileName = "altPainting.zip";
    public static String altPainting_unzipDir = "/squareful/altPainting_files/";

    public static boolean downloadPath() {
        try {
            Files.delete(new File(mainPack_unzipDir).toPath());
            Files.delete(new File(flowerArmor_unzipDir).toPath());
            Files.delete(new File(tinyItemFrame_unzipDir).toPath());
            Files.delete(new File(lightColor_unzipDir).toPath());
            Files.delete(new File(hollowShulker_unzipDir).toPath());
            Files.delete(new File(altPainting_unzipDir).toPath());
        } catch (IOException ignored) {} finally {
            if (Download.downloadToPath(dir, mainPack_zipFileName, mainPack_DownloadLink))
                Zip.unzip(dir + mainPack_zipFileName, mainPack_unzipDir);

            if (Download.downloadToPath(dir, flowerArmor_zipFileName, flowerArmor_DownloadLink))
                Zip.unzip(dir + flowerArmor_zipFileName, flowerArmor_unzipDir);

            if (Download.downloadToPath(dir, tinyItemFrame_zipFileName, tinyItemFrame_DownloadLink))
                Zip.unzip(dir + tinyItemFrame_zipFileName, tinyItemFrame_unzipDir);

            if (Download.downloadToPath(dir, lightColor_zipFileName, lightColor_DownloadLink))
                Zip.unzip(dir + lightColor_zipFileName, lightColor_unzipDir);

            if (Download.downloadToPath(dir, hollowShulker_zipFileName, hollowShulker_DownloadLink))
                Zip.unzip(dir + hollowShulker_zipFileName, hollowShulker_unzipDir);

            if (Download.downloadToPath(dir, altPainting_zipFileName, altPainting_DownloadLink))
                Zip.unzip(dir + altPainting_zipFileName, altPainting_unzipDir);
        }

        return true;
    }
    public static boolean setup(ArrayList<Integer> a) {
        for (int i : a) {
            if (i == 3000) {
                Fs.dirCopy("/squareful/main_pack_files/customization/fewer_3d_models", mainPack_unzipDir);
            }
            if (i == 8000) {
                Fs.dirCopy("/squareful/main_pack_files/customization/galss_no_horizont", mainPack_unzipDir);
            }

            if (i <= 10012048 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/format_48", mainPack_unzipDir);

            if (i <= 10012042 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/format_42", mainPack_unzipDir);

            if (i <= 10012027 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/format_27", mainPack_unzipDir);

            if (i <= 10012002 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.20.2_3_4", mainPack_unzipDir);

            if (i <= 10012001 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.20.1", mainPack_unzipDir);

            if (i <= 10011903 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.19.3", mainPack_unzipDir);

            if (i <= 10011902 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.19.2", mainPack_unzipDir);

            if (i <= 10011802 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.18", mainPack_unzipDir);

            if (i == 2100)
                Fs.dirCopy("/squareful/main_pack_files/older_version/create050", mainPack_unzipDir);

            if (i == 1100) {
                Fs.dirCopy(flowerArmor_unzipDir + "assets/", mainPack_unzipDir + "assets/");
            }
            if (i == 1200) {
                Fs.dirCopy(tinyItemFrame_unzipDir + "assets/", mainPack_unzipDir + "assets/");
            }
            if (i == 1300) {
                Fs.dirCopy(lightColor_unzipDir + "assets/", mainPack_unzipDir + "assets/");
            }
            if (i == 1400) {
                Fs.dirCopy(hollowShulker_unzipDir + "assets/", mainPack_unzipDir + "assets/");
            }
            if (i == 1500) {
                Fs.dirCopy(altPainting_unzipDir + "assets/", mainPack_unzipDir + "assets/");
            }
        }

        Zip.zipped(
                "/squareful/main_pack_files",
                "/resourcepacks/DO_NOT_DISTRIBUTE_SQUAREFUL_HELPER_GENERATOR_FILE"
                        + new Random(114).nextInt(0, 1234) + LocalDateTime.now().getYear()
                        + "-" + LocalDateTime.now().getMonth().getValue()
                        + "-" + LocalDateTime.now().getDayOfMonth()
                        + "-" + LocalDateTime.now().getHour()
                        + "." + LocalDateTime.now().getMinute()
                        + "." + LocalDateTime.now().getSecond()
                        + ".zip"
        );

        return true;
    }
}
