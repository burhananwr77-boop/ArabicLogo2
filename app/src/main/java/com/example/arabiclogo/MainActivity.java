package com.example.arabiclogo;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.net.Uri;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
public class MainActivity extends Activity{
 LogoView logo; EditText name,slogan;
 String[] free={"ذهبي ملكي","أسود فخم","زمردي","عنابي"};
 String[] paid={"👑 ملكي مدموج","👑 ألماسي","👑 خط عربي","👑 ثلاثي الأبعاد"};
 protected void onCreate(Bundle b){
  super.onCreate(b);
  ScrollView sv=new ScrollView(this);
  LinearLayout l=new LinearLayout(this);
  l.setOrientation(LinearLayout.VERTICAL);l.setPadding(35,35,35,35);
  l.setBackgroundColor(Color.rgb(18,18,24));
  TextView title=new TextView(this);title.setText("✦ صانع الشعارات العربية ✦");
  title.setTextSize(26);title.setTextColor(Color.rgb(212,175,55));title.setGravity(Gravity.CENTER);
  name=new EditText(this);name.setHint("اسم الشعار");name.setText("شعاري");name.setTextColor(Color.WHITE);name.setHintTextColor(Color.GRAY);
  slogan=new EditText(this);slogan.setHint("وصف قصير");slogan.setText("للتميز عنوان");slogan.setTextColor(Color.WHITE);slogan.setHintTextColor(Color.GRAY);
  logo=new LogoView(this);
  l.addView(title);l.addView(name);l.addView(slogan);
  l.addView(logo,new LinearLayout.LayoutParams(-1,750));
  TextView f=new TextView(this);f.setText("الشعارات المجانية الفخمة");f.setTextColor(Color.WHITE);f.setTextSize(19);l.addView(f);
  for(int i=0;i<free.length;i++){final int x=i;Button btn=new Button(this);btn.setText(free[i]);
   btn.setOnClickListener(v->{logo.style=x;logo.premium=false;logo.invalidate();});l.addView(btn);}
  TextView p=new TextView(this);p.setText("الشعارات المدفوعة الأفخم 👑");p.setTextColor(Color.rgb(212,175,55));p.setTextSize(19);l.addView(p);
  for(int i=0;i<paid.length;i++){final int x=i+4;Button btn=new Button(this);btn.setText(paid[i]);
   btn.setOnClickListener(v->{logo.style=x;logo.premium=true;logo.invalidate();showSub();});l.addView(btn);}
  Spinner sp=new Spinner(this);
  sp.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,
   new String[]{"▼ الاشتراك والسعر","صنعاء: 2000 ريال","عدن: 4000 ريال","واتساب: +967735634174"}));
  sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
   public void onItemSelected(AdapterView<?> a,View v,int pos,long id){if(pos>0)showSub();}
   public void onNothingSelected(AdapterView<?> a){}});
  l.addView(sp);
  TextWatcher w=new TextWatcher(){
   public void beforeTextChanged(CharSequence s,int a,int c,int d){}
   public void onTextChanged(CharSequence s,int a,int c,int d){logo.invalidate();}
   public void afterTextChanged(Editable s){}};
  name.addTextChangedListener(w);slogan.addTextChangedListener(w);
  sv.addView(l);setContentView(sv);
 }
 void showSub(){
  new AlertDialog.Builder(this).setTitle("👑 الاشتراك المدفوع")
  .setMessage("عملة صنعاء: 2000 ريال\nعملة عدن: 4000 ريال\n\nللاشتراك تواصل واتساب:\n+967735634174")
  .setPositiveButton("فتح واتساب",(d,w)->startActivity(new Intent(Intent.ACTION_VIEW,
   Uri.parse("https://wa.me/967735634174?text="+Uri.encode("أريد الاشتراك في الشعارات المدفوعة")))))
  .setNegativeButton("إغلاق",null).show();
 }
 class LogoView extends View{
  int style=0;boolean premium=false;
  LogoView(android.content.Context c){super(c);}
  protected void onDraw(Canvas cv){
   int w=getWidth(),h=getHeight(),cx=w/2,cy=h/2;
   int[][] cols={{20,20,20,212,175,55},{10,10,15,255,215,0},{0,60,45,180,255,220},
   {70,0,20,255,200,160},{15,15,35,255,215,0},{30,30,60,180,230,255},
   {40,20,0,255,190,80},{25,0,50,255,170,255}};
   int[] c=cols[style];
   Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
   p.setShader(new LinearGradient(0,0,w,h,Color.rgb(c[0],c[1],c[2]),Color.BLACK,Shader.TileMode.CLAMP));
   cv.drawRoundRect(10,10,w-10,h-10,50,50,p);p.setShader(null);
   p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(premium?10:6);
   p.setColor(Color.rgb(c[3],c[4],c[5]));
   cv.drawCircle(cx,cy-40,230,p);
   if(premium){cv.drawCircle(cx,cy-40,195,p);
    Path d=new Path();d.moveTo(cx,cy-310);d.lineTo(cx+45,cy-255);d.lineTo(cx,cy-200);d.lineTo(cx-45,cy-255);d.close();cv.drawPath(d,p);}
   String n=name.getText().toString();if(n.isEmpty())n="شعاري";
   p.setStyle(Paint.Style.FILL);p.setTextAlign(Paint.Align.CENTER);
   p.setColor(Color.argb(70,c[3],c[4],c[5]));p.setTextSize(260);
   p.setTypeface(Typeface.create(Typeface.SERIF,Typeface.BOLD));
   cv.drawText(n.substring(0,1),cx,cy+55,p);
   p.setColor(Color.rgb(c[3],c[4],c[5]));p.setTextSize(n.length()>8?70:95);
   cv.drawText(n,cx,cy+35,p);
   p.setTextSize(38);p.setColor(Color.WHITE);
   cv.drawText(slogan.getText().toString(),cx,cy+120,p);
   cv.drawLine(cx-150,cy+75,cx+150,cy+75,p);
   if(premium){p.setTextSize(30);p.setColor(Color.rgb(212,175,55));
    cv.drawText("👑 PREMIUM",cx,60,p);}
  }
 }
}
