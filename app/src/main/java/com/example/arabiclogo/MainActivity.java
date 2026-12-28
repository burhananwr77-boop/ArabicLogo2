package com.example.arabiclogo;
import android.app.Activity; import android.content.*;
import android.graphics.*; import android.graphics.drawable.GradientDrawable;
import android.net.Uri; import android.os.Bundle; import android.provider.MediaStore;
import android.view.*; import android.widget.*; import java.io.OutputStream;
public class MainActivity extends Activity {
 String wa="967735634174"; EditText nameIn; LinearLayout content;
 String[][] shops={{"☕","مقهى"},{"💈","حلاق"},{"🍔","مطعم"},{"🌸","عطور"},
 {"👕","ملابس"},{"📱","جوالات"},{"💊","صيدلية"},{"💍","ذهب"}};
 int[][] grad={{0xFF4A148C,0xFF9C27B0},{0xFF0D47A1,0xFF42A5F5},
 {0xFFB71C1C,0xFFFF7043},{0xFF1B5E20,0xFF66BB6A},{0xFFE65100,0xFFFFB74D},
 {0xFF006064,0xFF26C6DA},{0xFF880E4F,0xFFF06292},{0xFF311B92,0xFF7E57C2},
 {0xFF263238,0xFF78909C},{0xFF3E2723,0xFFA1887F},{0xFF000000,0xFF616161},
 {0xFF004D40,0xFF26A69A},{0xFF827717,0xFFD4E157},{0xFFBF360C,0xFFFF8A65},
 {0xFF1A237E,0xFF5C6BC0},{0xFF4E342E,0xFFBCAAA4},{0xFF33691E,0xFF9CCC65},
 {0xFF006064,0xFF80DEEA},{0xFF6A1B9A,0xFFFFD700},{0xFF212121,0xFFFFD700}};
 GradientDrawable bg(int c,int r){GradientDrawable d=new GradientDrawable();
  d.setColor(c);d.setCornerRadius(r);return d;}
 GradientDrawable gr(int a,int b,int r){GradientDrawable d=new GradientDrawable(
  GradientDrawable.Orientation.TL_BR,new int[]{a,b});d.setCornerRadius(r);return d;}
 TextView txt(String s,int z,int c,boolean b){TextView t=new TextView(this);
  t.setText(s);t.setTextSize(z);t.setTextColor(c);t.setGravity(Gravity.CENTER);
  if(b)t.setTypeface(Typeface.DEFAULT_BOLD);return t;}
 Button btn(String s,int c){Button b=new Button(this);b.setText(s);b.setTextSize(18);
  b.setTextColor(Color.WHITE);b.setBackground(bg(c,40));
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,150);
  p.setMargins(10,8,10,8);b.setLayoutParams(p);return b;}
 protected void onCreate(Bundle s){super.onCreate(s);
  ScrollView sv=new ScrollView(this);sv.setBackgroundColor(0xFFF7F2FA);
  LinearLayout root=new LinearLayout(this);root.setOrientation(1);
  root.setPadding(28,28,28,28);sv.addView(root);
  LinearLayout head=new LinearLayout(this);head.setOrientation(1);
  head.setPadding(25,35,25,35);head.setBackground(gr(0xFF4A148C,0xFF7B1FA2,60));
  head.addView(txt("👑",58,0xFFFFD700,true));
  head.addView(txt("صانع الشعارات",32,Color.WHITE,true));
  head.addView(txt("✦ شعارات فاخرة لمحلك ✦",16,0xFFFFD700,false));
  root.addView(head);
  nameIn=new EditText(this);nameIn.setHint("اكتب اسم محلك هنا");
  nameIn.setTextSize(20);nameIn.setGravity(Gravity.CENTER);
  nameIn.setPadding(20,35,20,35);root.addView(nameIn);
  content=new LinearLayout(this);content.setOrientation(1);root.addView(content);
  Button sub=btn("اشتراك 👑  واتساب: 735634174",0xFFFF8F00);
  sub.setOnClickListener(v->openWa());root.addView(sub);
  showShops();setContentView(sv);}
 void showShops(){content.removeAllViews();
  content.addView(txt("اختر نوع المحل",24,0xFF4A148C,true));
  GridLayout g=new GridLayout(this);g.setColumnCount(2);content.addView(g);
  int w=getResources().getDisplayMetrics().widthPixels/2-45;
  for(int i=0;i<shops.length;i++){final int k=i;
   LinearLayout card=new LinearLayout(this);card.setOrientation(1);
   card.setPadding(15,30,15,30);card.setBackground(gr(grad[i][0],grad[i][1],45));
   GridLayout.LayoutParams p=new GridLayout.LayoutParams();
   p.width=w;p.setMargins(8,8,8,8);card.setLayoutParams(p);
   card.addView(txt(shops[i][0],42,Color.WHITE,true));
   card.addView(txt(shops[i][1],22,Color.WHITE,true));
   card.setOnClickListener(v->showLogos(k));g.addView(card);}} void showLogos(int shop){content.removeAllViews();
  String name=nameIn.getText().toString().trim();
  if(name.isEmpty())name="اسم محلك";
  content.addView(txt(shops[shop][0]+" شعارات "+shops[shop][1],25,0xFF4A148C,true));
  content.addView(txt("أول ١٠ مجانية ✦ والباقي اشتراك 👑",15,Color.GRAY,false));
  Button back=btn("⬅ رجوع للمحلات",0xFF37474F);
  back.setOnClickListener(v->showShops());content.addView(back);
  GridLayout g=new GridLayout(this);g.setColumnCount(2);content.addView(g);
  int w=getResources().getDisplayMetrics().widthPixels/2-45;
  for(int i=0;i<20;i++){final int k=i;final boolean free=i<10;
   LinearLayout card=new LinearLayout(this);card.setOrientation(1);
   card.setPadding(8,8,8,8);card.setBackground(bg(Color.WHITE,35));
   GridLayout.LayoutParams p=new GridLayout.LayoutParams();
   p.width=w;p.setMargins(7,7,7,7);card.setLayoutParams(p);
   ImageView iv=new ImageView(this);
   iv.setImageBitmap(drawLogo(shop,name,i));
   iv.setLayoutParams(new LinearLayout.LayoutParams(-1,w));
   card.addView(iv);
   card.addView(txt(free?"✅ مجاني "+(i+1):"🔒 اشتراك "+(i+1),15,
    free?0xFF2E7D32:0xFFFF8F00,true));
   card.setOnClickListener(v->{if(free)preview(shop,name,k);else openWa();});
   g.addView(card);}}
 Bitmap drawLogo(int shop,String name,int i){
  Bitmap bm=Bitmap.createBitmap(520,520,Bitmap.Config.ARGB_8888);
  Canvas c=new Canvas(bm);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
  p.setShader(new LinearGradient(0,0,520,520,grad[i][0],grad[i][1],
   Shader.TileMode.CLAMP));
  if(i%4==0)c.drawCircle(260,260,255,p);
  else if(i%4==1)c.drawRoundRect(5,5,515,515,90,90,p);
  else if(i%4==2)c.drawRoundRect(5,5,515,515,25,25,p);
  else c.drawRoundRect(5,5,515,515,170,170,p);
  p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(7);
  p.setColor(0xFFFFD700);
  if(i%4==0){c.drawCircle(260,260,238,p);c.drawCircle(260,260,218,p);}
  else{c.drawRoundRect(22,22,498,498,70,70,p);
   c.drawRoundRect(38,38,482,482,55,55,p);}
  p.setStyle(Paint.Style.FILL);p.setColor(0x55FFFFFF);
  for(int x=70;x<520;x+=90)for(int y=70;y<520;y+=90)c.drawCircle(x,y,5,p);
  p.setColor(Color.WHITE);p.setTextAlign(Paint.Align.CENTER);
  p.setTextSize(135);c.drawText(shops[shop][0],260,225,p);
  p.setColor(0xFFFFD700);p.setTextSize(34);
  c.drawText("✦ ✦ ✦",260,285,p);
  p.setColor(Color.WHITE);p.setTypeface(Typeface.DEFAULT_BOLD);
  float z=58;p.setTextSize(z);
  while(p.measureText(name)>420&&z>24){z-=4;p.setTextSize(z);}
  c.drawText(name,260,365,p);
  p.setColor(0xFFFFD700);c.drawRect(150,390,370,396,p);
  p.setTextSize(34);p.setTypeface(Typeface.DEFAULT);
  c.drawText(shops[shop][1],260,445,p);
  if(i>=10){p.setColor(0xFFFF8F00);c.drawCircle(445,75,48,p);
   p.setTextSize(48);c.drawText("🔒",445,92,p);}
  return bm;}
 void preview(int shop,String name,int i){content.removeAllViews();
  content.addView(txt("شعارك جاهز 👑",26,0xFF4A148C,true));
  Bitmap bm=drawLogo(shop,name,i);ImageView iv=new ImageView(this);
  iv.setImageBitmap(bm);
  int w=getResources().getDisplayMetrics().widthPixels-90;
  iv.setLayoutParams(new LinearLayout.LayoutParams(-1,w));content.addView(iv);
  Button save=btn("حفظ الشعار 💾",0xFF2E7D32);
  save.setOnClickListener(v->{saveImg(bm);
   Toast.makeText(this,"انحفظ بالصور ✅",Toast.LENGTH_LONG).show();});
  content.addView(save);
  Button share=btn("مشاركة الشعار 📤",0xFF1565C0);
  share.setOnClickListener(v->{Uri u=saveImg(bm);
   Intent t=new Intent(Intent.ACTION_SEND);t.setType("image/png");
   t.putExtra(Intent.EXTRA_STREAM,u);
   t.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
   startActivity(Intent.createChooser(t,"شارك شعارك"));});
  content.addView(share);
  Button back=btn("⬅ رجوع للشعارات",0xFF37474F);
  back.setOnClickListener(v->showLogos(shop));content.addView(back);}
 Uri saveImg(Bitmap bm){try{ContentValues v=new ContentValues();
  v.put(MediaStore.Images.Media.DISPLAY_NAME,"logo"+System.currentTimeMillis()+".png");
  v.put(MediaStore.Images.Media.MIME_TYPE,"image/png");
  Uri u=getContentResolver().insert(
   MediaStore.Images.Media.EXTERNAL_CONTENT_URI,v);
  OutputStream o=getContentResolver().openOutputStream(u);
  bm.compress(Bitmap.CompressFormat.PNG,100,o);o.close();return u;
  }catch(Exception e){return null;}}
 void openWa(){String m="مرحباً، أريد الاشتراك في صانع الشعارات 👑";
  startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(
   "https://wa.me/"+wa+"?text="+Uri.encode(m))));}
}
