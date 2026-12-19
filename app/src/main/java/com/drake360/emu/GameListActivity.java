package com.drake360.emu;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.io.File;
import java.util.List;

public class GameListActivity extends Activity {

    private static final int BG = 0xFF0B0612;
    private static final int SURFACE = 0xFF1A1026;
    private static final int PURPLE = 0xFF7B2FBE;
    private static final int PURPLE_LIGHT = 0xFFA855F7;
    private static final int TEXT = 0xFFF3E8FF;
    private static final int MUTED = 0xFF9C8AB8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setBackgroundColor(BG);
        content.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Jogos");
        title.setTextColor(PURPLE_LIGHT);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 32);
        content.addView(title);

        List<File> games = GameLibrary.scan(this);
        if (games.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("Nenhum jogo encontrado.\n\nColoque arquivos .iso ou .xex em:\n"
                + GameLibrary.gamesDir(this).getAbsolutePath()
                + "\n\nVeja docs/PASTAS.md no projeto.");
            empty.setTextColor(MUTED);
            empty.setTextSize(14);
            content.addView(empty);
        } else {
            for (File game : games) {
                content.addView(gameButton(game));
            }
        }

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);
        scroll.addView(content, new ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        setContentView(scroll);
    }

    private Button gameButton(File game) {
        String name = game.getName().replaceAll("(?i)\\.(iso|xex)$", "");
        Button b = new Button(this);
        b.setText(name);
        b.setAllCaps(false);
        b.setTextColor(TEXT);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(SURFACE);
        bg.setCornerRadius(24f);
        bg.setStroke(3, PURPLE);
        b.setBackground(bg);

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 16;
        b.setLayoutParams(lp);

        b.setOnClickListener(v -> {
            Intent i = new Intent(this, GameActivity.class);
            i.putExtra(GameActivity.EXTRA_PATH, game.getAbsolutePath());
            startActivity(i);
        });
        return b;
    }
}
