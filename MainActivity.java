package com.zeronexus.training;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
  @Override public void onCreate(Bundle b) {
    super.onCreate(b);
    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL); root.setPadding(32,48,32,32);
    root.setBackgroundColor(Color.rgb(15,22,35));
    TextView title = new TextView(this);
    title.setText("BLOCK STRIKE TRAINING\\nEXTERNAL DEMO\\n\\nAlvos fictícios. Sem leitura ou alteração do jogo.");
    title.setTextColor(Color.WHITE); title.setTextSize(19); root.addView(title);
    Button start = new Button(this); start.setText("Ativar botão flutuante");
    start.setOnClickListener(v -> {
      if (!Settings.canDrawOverlays(this)) startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:"+getPackageName())));
      else { startService(new Intent(this, OverlayService.class)); finish(); }
    });
    root.addView(start); setContentView(root);
  }
}
