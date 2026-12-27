package com.example.arabiclogo;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.provider.*;
import android.view.*;
import android.widget.*;
import java.io.*;
public class MainActivity extends Activity {
 EditText input; LogoView logo;
 public void onCreate(Bundle b){ super.onCreate(b);
  LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(30,30,30,30);
  input=new EditText(this); input.setHint("اكتب اسم الشعار"); input.setText("شعار عربي"); input.setTextSize(22); root.addView(input);
  logo=new LogoView(this); root.addView(logo,new LinearLayout.LayoutParams(-1,700));
  LinearLayout row=new LinearLayout
