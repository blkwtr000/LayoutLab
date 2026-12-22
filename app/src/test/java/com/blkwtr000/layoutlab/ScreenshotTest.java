package com.blkwtr000.layoutlab;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;

import java.io.File;
import java.io.FileOutputStream;

/**
 * 在 JVM 上用 Robolectric 真实渲染四个界面并输出 PNG，
 * 用于核对布局效果（无需模拟器）。产物写入 app/build/screenshots/。
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w411dp-h891dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class ScreenshotTest {

    private static final int WIDTH = 1080;
    private static final int HEIGHT = 2400;

    @Test
    public void captureMenu() throws Exception {
        capture(MainActivity.class, "1-menu");
    }

    @Test
    public void captureLinearLayout() throws Exception {
        capture(LinearLayoutActivity.class, "2-linear-layout");
    }

    @Test
    public void captureTableLayout() throws Exception {
        capture(TableLayoutActivity.class, "3-table-layout");
    }

    @Test
    public void captureConstraintCalculator() throws Exception {
        capture(Constraint1Activity.class, "4-constraint-calculator");
    }

    @Test
    public void captureConstraintSpace() throws Exception {
        capture(Constraint2Activity.class, "5-constraint-space");
    }

    private void capture(Class<? extends Activity> activityClass, String name) throws Exception {
        ActivityController<? extends Activity> controller = Robolectric.buildActivity(activityClass).setup();
        Activity activity = controller.get();

        View decor = activity.getWindow().getDecorView();
        decor.measure(View.MeasureSpec.makeMeasureSpec(WIDTH, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(HEIGHT, View.MeasureSpec.EXACTLY));
        decor.layout(0, 0, WIDTH, HEIGHT);

        Bitmap bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        decor.draw(canvas);

        File dir = new File("build/screenshots");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IllegalStateException("无法创建截图目录: " + dir.getAbsolutePath());
        }
        File out = new File(dir, name + ".png");
        try (FileOutputStream fos = new FileOutputStream(out)) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
        }
        System.out.println("screenshot saved: " + out.getAbsolutePath());
    }
}