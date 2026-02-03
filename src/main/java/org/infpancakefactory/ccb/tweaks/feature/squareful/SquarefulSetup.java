package org.infpancakefactory.ccb.tweaks.feature.squareful;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.api.general.network.download.Download;
import org.infpancakefactory.ccb.api.general.filesystem.Fs;
import org.infpancakefactory.ccb.api.general.zip.Zip;
import org.slf4j.Marker;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SquarefulSetup {
    private static final Marker MARKER = org.slf4j.MarkerFactory.getMarker( "SquarefulHelper");
    public static String dir = "/squareful/";

    public static String mainPack_DownloadLink = "https://cdn-alt.modrinth.com/data/rq4lDGdf/versions/8ZptoSaE/Squareful%E6%96%B9%E7%BA%B9v26.0.5.zip";
    public static String mainPack_zipFileName = "main_pack.zip";
    public static String mainPack_unzipDir = "/squareful/main_pack_files/";

    public static String mainPack0205_downloadLink = "https://mediafilez.forgecdn.net/files/4035/279/XeKrSquarePattern%20%E6%96%B9%E7%BA%B9%20main%20pack%20v2.5.zip";
    public static String mainPack0205_zipFileName = "mainPack0205.zip";
    public static String mainPack0205_unzipDir = "/squareful/mainPack0205_files/";

    public static String lightColor_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/551/XKSP%20%E6%B7%A1%E5%BD%A9%E4%BA%AE%E8%89%B2%20light%20color.zip";
    public static String lightColor_zipFileName = "lightColor.zip";
    public static String lightColor_unzipDir = "/squareful/lightColor_files/";

    public static String hollowShulker_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/553/XKSP%20%E9%95%82%E7%A9%BA%E6%BD%9C%E5%BD%B1%20hollow%20shulker.zip";
    public static String hollowShulker_zipFileName = "hollowShulker.zip";
    public static String hollowShulker_unzipDir = "/squareful/hollowShulker_files/";

    public static String altPainting_DownloadLink = "https://mediafilez.forgecdn.net/files/3811/557/XKSP%20%E6%97%A0%E6%8F%8F%E8%BE%B9%E7%94%BB%20alt%20paintings.zip";
    public static String altPainting_zipFileName = "altPainting.zip";
    public static String altPainting_unzipDir = "/squareful/altPainting_files/";

    public static int nameof0_3dModelLess = 3000;
    public static int nameof1_glassHorizontalCullFace = 8000;
    public static int nameof2_flowerArmor = 1100;
    public static int nameof3_tinyItemFrame = 1200;
    public static int nameof4_lightColor = 1300;
    public static int nameof5_hollowShulker = 1400;
    public static int nameof6_altPainting = 1500;
    public static int nameof7_mainPack020501_oldPolished = 1020501;

    public static boolean downloadPath() {

        CommonEntrypoint.LOG.info("Squareful Helper: Remove old");
        Fs.removeFiles(mainPack_unzipDir);
        Fs.removeFiles(lightColor_unzipDir);
        Fs.removeFiles(hollowShulker_unzipDir);
        Fs.removeFiles(altPainting_unzipDir);
        Fs.removeFiles(mainPack0205_unzipDir);

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Downloading...");
        var downloadInputList =
                Download.DownloadInputList.of(
                        Download.DownloadInput.from(dir, mainPack_zipFileName, mainPack_DownloadLink),
                        Download.DownloadInput.from(dir, mainPack0205_zipFileName, mainPack0205_downloadLink),
                        Download.DownloadInput.from(dir, lightColor_zipFileName, lightColor_DownloadLink),
                        Download.DownloadInput.from(dir, hollowShulker_zipFileName, hollowShulker_DownloadLink),
                        Download.DownloadInput.from(dir, altPainting_zipFileName, altPainting_DownloadLink)
                );
        var r = Download.downloadToPath(downloadInputList);
        return r.ifFailedPrint();
    }
    static boolean twoPackFileCopyAndReplace(String baseDir1, String addDir, String baseDir2) {
        return Fs.copyAndReplaceFile(baseDir1 + addDir, baseDir2 + addDir);
    }

    public static boolean checkAndSetup() {
        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Check Setup");

        if (!downloadPath())
            return false;

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Put Feature");

        ArrayList<Integer> feature = new ArrayList<>();
        //? 1.20.1
        //feature.add(10012001);
        //? 1.19.2
        //feature.add(10011902);
        //? 1.18.2
        //feature.add(10011802);

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Unzip mainPack");
        Zip.unzip(dir + mainPack_zipFileName, mainPack_unzipDir);
        if (SquarefulHelperConfig.N0_MODEL_3D_LESS.get())
            feature.add(SquarefulSetup.nameof0_3dModelLess);
        if (SquarefulHelperConfig.N1_GLASS_NO_HORIZONTAL_LINE.get())
            feature.add(SquarefulSetup.nameof1_glassHorizontalCullFace);
        if (SquarefulHelperConfig.N2_FLOWER_ARMOR.get())
            feature.add(SquarefulSetup.nameof2_flowerArmor);
        if (SquarefulHelperConfig.N3_TINY_ITEM_FRAME.get())
            feature.add(SquarefulSetup.nameof3_tinyItemFrame);
        if (SquarefulHelperConfig.N4_LIGHT_COLOR.get()) {
            feature.add(SquarefulSetup.nameof4_lightColor);
            CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Unzip lightColor...");
            Zip.unzip(dir + lightColor_zipFileName, lightColor_unzipDir);
        }
        if (SquarefulHelperConfig.N5_HOLLOW_SHULKER.get()) {
            CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Unzip hollowShulker...");
            feature.add(SquarefulSetup.nameof5_hollowShulker);
            Zip.unzip(dir + hollowShulker_zipFileName, hollowShulker_unzipDir);
        }
        if (SquarefulHelperConfig.N6_ALT_PAINTING.get()) {
            CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Unzip altPainting...");
            feature.add(SquarefulSetup.nameof6_altPainting);
            Zip.unzip(dir + altPainting_zipFileName, altPainting_unzipDir);
        }
        if (SquarefulHelperConfig.N7_MAIN_PACK_020501_OLD_POLISHED.get()) {
            feature.add(SquarefulSetup.nameof7_mainPack020501_oldPolished);
        }
        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Unzip mainPack 2.5");
        Zip.unzip(dir + mainPack0205_zipFileName, mainPack0205_unzipDir);

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Unzipped");

        return SquarefulSetup.setup(feature);
    }

    public static boolean setup(ArrayList<Integer> a) {

        for (int i : a) {
            if (i == nameof0_3dModelLess) {
                Fs.dirCopy("/squareful/main_pack_files/customization/fewer_3d_models", mainPack_unzipDir);
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": 3dModelLess Enabled");
            }
            if (i == nameof1_glassHorizontalCullFace) {
                Fs.dirCopy("/squareful/main_pack_files/customization/glass_horizontal_cullface", mainPack_unzipDir);
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": glassHorizontalCullFace Enabled");
            }

            if (i == nameof2_flowerArmor) {
                Fs.dirCopy("/squareful/main_pack_files/customization/flower_armor", mainPack_unzipDir);
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature {}: flowerArmor Enabled", i);
            }
            if (i == nameof3_tinyItemFrame) {
                Fs.dirCopy("/squareful/main_pack_files/customization/tiny_item_framme", mainPack_unzipDir);
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": tinyItemFrame Enabled");
            }

            if (i <= 10012048 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/format_48", mainPack_unzipDir);

            if (i <= 10012042 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/format_42", mainPack_unzipDir);

            if (i <= 10012027 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/format_27", mainPack_unzipDir);

            if (i <= 10012002 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.20.2_3_4", mainPack_unzipDir);

            if (i <= 10012001 && i >= 10000000) {
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.20.1", mainPack_unzipDir);
                File file = new File(mainPack_unzipDir + "pack.mcmeta"); // 替换为你的文件路径
                try {
                    List<String> lines = Files.readAllLines(Paths.get(System.getProperty("user.dir") + file));
                    lines.set(2, "    \"pack_format\": 15,"); // 修改第3行（索引从0开始）
                    Files.write(Paths.get(System.getProperty("user.dir") + file), lines);
                } catch (IOException e) {
                    CommonEntrypoint.LOG.error(MARKER, "The Squareful 1.20.1 and older process is failed.");
                }
            }

            if (i <= 10011903 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.19.3", mainPack_unzipDir);

            if (i <= 10011902 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.19.2", mainPack_unzipDir);

            if (i <= 10011802 && i >= 10000000)
                Fs.dirCopy("/squareful/main_pack_files/older_version/1.18", mainPack_unzipDir);

            if (i == 2100)
                Fs.dirCopy("/squareful/main_pack_files/older_version/create050", mainPack_unzipDir);

            if (i == nameof4_lightColor) {
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": lightColor Enabled");
                Fs.dirCopy(lightColor_unzipDir + "assets/", mainPack_unzipDir + "assets/");
                Fs.removeFiles(lightColor_unzipDir);
            }
            if (i == nameof5_hollowShulker) {
                Fs.dirCopy(hollowShulker_unzipDir + "assets/", mainPack_unzipDir + "assets/");
                Fs.removeFiles(hollowShulker_unzipDir);
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": hollowShulker Enabled");
            }
            if (i == nameof6_altPainting) {
                Fs.dirCopy(altPainting_unzipDir + "assets/", mainPack_unzipDir + "assets/");
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": altPainting Enabled");
                Fs.removeFiles(altPainting_unzipDir);
            }

            if (i == nameof7_mainPack020501_oldPolished) {
                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Feature " + i + ": oldPolished In Progress...");
                // model andesite
                var double_polished_andesite_slab = "assets/minecraft/models/block/double_polished_andesite_slab.json";
                var polished_andesite_slab = "assets/minecraft/models/block/double_polished_andesite_slab.json";

                var polished_andesite_model = "assets/minecraft/models/block/polished_andesite.json";
                var polished_andesite_slab_model = "assets/minecraft/models/block/polished_andesite_slab.json";
                var polished_andesite_slab_top_model = "assets/minecraft/models/block/polished_andesite_slab_top.json";

                var polished_andesite_stairs_model = "assets/minecraft/models/block/polished_andesite_stairs.json";
                var polished_andesite_stairs_inner_model = "assets/minecraft/models/block/polished_andesite_stairs_inner.json";
                var polished_andesite_stairs_outer_model = "assets/minecraft/models/block/polished_andesite_stairs_outer.json";

                var polished_andesite_model2 = "assets/minecraft/models/block/polished_andesite2.json";
                var polished_andesite_model3 = "assets/minecraft/models/block/polished_andesite3.json";
                var polished_andesite_model4 = "assets/minecraft/models/block/polished_andesite4.json";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished modelAndesite......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, double_polished_andesite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_slab_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_slab_top_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_stairs_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_stairs_inner_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_stairs_outer_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_model2, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_model3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_model4, mainPack_unzipDir);

                // model diorite

                var double_polished_diorite_slab = "assets/minecraft/models/block/double_polished_diorite_slab.json";
                var polished_diorite_slab = "assets/minecraft/models/block/double_polished_diorite_slab.json";

                var polished_diorite_model = "assets/minecraft/models/block/polished_diorite.json";
                var polished_diorite_slab_model = "assets/minecraft/models/block/polished_diorite_slab.json";
                var polished_diorite_slab_top_model = "assets/minecraft/models/block/polished_diorite_slab_top.json";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished modelDiorite......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, double_polished_diorite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, double_polished_diorite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_slab_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_slab_top_model, mainPack_unzipDir);

                var polished_diorite_stairs_model = "assets/minecraft/models/block/polished_diorite_stairs.json";
                var polished_diorite_stairs_inner_model = "assets/minecraft/models/block/polished_diorite_stairs_inner.json";
                var polished_diorite_stairs_outer_model = "assets/minecraft/models/block/polished_diorite_stairs_outer.json";

                var polished_diorite_model2 = "assets/minecraft/models/block/polished_diorite2.json";
                var polished_diorite_model3 = "assets/minecraft/models/block/polished_diorite3.json";
                var polished_diorite_model4 = "assets/minecraft/models/block/polished_diorite4.json";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished modelDiorite2......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_stairs_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_stairs_inner_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_stairs_outer_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_model2, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_model3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_model4, mainPack_unzipDir);

                // model granite


                var double_polished_granite_slab = "assets/minecraft/models/block/double_polished_granite_slab.json";
                var polished_granite_slab = "assets/minecraft/models/block/double_polished_granite_slab.json";

                var polished_granite_model = "assets/minecraft/models/block/polished_granite.json";
                var polished_granite_slab_model = "assets/minecraft/models/block/polished_granite_slab.json";
                var polished_granite_slab_top_model = "assets/minecraft/models/block/polished_granite_slab_top.json";

                var polished_granite_stairs_model = "assets/minecraft/models/block/polished_granite_stairs.json";
                var polished_granite_stairs_inner_model = "assets/minecraft/models/block/polished_granite_stairs_inner.json";
                var polished_granite_stairs_outer_model = "assets/minecraft/models/block/polished_granite_stairs_outer.json";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished modelGranite......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, double_polished_granite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_slab, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_slab_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_slab_top_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_stairs_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_stairs_inner_model, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_stairs_outer_model, mainPack_unzipDir);

                var polished_granite_model2 = "assets/minecraft/models/block/polished_granite2.json";
                var polished_granite_model3 = "assets/minecraft/models/block/polished_granite3.json";
                var polished_granite_model4 = "assets/minecraft/models/block/polished_granite4.json";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished modelGranite2......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_model2, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_model3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_model4, mainPack_unzipDir);

                // polished andesite
                // png
                var polished_andesite_png = "assets/minecraft/textures/block/polished_andesite.png";
                var polished_andesite_png1 = "assets/minecraft/textures/block/polished_andesite1.png";
                var polished_andesite_png2 = "assets/minecraft/textures/block/polished_andesite2.png";
                var polished_andesite_png3 = "assets/minecraft/textures/block/polished_andesite3.png";
                var polished_andesite_png4 = "assets/minecraft/textures/block/polished_andesite4.png";
                var polished_andesite_png_end = "assets/minecraft/textures/block/polished_andesite_end.png";
                var polished_andesite_png_side = "assets/minecraft/textures/block/polished_andesite_side.png";
                var polished_andesite_png_side3 = "assets/minecraft/textures/block/polished_andesite_side3.png";
                var polished_andesite_png_top = "assets/minecraft/textures/block/polished_andesite_top.png";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished textureAndesite......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png1, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png2, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png4, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png_end, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png_side, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png_side3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_andesite_png_top, mainPack_unzipDir);

                // polished diorite
                // png
                var polished_diorite_png = "assets/minecraft/textures/block/polished_diorite.png";
                var polished_diorite_png1 = "assets/minecraft/textures/block/polished_diorite1.png";
                var polished_diorite_png2 = "assets/minecraft/textures/block/polished_diorite2.png";
                var polished_diorite_png3 = "assets/minecraft/textures/block/polished_diorite3.png";
                var polished_diorite_png4 = "assets/minecraft/textures/block/polished_diorite4.png";
                var polished_diorite_png_end = "assets/minecraft/textures/block/polished_diorite_end.png";
                var polished_diorite_png_side = "assets/minecraft/textures/block/polished_diorite_side.png";
                var polished_diorite_png_side3 = "assets/minecraft/textures/block/polished_diorite_side3.png";
                var polished_diorite_png_top = "assets/minecraft/textures/block/polished_diorite_top.png";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished textureDiorite......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png1, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png2, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png4, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png_end, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png_side, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png_side3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_diorite_png_top, mainPack_unzipDir);

                var polished_granite_png = "assets/minecraft/textures/block/polished_granite.png";
                var polished_granite_png1 = "assets/minecraft/textures/block/polished_granite1.png";
                var polished_granite_png2 = "assets/minecraft/textures/block/polished_granite2.png";
                var polished_granite_png3 = "assets/minecraft/textures/block/polished_granite3.png";
                var polished_granite_png4 = "assets/minecraft/textures/block/polished_granite4.png";
                var polished_granite_png_end = "assets/minecraft/textures/block/polished_granite_end.png";
                var polished_granite_png_side = "assets/minecraft/textures/block/polished_granite_side.png";
                var polished_granite_png_side3 = "assets/minecraft/textures/block/polished_granite_side3.png";
                var polished_granite_png_top = "assets/minecraft/textures/block/polished_granite_top.png";

                CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: oldPolished textureGranite......");

                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png1, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png2, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png4, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png_end, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png_side, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png_side3, mainPack_unzipDir);
                twoPackFileCopyAndReplace(mainPack0205_unzipDir, polished_granite_png_top, mainPack_unzipDir);

            }
        }

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Zipped");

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

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Resource Clear");

        cleanResource();

        CommonEntrypoint.LOG.info(MARKER, "Squareful Helper: Done.");

        return true;
    }

    public static void cleanResource() {
        Fs.removeFiles("/squareful/" + mainPack_zipFileName);
        Fs.removeFiles("/squareful/" + mainPack0205_zipFileName);
        Fs.removeFiles("/squareful/" + lightColor_zipFileName);
        Fs.removeFiles("/squareful/" + hollowShulker_zipFileName);
        Fs.removeFiles("/squareful/" + altPainting_zipFileName);

        Fs.removeFiles(mainPack_unzipDir);
        Fs.removeFiles(mainPack0205_unzipDir);
        Fs.removeFiles(altPainting_unzipDir);
        Fs.removeFiles(hollowShulker_unzipDir);
        Fs.removeFiles(lightColor_unzipDir);
    }
}
