package org.infpancakefactory.ccb.core.dyn.crn.displays;

import de.mrjulsen.crn.CreateRailwaysNavigator;
import de.mrjulsen.crn.api.core.CallDirection;
import de.mrjulsen.crn.api.core.ref.StationRef;
import de.mrjulsen.crn.api.core.snapshot.BoardEntry;
import de.mrjulsen.crn.api.core.snapshot.StopSnapshot;
import de.mrjulsen.crn.block.blockentity.AdvancedDisplayBlockEntity;
import de.mrjulsen.crn.block.display.properties.PlatformDisplayFocusSettings;
import de.mrjulsen.crn.block.properties.ETimeDisplay;
import de.mrjulsen.crn.client.ber.AdvancedDisplayRenderInstance;
import de.mrjulsen.crn.client.ber.variants.AbstractAdvancedDisplayRenderer;
import de.mrjulsen.crn.config.ModClientConfig;
import de.mrjulsen.crn.util.ModUtils;
import de.mrjulsen.mcdragonlib.client.ber.BERGraphics;
import de.mrjulsen.mcdragonlib.client.ber.BERLabel;
import de.mrjulsen.mcdragonlib.client.util.DLGraphics;
import de.mrjulsen.mcdragonlib.client.util.RenderUtils;
import de.mrjulsen.mcdragonlib.data.ETextAlignment;
import de.mrjulsen.mcdragonlib.util.DLColor;
import de.mrjulsen.mcdragonlib.util.TextUtils;
import de.mrjulsen.mcdragonlib.util.math.Point;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.infpancakefactory.ccb.core.dyn.crn.apis.Apis;
import org.infpancakefactory.ccb.core.dyn.crn.apis.Resources;
import org.infpancakefactory.ccb.core.dyn.crn.apis.Station;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PlatformMap implements AbstractAdvancedDisplayRenderer<PlatformDisplayFocusSettings> {

    public static ResourceLocation COLOR_ORGGRY = Resources.fromNamespaceAndPath(CreateRailwaysNavigator.MOD_ID, "textures/gui/map/orgw.png");
    public static ResourceLocation INLP = Resources.fromNamespaceAndPath(CreateRailwaysNavigator.MOD_ID, "textures/gui/map/inl4.png");

    ArrayList<Station> stations = new ArrayList<>();

    ArrayList<BERLabel> speedLabels = new ArrayList<>();
    ArrayList<BERLabel> exitSideLabels = new ArrayList<>();
    ArrayList<BERLabel> nextStationTextLabels = new ArrayList<>();

    ArrayList<BERLabel> stationLabels = new ArrayList<>();
    ArrayList<BERLabel> waitingAtStationLabels = new ArrayList<>();
    ArrayList<BERLabel> timeLabels = new ArrayList<>();

    float uv256 = 1f / 256f;

    double global_arrive_progress = 0d;

    public static class BERLabelIn {
        BERLabel label;
        public BERLabelIn(BERLabel label) {
            this.label = label;
        }
        public static SubwayMap.BERLabelIn create() {
            return new SubwayMap.BERLabelIn(new BERLabel());
        }

        public void render(DLGraphics graphics) {
            label.render(graphics);
        }

        public BERLabel getLabel() {
            return label;
        }
    }

    long lastGameTime = 0;
    int stat = 0;

    @Override
    public void update(Level level, BlockPos pos, BlockState state, AdvancedDisplayBlockEntity blockEntity, AdvancedDisplayRenderInstance parent, AdvancedDisplayBlockEntity.EUpdateReason data) {
        stations.clear();
        stationLabels.clear();
        waitingAtStationLabels.clear();
        timeLabels.clear();
        speedLabels.clear();
        exitSideLabels.clear();
        nextStationTextLabels.clear();
        try {
            addStations(blockEntity);
            renderStationText(blockEntity);
            renderWaitingAtStationText(blockEntity);
            renderSpeedLabel(blockEntity);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public void addStations(AdvancedDisplayBlockEntity blockEntity) {
        List<BoardEntry> board = blockEntity.getStops();
        if(board.isEmpty()) return;
        List<StationRef> allStops = board.get(0).stopovers();

        for (int renderIndex = 0, realIndex = 0, allStopsSize = allStops.size(); renderIndex < allStopsSize; renderIndex++, realIndex++) {
            var x = allStops.get(realIndex);
            ArrayList<Station> fakeStations = Apis.getFakeStations(x.tagName());
            stations.add(new Station(x.displayName(), "real_time_station", realIndex, renderIndex));
            for (int tempIndex = 1, getIndex = 0, fakeStationsSize = fakeStations.size(); tempIndex <= fakeStationsSize; tempIndex++, getIndex++) {
                Station station = fakeStations.get(getIndex);
                allStopsSize += 1;

                renderIndex += 1;
                station.setRenderIndex(renderIndex);
                station.setRealIndex(realIndex);

                stations.add(station);
            }
        }
    }

    public void renderSpeedLabel(AdvancedDisplayBlockEntity blockEntity) {
        var l1 = new BERLabel();
        l1.text.set(TextUtils.text((int) Math.abs(Math.round((ModUtils.calcSpeed(blockEntity.getTrainSpeed(), ModClientConfig.SPEED_UNIT.get())))) + "").withStyle(ChatFormatting.BOLD));
        l1.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 14f - 9f, 3f)));
        l1.verticalMaxScale.set(0.09f);
        l1.verticalMinScale.set(0.06f);
        l1.horizontalMaxScale.set(0.09f);
        l1.horizontalMinScale.set(0.09f);
        l1.horizontalAlign.set(ETextAlignment.CENTER);

        var l2 = new BERLabel();
        l2.text.set(TextUtils.text("Speed (km / h)"));
        l2.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 14f - 9f, 2.55f)));
        l2.verticalMaxScale.set(0.07f);
        l2.verticalMinScale.set(0.05f);
        l2.horizontalMaxScale.set(0.07f);
        l2.horizontalMinScale.set(0.07f);
        l2.horizontalAlign.set(ETextAlignment.CENTER);

        speedLabels.add(l1);
        speedLabels.add(l2);

        int doorOpenSide = blockEntity.relativeExitDirection.get().getAsByte();

        var l3 = new BERLabel();
        l3.text.set(TextUtils.text(doorOpenSide == 1 ? "右" : doorOpenSide == -1 ? "左" : "_"));
        l3.verticalMaxScale.set(0.12f);
        l3.verticalMinScale.set(0.12f);
        l3.horizontalMaxScale.set(0.12f);
        l3.horizontalMinScale.set(0.04f);
        l3.horizontalAlign.set(ETextAlignment.CENTER);
        l3.preferredWidth.set(blockEntity.getXSizeScaled() * 6f);
        l3.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 10F, 4.2f)));

        var l4 = new BERLabel();
        l4.text.set(TextUtils.text(doorOpenSide == 1 ? "Right" : doorOpenSide == -1 ? "Left" : ""));
        l4.horizontalMaxScale.set(0.06f);
        l4.horizontalMinScale.set(0.04f);
        l4.verticalMinScale.set(0.04f);
        l4.verticalMaxScale.set(0.06f);
        l4.horizontalAlign.set(ETextAlignment.CENTER);
        l4.preferredWidth.set(blockEntity.getXSizeScaled() * 6f);
        l4.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
        l4.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 10F, 5f)));

        exitSideLabels.add(l3);
        exitSideLabels.add(l4);
    }

    public void renderWaitingAtStationText(BERGraphics<AdvancedDisplayBlockEntity> graphics, int light) {
        AdvancedDisplayBlockEntity blockEntity = graphics.blockEntity();
        RenderUtils.renderTexture(
                COLOR_ORGGRY,
                graphics,
                new Vector3f(blockEntity.getXSizeScaled() * 2f,
                        graphics.blockEntity().getYSizeScaled() * 8f - 1.5F,
                        0.001f)
                ,
                3f,
                3F,
                uv256 * 0,
                uv256 * 0,
                uv256 * (256),
                uv256 * (256),
                graphics.blockEntity().getBlockState().getValue(HorizontalDirectionalBlock.FACING),
                DLColor.fromABGR((0xFF << 24) | (getDisplaySettings(graphics.blockEntity()).getFontColor().getAsABGR() & 0x00FFFFFF)),
                false
        );
    }

    public void renderWaitingAtStationText(AdvancedDisplayBlockEntity blockEntity) {
        if (stations.isEmpty() || blockEntity.getCurrentStop().isEmpty()) return;
        Station station = stations.get(0);
        for (int i = stations.size() - 1; i >= 0; i--) {
            station = stations.get(i);
            if (station.getRealIndex() == blockEntity.getCurrentStop().get().stopIndex()) {
                break;
            }
        }
        ArrayList<String> stationTexts = station.getStationTexts();

        var art = new BERLabel();
        art.text.set(TextUtils.translate("map.org.rj.mcm.ecrn.this_station.arrival"));
        art.horizontalMaxScale.set(0.12f);
        art.horizontalMinScale.set(0.08f);
        art.verticalMinScale.set(0.08f);
        art.verticalMaxScale.set(0.12f);
        art.horizontalAlign.set(ETextAlignment.CENTER);
        art.preferredWidth.set(blockEntity.getXSizeScaled() * 3 + 0.5f);
        art.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
        art.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 4f, blockEntity.getYSizeScaled() * 5f)));
        waitingAtStationLabels.add(art);
        var departure = new BERLabel();

        departure.text.set(Component.literal(ModUtils.formatTime(blockEntity.getCurrentStop().get().scheduled().departure(), true)));
        departure.horizontalMaxScale.set(0.12f);
        departure.horizontalMinScale.set(0.08f);
        departure.verticalMinScale.set(0.08f);
        departure.verticalMaxScale.set(0.12f);
        departure.horizontalAlign.set(ETextAlignment.CENTER);
        departure.preferredWidth.set(blockEntity.getXSizeScaled() * 3 + 0.5f);
        departure.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
        departure.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 8f, blockEntity.getYSizeScaled() * 5f)));
        waitingAtStationLabels.add(departure);

        if (!stationTexts.isEmpty()) {
            var w1 = new BERLabel();
            w1.text.set(TextUtils.text(stationTexts.get(0)));
            w1.horizontalMaxScale.set(0.30f);
            w1.horizontalMinScale.set(0.08f);
            w1.verticalMinScale.set(0.08f);
            w1.verticalMaxScale.set(0.30f);
            w1.horizontalAlign.set(ETextAlignment.CENTER);
            w1.preferredWidth.set(blockEntity.getXSizeScaled() * 8 + 0.5f);
            w1.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            w1.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 3.5f, blockEntity.getYSizeScaled() * 6.8f)));
            waitingAtStationLabels.add(w1);
        }

        if (stationTexts.size() > 1) {
            var w2 = new BERLabel();
            w2.text.set(TextUtils.text(stationTexts.get(1)));
            w2.horizontalMaxScale.set(0.1f);
            w2.horizontalMinScale.set(0.05f);
            w2.verticalMinScale.set(0.05f);
            w2.verticalMaxScale.set(0.1f);
            w2.horizontalAlign.set(ETextAlignment.CENTER);
            w2.preferredWidth.set(blockEntity.getXSizeScaled() * 8 + 0.5f);
            w2.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            w2.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 4f, blockEntity.getYSizeScaled() * 8f - 0.5F)));
            waitingAtStationLabels.add(w2);
        }

        ArrayList<String> goTos = station.getGoTos();
        for (int i = 0, goTosSize = goTos.size(); i < goTosSize; i++) {
            String text = goTos.get(i);
            var w3 = new BERLabel();
            w3.text.set(TextUtils.text(text));
            w3.horizontalMaxScale.set(0.2f);
            w3.horizontalMinScale.set(0.04f);
            w3.verticalMinScale.set(0.04f);
            w3.verticalMaxScale.set(0.2f);
            w3.horizontalAlign.set(ETextAlignment.CENTER);
            w3.preferredWidth.set(blockEntity.getXSizeScaled() + 2f);
            w3.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            w3.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 16f - 8f, blockEntity.getYSizeScaled() * 16 - 3f - i * 2f)));
            waitingAtStationLabels.add(w3);
        }

        if (!goTos.isEmpty()) {
            var w4 = new BERLabel();
            w4.text.set(TextUtils.translate("map.org.rj.mcm.ecrn.transfer_zh"));
            w4.horizontalMaxScale.set(0.1f);
            w4.horizontalMinScale.set(0.04f);
            w4.verticalMinScale.set(0.04f);
            w4.verticalMaxScale.set(0.1f);
            w4.horizontalAlign.set(ETextAlignment.CENTER);
            w4.preferredWidth.set(blockEntity.getXSizeScaled() + 2f);
            w4.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            w4.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 16f - 8f, blockEntity.getYSizeScaled() * 16 - 3.4f - goTos.size() * 1f)));
            waitingAtStationLabels.add(w4);

            var w5 = new BERLabel();
            w5.text.set(TextUtils.translate("map.org.rj.mcm.ecrn.transfer_en"));
            w5.horizontalMaxScale.set(0.04f);
            w5.horizontalMinScale.set(0.04f);
            w5.verticalMinScale.set(0.04f);
            w5.verticalMaxScale.set(0.04f);
            w5.horizontalAlign.set(ETextAlignment.CENTER);
            w5.preferredWidth.set(blockEntity.getXSizeScaled() + 2f);
            w5.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            w5.position.set(Point.center(Point.of(blockEntity.getXSizeScaled() * 16f - 8f, blockEntity.getYSizeScaled() * 16 - 2.6f - goTos.size() * 1f)));
            waitingAtStationLabels.add(w5);
        }
    }

    public void renderStationText(AdvancedDisplayBlockEntity blockEntity) {

        float objectStart = 4F;
        float oneObject = (blockEntity.getXSizeScaled() * 16F - 8F) / (stations.size() - 1);
        float yPosBase = (blockEntity.getYSizeScaled() * 16) - 4f;

        for (int j = 0; j < stations.size(); j++) {
            Station station = stations.get(j);
            ArrayList<String> stationTexts = station.getStationTexts();
            if (stationTexts.isEmpty() || (blockEntity.getStops().get(0).stopovers().isEmpty())) continue;
            float yPos, yP2;
            if (station.getRenderIndex() % 2 == 0) {
                yPos = yPosBase + 0.4f;
                yP2 = yPosBase - 1f;
            } else {
                yPos = yPosBase - 1f;
                yP2 = yPosBase + 0.4f;
            }
            String color = "gry";
            if (station.getStatus().equals("real_time_station"))
                color = getColor(j);
            int doorOpenSide = blockEntity.relativeExitDirection.get().getAsByte();

            var direction = doorOpenSide == 1 ? "右" : doorOpenSide == -1 ? "左" : "_";
            var direction_en = doorOpenSide == 1 ? "4" : doorOpenSide == -1 ? "Left" : "";

            if (Objects.equals(color, "gld")) {
                var s0 = new BERLabel();
                var s0t = TextUtils.translate(
                        "map.org.rj.mcm.ecrn.next_station.next_zh",
                        stationTexts.get(0)
                ).getString();
                var s0t2 = TextUtils.translate(
                        "map.org.rj.mcm.ecrn.next_station.exit_zh", direction
                ).getString();
                var t0 = s0t + s0t2;
                var s0t3 = "";
                var s0t4 = "";
                if (stationTexts.size() > 1) {
                    s0t3 = TextUtils.translate(
                            "map.org.rj.mcm.ecrn.next_station.next_en",
                            stationTexts.get(1)
                    ).getString();
                    s0t4 = TextUtils.translate(
                            "map.org.rj.mcm.ecrn.next_station.exit_en",
                            direction_en
                    ).getString();
                    t0 = t0 + s0t3 + s0t4;
                }
                s0.text.set(Component.nullToEmpty(t0));
                s0.horizontalMaxScale.set(0.1f);
                s0.horizontalMinScale.set(0.1f);
                s0.verticalMinScale.set(0.1f);
                s0.verticalMaxScale.set(0.1f);
                s0.preferredWidth.set(blockEntity.getXSizeScaled() * 10f);
                s0.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
                s0.position.set(Point.of(3f, 2.5f));
                stationLabels.add(s0);
            }

            var s1 = new BERLabel();
            s1.text.set(TextUtils.text(stationTexts.get(0)));
            s1.horizontalMaxScale.set(0.07f);
            s1.horizontalMinScale.set(0.03f);
            s1.verticalMinScale.set(0.03f);
            s1.verticalMaxScale.set(0.07f);
            s1.horizontalAlign.set(ETextAlignment.CENTER);
            s1.preferredWidth.set(blockEntity.getXSizeScaled() + 0.5f);
            s1.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            s1.position.set(Point.center(Point.of(objectStart + oneObject * station.getRenderIndex() - (blockEntity.getXSizeScaled()) / 2f, yPos)));
            stationLabels.add(s1);

            var art = new BERLabel();
            art.text.set(TextUtils.text(ModUtils.formatTime(blockEntity.getStops().get(0).scheduled().arrival(), getDisplaySettings(blockEntity).getTimeDisplay() == ETimeDisplay.ETA)));
            art.horizontalMaxScale.set(0.05f);
            art.horizontalMinScale.set(0.02f);
            art.verticalMinScale.set(0.02f);
            art.verticalMaxScale.set(0.05f);
            art.horizontalAlign.set(ETextAlignment.CENTER);
            art.preferredWidth.set(blockEntity.getXSizeScaled() + 0.5f);
            art.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
            art.position.set(Point.center(Point.of(objectStart + oneObject * station.getRenderIndex() - (blockEntity.getXSizeScaled()) / 2f, yP2)));
            //timeLabels.add(art);

            if (stationTexts.size() > 1) {
                var s2 = new BERLabel();
                s2.text.set(TextUtils.text(stationTexts.get(1)));
                s2.horizontalMaxScale.set(0.04f);
                s2.horizontalMinScale.set(0.01f);
                s2.verticalMinScale.set(0.01f);
                s2.verticalMaxScale.set(0.04f);
                s2.horizontalAlign.set(ETextAlignment.CENTER);
                s2.preferredWidth.set(blockEntity.getXSizeScaled() + 0.5f);
                s2.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
                s2.position.set(Point.center(Point.of(objectStart + oneObject * station.getRenderIndex() - (blockEntity.getXSizeScaled()) / 2f, yPos + 0.5f)));
                stationLabels.add(s2);

                if (stationTexts.size() <= 1) {
                    stationTexts.add(stationTexts.get(0));
                }
                if (Objects.equals(color, "gld")) {
                    var s3 = new BERLabel();
                    s3.text.set(TextUtils.translate("map.org.rj.mcm.ecrn.next_station.next_en", stationTexts.get(1)));
                    s3.horizontalMaxScale.set(0.06f);
                    s3.horizontalMinScale.set(0.01f);
                    s3.verticalMinScale.set(0.01f);
                    s3.verticalMaxScale.set(0.06f);
                    s3.preferredWidth.set(blockEntity.getXSizeScaled() * 6f);
                    s3.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
                    s3.position.set(Point.of(3f, 3.5f));
                    stationLabels.add(s3);
                }
            }

            ArrayList<String> goTos = station.getGoTos();
            for (int i = 0, goTosSize = goTos.size(); i < goTosSize; i++) {
                String text = goTos.get(i);
                var s4 = new BERLabel();
                s4.text.set(TextUtils.text(text));
                s4.horizontalMaxScale.set(0.04f);
                s4.horizontalMinScale.set(0.01f);
                s4.verticalMinScale.set(0.01f);
                s4.verticalMaxScale.set(0.04f);
                s4.backgroundColor.set(DLColor.fromInt(0xFF666666));
                s4.horizontalAlign.set(ETextAlignment.CENTER);
                s4.preferredWidth.set((float) blockEntity.getXSizeScaled());
                s4.horizontalScrollMode.set(BERLabel.EScrollMode.WHEN_NEEDED);
                s4.position.set(Point.center(Point.of(objectStart + oneObject * station.getRenderIndex() - (blockEntity.getXSizeScaled()) / 2f, yPos - 1.2f - i * 0.5f)));
                stationLabels.add(s4);
            }
        }
    }

    @Override
    public void renderTick(float deltaTime) {

    }

    @Override
    public void render(BERGraphics<AdvancedDisplayBlockEntity> graphics, float partialTick, AdvancedDisplayRenderInstance parent, int light, boolean backSide) {
        try {
            if (!(graphics.blockEntity().isWaitingAtStation() && graphics.blockEntity().isWaitingAtStation())){
                renderLine(graphics, light);
                for (BERLabel stationLabel : stationLabels) {
                    graphics.poseStack().pushPose();
                    stationLabel.render(graphics, light);
                    graphics.poseStack().popPose();
                }
                for (BERLabel speedLabel : speedLabels) {
                    speedLabel.render(graphics, light);
                }
                for (BERLabel x : exitSideLabels) {
                    x.render(graphics, light);
                }
                for (BERLabel x : timeLabels) {
                    x.render(graphics, light);
                }
            } else if (graphics.blockEntity().isWaitingAtStation()) {
                renderWaitingAtStationText(graphics, light);
                for (BERLabel x : waitingAtStationLabels) {
                    x.render(graphics, light);
                }
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }

    }

    public void renderLine(BERGraphics<AdvancedDisplayBlockEntity> graphics, int light) {
        var be = graphics.blockEntity();
        if(be == null || be.getCurrentStop().isEmpty()) return;
        var current = be.getCurrentStop().get();
        var pose = graphics.poseStack();

        pose.pushPose();
        pose.translate(0d, 0d, 0.001d);



        float objectStart = 4F;
        float oneObject =  (be.getXSizeScaled() * 16F - 8F) / (stations.size() - 1);
        var stationsSize = stations.size();
        var stationss = stations;
        for (int i = 0; i < stationsSize; i++) {
            Station station = stationss.get(i);
            boolean isFakeStation = false;
            String color = getColor(i);
            String color2 = "gry";
            if (i + 1 < stationsSize) {
                color2 = getColor(i);
            }

            ResourceLocation inlstation;
            if (color.equals("gld")) {
                inlstation = COLOR_ORGGRY;
            } else if (color.equals("grn")) {
                inlstation = Resources.COLOR_GRN;
            } else {
                inlstation = Resources.COLOR_GRY;
            }
            if (Objects.equals(station.getStatus(), "fake_station")) {
                isFakeStation = true;
                inlstation = Resources.COLOR_RED;
            }
            RenderUtils.fillColor(
                    graphics,
                    new Vector3f(2F,
                            be.getYSizeScaled()*13.75F,
                            0.0f),
                    (be.getXSizeScaled() * 16 - 4F) * (float)global_arrive_progress,
                    0.2F,
                    DLColor.fromABGR((0xFF << 24) | (getDisplaySettings(be).getFontColor().getAsABGR() & 0x00FFFFFF)),
                    be.getBlockState().getValue(HorizontalDirectionalBlock.FACING)
            );
            if (i != 0) {
                RenderUtils.renderTexture(
                        !Objects.equals(color, "gry") ? Resources.LINE : !(isFakeStation && !Objects.equals(color2, "gry")) ? Resources.LINEU : Resources.LINE,
                        graphics,
                        new Vector3f(0.25F + objectStart + (i - 1F) * oneObject,
                                (be.getYSizeScaled() * 16) - 4f,
                                0.0f),
                        oneObject,
                        0.35F,
                        uv256 * 0,
                        uv256 * 0,
                        uv256 * 256,
                        uv256 * 256,
                        be.getBlockState().getValue(HorizontalDirectionalBlock.FACING),
                        DLColor.fromABGR((0xFF << 24) | (getDisplaySettings(be).getFontColor().getAsABGR() & 0x00FFFFFF)),
                        light, false
                );
                RenderUtils.renderTexture(
                        Objects.equals(color, "gld") ? !isFakeStation ? INLP : Resources.INLGRN : Objects.equals(color, "grn") ? Resources.INLGRN : Resources.INL0,
                        graphics,
                        new Vector3f(objectStart + oneObject / 2 + (i - 1F) * (oneObject),
                                (graphics.blockEntity().getYSizeScaled() * 16) - 4f,
                                0.001f),
                        0.3f,
                        0.3F,
                        uv256 * 0,
                        uv256 * 0,
                        uv256 * 256,
                        uv256 * 256,
                        graphics.blockEntity().getBlockState().getValue(HorizontalDirectionalBlock.FACING),
                        DLColor.fromABGR((0xFF << 24) | (getDisplaySettings(graphics.blockEntity()).getFontColor().getAsABGR() & 0x00FFFFFF)
                        ),
                        light,false
                );
            }

            RenderUtils.renderTexture(
                    inlstation,
                    graphics,
                    new Vector3f(
                            objectStart + i * oneObject,
                            (be.getYSizeScaled() * 16) - 4.15f,
                            0.001f
                    ),
                    0.5f,
                    0.5F,
                    uv256 * 0f,
                    uv256 * 0f,
                    uv256 * (256f),
                    uv256 * (256f),
                    be.getBlockState().getValue(HorizontalDirectionalBlock.FACING),
                    DLColor.fromInt((0xFF << 24) | (getDisplaySettings(be).getFontColor().getAsARGB() & 0x00FFFFFF)),
                    light,
                    false
            );
        }
        pose.popPose();
    }

    @Override
    public void tick(Level level, BlockPos pos, BlockState state, AdvancedDisplayBlockEntity pBlockEntity, AdvancedDisplayRenderInstance parent) {
        changeIcon(level, pos, state, pBlockEntity, parent);
    }

    public String getColor(AdvancedDisplayBlockEntity be, int currentStopIndex, int currentRenderIndex) {
        if (currentRenderIndex < currentStopIndex || (currentRenderIndex == currentStopIndex && be.isWaitingAtStation())) {
            return "gry";
        } else if (currentRenderIndex == currentStopIndex) {
            return "gld";
        }
        return "grn";
    }
    public String getColor(int currentRenderIndex) {
        if (currentRenderIndex < 0) {
            return "gry";
        } else if (currentRenderIndex == 0) {
            return "gld";
        }
        return "grn";
    }

    public String getColor(boolean isWaitingAtStation, int currentStopIndex, int currentRenderIndex) {
        if (currentRenderIndex < currentStopIndex || (currentRenderIndex == currentStopIndex && isWaitingAtStation)) {
            return "gry";
        } else if (currentRenderIndex == currentStopIndex) {
            return "gld";
        }
        return "grn";
    }
    long pre = 0L;
    public void changeIcon(Level level, BlockPos pos, BlockState state, AdvancedDisplayBlockEntity be, AdvancedDisplayRenderInstance parent) {
        long cTime = Util.getMillis() / 50L;
        long cGameTime = cTime;//level.getGameTime();

        if (lastGameTime - cGameTime == 10 || cGameTime % 10f == 0f) {
            stat += 1;
        } else if (lastGameTime - cGameTime > 10) {
            lastGameTime = level.getGameTime();
            stat += 1;
        }
        switch (stat) {
            case 0:
                COLOR_ORGGRY = Resources.COLOR_GRY;break;
            case 1:
                COLOR_ORGGRY = Resources.COLOR_ORG;break;
            default:
                stat = 0;
        }

        if(be.getNextStop().isEmpty() || be.getCurrentStop().isEmpty()) return;

        if(be.isWaitingAtStation()) {
            pre = level.getGameTime();
        }
        var arr = be.getNextStop().get().scheduled().arrival();
        var cur = level.getGameTime();
        var st1 = arr - pre;
        var st2 = cur - pre;
        var st3 = 0d;
        global_arrive_progress = Math.min(st2 / (double)st1, 1);
        if(st2 > 0) {
            st3 = (global_arrive_progress * 4d);
        }


        switch ((int)st3 ) {
            case 0:
                INLP = Resources.INL0;
                break;
            case 1:
                INLP = Resources.INL1;
                break;
            case 2:
                INLP = Resources.INL2;
                break;
            case 3:
                INLP = Resources.INL3;
                break;
            case 4:
                INLP = Resources.INL4;
                break;
        }
    }

    @Override
    public PlatformDisplayFocusSettings getDisplaySettings(AdvancedDisplayBlockEntity blockEntity) {
        return AbstractAdvancedDisplayRenderer.super.getDisplaySettings(blockEntity);
    }

    @Override
    public List<Component> announcements(AdvancedDisplayBlockEntity blockEntity, BoardEntry entry, CallDirection direction) {
        return AbstractAdvancedDisplayRenderer.super.announcements(blockEntity, entry, direction);
    }
}
