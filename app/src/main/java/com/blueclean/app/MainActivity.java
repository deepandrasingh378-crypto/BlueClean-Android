package com.blueclean.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.StatFs;
import android.content.Intent;
import android.provider.Settings;
import android.net.Uri;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;
import java.text.DecimalFormat;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(7, 16, 39);
    private final int panel = Color.rgb(17, 31, 62);
    private final int accent = Color.rgb(58, 145, 255);
    private TextView usedText, freeText, percentText;
    private ProgressBar progress;

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView label(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); return t;
    }
    private String size(long bytes) {
        double gb = bytes / 1073741824.0;
        return new DecimalFormat("0.00").format(gb) + " GB";
    }
    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(18), dp(18), dp(18), dp(18));
        c.setBackgroundColor(panel);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, dp(9), 0, dp(9)); c.setLayoutParams(p); return c;
    }
    private Button action(String text) {
        Button b = new Button(this); b.setText(text); b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent));
        return b;
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg);
        LinearLayout page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(20)); page.setBackgroundColor(bg);
        TextView brand = label("BLUECLEAN", 25, Color.WHITE);
        brand.setTypeface(null, 1); brand.setGravity(Gravity.LEFT);
        page.addView(brand);
        TextView sub = label("Smart storage assistant", 14, Color.rgb(155,178,215));
        sub.setGravity(Gravity.LEFT); page.addView(sub);

        LinearLayout summary = card();
        summary.addView(label("DEVICE STORAGE", 12, Color.rgb(155,178,215)));
        percentText = label("", 36, Color.WHITE); percentText.setTypeface(null, 1);
        summary.addView(percentText);
        progress = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progress.setMax(100); progress.setProgressTintList(android.content.res.ColorStateList.valueOf(accent));
        summary.addView(progress, new LinearLayout.LayoutParams(-1, dp(9)));
        usedText = label("", 15, Color.WHITE); summary.addView(usedText);
        freeText = label("", 14, Color.rgb(155,178,215)); summary.addView(freeText);
        page.addView(summary);

        LinearLayout scan = card();
        scan.addView(label("Keep your phone running smoothly", 18, Color.WHITE));
        TextView info = label("Review storage and use Android's built-in controls to clear app caches safely.", 14, Color.rgb(180,195,222));
        scan.addView(info);
        Button refresh = action("SCAN STORAGE AGAIN");
        refresh.setOnClickListener(v -> refreshStorage()); scan.addView(refresh);
        page.addView(scan);

        LinearLayout clean = card();
        clean.addView(label("CLEAN APP CACHE", 18, Color.WHITE));
        TextView note = label("Android does not allow ordinary apps to silently erase another app's private cache. Open system settings to review apps and clear cache there.", 13, Color.rgb(180,195,222));
        clean.addView(note);
        Button settings = action("OPEN APP STORAGE SETTINGS");
        settings.setOnClickListener(v -> {
            try { startActivity(new Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS)); }
            catch (Exception e) { startActivity(new Intent(Settings.ACTION_SETTINGS)); }
        });
        clean.addView(settings); page.addView(clean);

        TextView footer = label("Safe cleaning • No personal files deleted", 12, Color.rgb(125,150,190));
        page.addView(footer);
        setContentView(page); refreshStorage();
    }
    private void refreshStorage() {
        try {
            StatFs fs = new StatFs(android.os.Environment.getDataDirectory().getPath());
            long total = fs.getTotalBytes(), free = fs.getAvailableBytes(), used = total - free;
            int pct = total > 0 ? (int)(used * 100 / total) : 0;
            percentText.setText(pct + "% used"); progress.setProgress(pct);
            usedText.setText("Used: " + size(used) + "   /   Total: " + size(total));
            freeText.setText("Available: " + size(free));
            Toast.makeText(this, "Storage scan complete", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            percentText.setText("Storage unavailable");
        }
    }
}
