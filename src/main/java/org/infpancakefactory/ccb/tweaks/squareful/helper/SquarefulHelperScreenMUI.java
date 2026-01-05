package org.infpancakefactory.ccb.tweaks.squareful.helper;

//? !1.21.5 {
/*import icyllis.arc3d.core.Color;
import icyllis.modernui.ModernUI;
import icyllis.modernui.audio.AudioManager;
import icyllis.modernui.fragment.Fragment;
import icyllis.modernui.graphics.Canvas;
import icyllis.modernui.graphics.Paint;
import icyllis.modernui.graphics.RectF;
import icyllis.modernui.graphics.drawable.Drawable;
import icyllis.modernui.mc.MuiScreen;
import icyllis.modernui.text.TextPaint;
import icyllis.modernui.util.DataSet;
import icyllis.modernui.view.*;
import icyllis.modernui.widget.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.infpancakefactory.ccb.tweaks.MainEntrypoint;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.lib.Fs;
import org.infpancakefactory.ccb.tweaks.lib.modernui.CCBTweaksToggleButton;
import org.infpancakefactory.ccb.tweaks.squareful.SquarefulSetup;
import org.jetbrains.annotations.NotNull;

public class SquarefulHelperScreenMUI extends Fragment {

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "true");

        try (ModernUI app = new ModernUI()) {
            //app.getTheme().applyStyle(R.style.ThemeOverlay_Material3_Dark_Rust, true);
            app.run(new SquarefulHelperScreenMUI());
        } catch (Exception e) {
            e.printStackTrace();
        }
        AudioManager.getInstance().close();
        System.gc();
    }

    public static void open() {
        SquarefulHelperScreenMUI screen = new SquarefulHelperScreenMUI();
        if (!(Minecraft.getInstance().screen instanceof MuiScreen muiScreen)) {
            screen.last = Minecraft.getInstance().screen;
            //? legacyforge
            //icyllis.modernui.mc.forge.MuiForgeApi.openScreen(screen);
            //? neoforge
            //icyllis.modernui.mc.neoforge.MuiForgeApi.openScreen(screen);
            //? fabric
            icyllis.modernui.mc.fabric.MuiFabricApi.openScreen(screen);
        }
    }

    public Screen last;

    @Override
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, DataSet savedInstanceState) {
        var view = new LinearLayout(requireContext());
        view.setOrientation(LinearLayout.VERTICAL);
        view.setGravity(Gravity.CENTER);
        view.dp(100);

        {
            var exitButton = new Button(getContext());
            exitButton.setText("exit");
            exitButton.setTextColor(Color.WHITE);
            exitButton.setTextStyle(TextPaint.BOLD);
            exitButton.setBackground(new Drawable() {
                @Override
                public void draw(@NotNull Canvas canvas) {
                    Paint paint = new Paint();
                    paint.setColor(Color.GRAY);

                    canvas.drawRoundRect(new RectF(getBounds()), 50, paint);
                }
            });

            exitButton.setOnClickListener((v) -> {
                //? < 1.21.2
                //Minecraft.getInstance().tell(
                //? >= 1.21.2
                Minecraft.getInstance().schedule(
                        () -> Minecraft.getInstance().setScreen(null)
                );
            });
            var start = new Button(getContext());
            start.setText("start");
            start.setTextColor(Color.WHITE);
            start.setTextStyle(TextPaint.BOLD);
            start.setBackground(new Drawable() {
                @Override
                public void draw(@NotNull Canvas canvas) {
                    Paint paint = new Paint();
                    paint.setColor(Color.GRAY);

                    canvas.drawRoundRect(new RectF(getBounds()), 50, paint);
                }
            });
            start.setOnClickListener((v) -> {
                if (
                        Fs.isFileExists(
                                "/squareful/main_pack.zip"
                        )
//                        && Fs.isFileExists(
//                                "/squareful/flowerArmor.zip"
//                        ) && Fs.isFileExists(
//                                "/squareful/tinyItemFrame.zip"
//                        )
                        && Fs.isFileExists(
                                "/squareful/lightColor.zip"
                        ) && Fs.isFileExists(
                                "/squareful/hollowShulker.zip"
                        ) && Fs.isFileExists(
                                "/squareful/altPainting.zip"
                        )
                ) {
                    ((Button) v).setText("startProgress: Action...");

                    SquarefulSetup.setupCheck();

                    ((Button) v).setText("startProgress: done");
                } else {
                    ((Button) v).setText("startProgress: packNotFound");
//                    MainEntrypoint.LOG.error("" + Fs.isFileExists(
//                            "/squareful/main_pack.zip"
//                    ) + Fs.isFileExists(
//                            "/squareful/flowerArmor.zip"
//                    ) + Fs.isFileExists(
//                            "/squareful/tinyItemFrame.zip"
//                    ) + Fs.isFileExists(
//                            "/squareful/lightColor.zip"
//                    ) + Fs.isFileExists(
//                            "/squareful/hollowShulker.zip"
//                    ) + Fs.isFileExists(
//                            "/squareful/altPainting.zip"
//                    ));
                }
            });
            var download = new Button(getContext());
            download.setText("download");
            download.setTextColor(Color.WHITE);
            download.setTextStyle(TextPaint.BOLD);
            download.setOnClickListener((v) -> {
                SquarefulSetup.downloadPath();
            });
            download.setBackground(new Drawable() {
                @Override
                public void draw(@NotNull Canvas canvas) {
                    Paint paint = new Paint();
                    paint.setColor(Color.GRAY);

                    canvas.drawRoundRect(new RectF(getBounds()), 50, paint);
                }
            });

            view.addView(exitButton);
            view.addView(start);
            view.addView(download);
            for (int j = 0, configListSize = SquarefulHelperConfig.CONFIG.booleanConfigList.size(); j < configListSize; j++) {
                var b = SquarefulHelperConfig.CONFIG.booleanConfigList.get(j);

                //? !1.21.3 {
                ToggleButton btn2;
                btn2 = new ToggleButton(requireContext());
                //? } else {
                /^CCBTweaksToggleButton btn2;
                btn2 = new CCBTweaksToggleButton(requireContext());
                btn2.setBackground(new Drawable() {
                    @Override
                    public void draw(@NotNull Canvas canvas) {
                        Paint paint = Paint.obtain();
                        if (btn2.isChecked()){
                            paint.setColor(Color.LTGRAY);
                            btn2.setTextColor(Color.BLACK);
                            canvas.drawRoundRect(new RectF(getBounds()), 50, paint);
                        } else {
                            paint.setColor(Color.DKGRAY);
                            btn2.setTextColor(Color.WHITE);
                            canvas.drawRoundRect(new RectF(getBounds()), 50, paint);
                        }
                    }
                });
                ^///? }

                btn2.setText(b.getPath().get(b.getPath().size() - 1));

                btn2.setChecked(b.get());

                btn2.setOnCheckedChangeListener((button, checked) -> {
                    if (checked) {
                        b.set(true);
                        b.save();
                        //? !1.21.3
                        ((ToggleButton) button).setText(b.getPath().get(b.getPath().size() - 1) + ": " + b.get());
                        //? 1.21.3
                        //((CCBTweaksToggleButton) button).setText(b.getPath().get(b.getPath().size() - 1) + ": " + b.get());
                    } else {
                        b.set(false);
                        b.save();
                        //? !1.21.3
                        ((ToggleButton) button).setText(b.getPath().get(b.getPath().size() - 1) + ": " + b.get());
                        //? 1.21.3
                        //((CCBTweaksToggleButton) button).setText(b.getPath().get(b.getPath().size() - 1) + ": " + b.get());
                    }
                });
                view.addView(btn2);
            }
        }

        return view;
    }
}
*///? }