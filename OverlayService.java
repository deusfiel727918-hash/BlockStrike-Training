package com.zeronexus.training;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {
  WindowManager wm; View bubble, panel; WindowManager.LayoutParams bubbleLp; boolean opened=false;
  @Override public IBinder onBind(Intent i){ return null; }
  @Override public void onCreate(){ super.onCreate(); wm=(WindowManager)getSystemService(WINDOW_SERVICE);
    bubble=new Button(this); ((Button)bubble).setText("BS"); bubble.setBackgroundColor(Color.rgb(0,190,220));
    bubbleLp=new WindowManager.LayoutParams(62,62,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);
    bubbleLp.gravity=Gravity.TOP|Gravity.START; bubbleLp.x=20; bubbleLp.y=180; wm.addView(bubble,bubbleLp);
    bubble.setOnTouchListener(new View.OnTouchListener(){float sx,sy;int ox,oy;boolean drag;
      public boolean onTouch(View v, MotionEvent e){ if(e.getAction()==0){sx=e.getRawX();sy=e.getRawY();ox=bubbleLp.x;oy=bubbleLp.y;drag=false;return true;}
        if(e.getAction()==2){int dx=(int)(e.getRawX()-sx),dy=(int)(e.getRawY()-sy);if(Math.abs(dx)+Math.abs(dy)>8)drag=true;bubbleLp.x=ox+dx;bubbleLp.y=oy+dy;wm.updateViewLayout(bubble,bubbleLp);return true;}
        if(e.getAction()==1){if(!drag)toggle();return true;}return true; }});
  }
  void toggle(){ if(opened){wm.removeView(panel);panel=null;opened=false;return;}
    LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(22,18,22,18);box.setBackgroundColor(Color.rgb(22,31,48));
    TextView heading=new TextView(this);heading.setText("TRAINING PANEL  •  NPC DEMO");heading.setTextColor(Color.rgb(65,225,255));heading.setTextSize(16);box.addView(heading);
    addToggle(box,"ESP Skeleton • alvos fictícios");addToggle(box,"ESP Box • alvos fictícios");addToggle(box,"Aim Head • guia visual");
    TextView note=new TextView(this);note.setText("Demonstração independente. Não identifica NPCs do Block Strike, não lê memória e não controla a mira do jogo.");note.setTextColor(Color.LTGRAY);note.setTextSize(12);box.addView(note);
    panel=box;WindowManager.LayoutParams p=new WindowManager.LayoutParams(310,WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);p.gravity=Gravity.TOP|Gravity.END;p.x=14;p.y=100;wm.addView(panel,p);opened=true;
  }
  void addToggle(LinearLayout box,String label){ android.widget.Switch s=new android.widget.Switch(this);s.setText(label);s.setTextColor(Color.WHITE);s.setChecked(true);box.addView(s); }
  @Override public void onDestroy(){if(panel!=null)wm.removeView(panel);if(bubble!=null)wm.removeView(bubble);super.onDestroy();}
}
