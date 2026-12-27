package com.example.arabiclogo;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.widget.*;
public class MainActivity extends Activity {
 int[] colors={Color.BLACK,Color.RED,Color.BLUE,Color.rgb(0,150,0),Color.rgb(200,150,0)};
 int i=0;
 protected void onCreate(Bundle b){
  super.onCreate(b);
  LinearLayout l=new LinearLayout(this);
  l.setOrientation(LinearLayout.VERTICAL);
  l.setPadding(40,40,40,40);
  EditText e=new EditText(this);
  e.setHint("اكتب اسم الشعار");
  e.setText("شعاري");
  TextView t=new TextView(this);
  t.setText("شعاري");
  t.setTextSize(60);
  t.setGravity(Gravity.CENTER);
  t.setPadding(0,100,0,100);
  Button btn=new Button(this);
  btn.setText("غيّر اللون");
  btn.setOnClickListener(v->{i=(i+1)%colors.length;t.setTextColor(colors[i]);});
  e.addTextChangedListener(new TextWatcher(){
   public void beforeTextChanged(CharSequence s,int a,int c,int d){}
   public void onTextChanged(CharSequence s,int a,int c,int d){t.setText(s);}
   public void afterTextChanged(Editable s){}
  });
  l.addView(e);l.addView(t);l.addView(btn);
  setContentView(l);
 }
}
