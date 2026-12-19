package com.drake360.emu;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;

/**
 * Recebe o jogo pela lista interna ou pelo gerenciador de arquivos (ACTION_VIEW).
 * Por enquanto só mostra o arquivo; a execução entra quando o núcleo for integrado.
 */
public class GameActivity extends Activity {

    public static final String EXTRA_PATH = "game_path";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String path = resolvePath(getIntent());
        if (path == null) {
            Toast.makeText(this,
                "Não consegui abrir este arquivo. Copie o jogo para a pasta do app e tente de novo.",
                Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(0xFF0B0612);
        root.setPadding(48, 48, 48, 48);

        TextView name = new TextView(this);
        name.setText(new File(path).getName());
        name.setTextColor(0xFFA855F7);
        name.setTextSize(22);
        name.setGravity(Gravity.CENTER);
        root.addView(name);

        TextView status = new TextView(this);
        status.setText("Núcleo de emulação ainda não integrado.\n\n" + path);
        status.setTextColor(0xFF9C8AB8);
        status.setTextSize(13);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 24, 0, 0);
        root.addView(status);

        setContentView(root);
    }

    private String resolvePath(Intent intent) {
        String extra = intent.getStringExtra(EXTRA_PATH);
        if (extra != null) return extra;

        Uri data = intent.getData();
        if (data != null && "file".equals(data.getScheme()) && data.getPath() != null) {
            return data.getPath();
        }
        // content:// de gerenciadores de arquivos: não dá para abrir direto sem copiar.
        return null;
    }
}
