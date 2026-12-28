package com.example.arabiclogo;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    String whatsapp = "967735634174";
    EditText shopName;
    LinearLayout content;

    String[][] shops = {
        {"☕", "مقهى"}, {"💈", "حلاق"}, {"🍔", "مطعم"}, {"🌸", "عطور"},
        {"👕", "ملابس"}, {"📱", "جوالات"}, {"💊", "صيدلية"}, {"💍", "ذهب"}
    };

    int[] colors = {
        0xFF6A1B9A, 0xFF1565C0, 0xFFC62828, 0xFF2E7D32, 0xFFEF6C00,
        0xFF00838F, 0xFFAD1457, 0xFF4527A0, 0xFF283593, 0xFF00695C,
        0xFF9E9D24, 0xFF6D4C41, 0xFF37474F, 0xFF8E24AA, 0xFFD81B60,
        0xFF1E88E5, 0xFF43A047, 0xFFFB8C00, 0xFF5E35B1, 0xFF000000
    };

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    Button button(String s, int color) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextSize(18);
        b.setTextColor(Color.WHITE);
        b.setBackground(bg(color, 40));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 150);
        p.setMargins(12, 8, 12, 8);
        b.setLayoutParams(p);
        return b;
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.WHITE);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(30, 30, 30, 30);
        scroll.addView(root);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setPadding(30, 40, 30, 40);
        header.setBackground(bg(0xFF4A148C, 60));
        header.addView(text("👑", 60, 0xFFFFD700, true));
        header.addView(text("صانع الشعارات", 32, Color.WHITE, true));
        header.addView(text("اختر محلك واصنع شعارك", 17, 0xFFFFD700, false));
        root.addView(header);

        shopName = new EditText(this);
        shopName.setHint("اكتب اسم محلك هنا");
        shopName.setTextSize(20);
        shopName.setGravity(Gravity.CENTER);
        shopName.setPadding(20, 35, 20, 35);
        LinearLayout.LayoutParams ep = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT);
        ep.setMargins(0, 30, 0, 20);
        shopName.setLayoutParams(ep);
        root.addView(shopName);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        root.addView(content);

        Button sub = button("اشتراك 👑", 0xFFFF8F00);
        sub.setOnClickListener(v -> openWhatsapp());
        root.addView(sub);

        showShops();
        setContentView(scroll);
    }

    void showShops() {
        content.removeAllViews();
        content.addView(text("اختر نوع المحل", 24, 0xFF4A148C, true));
        for (int i = 0; i < shops.length; i++) {
            final int index = i;
            Button b = button(shops[i][0] + "  " + shops[i][1], colors[i]);
            b.setOnClickListener(v -> showLogos(index));
            content.addView(b);
        }
    }

    void showLogos(int shop) {
        content.removeAllViews();
        String name = shopName.getText().toString().trim();
        if (name.isEmpty()) name = "اسم محلك";

        content.addView(text(shops[shop][0] + " شعارات " + shops[shop][1],
            26, 0xFF4A148C, true));
        content.addView(text("أول ١٠ مجانية، والباقي باشتراك",
            16, Color.GRAY, false));

        Button back = button("⬅ رجوع للمحلات", 0xFF37474F);
        back.setOnClickListener(v -> showShops());
        content.addView(back);

        for (int i = 0; i < 20; i++) {
            final boolean free = i < 10;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(25, 25, 25, 25);
            card.setBackground(bg(0xFFF3E5F5, 50));
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
            cp.setMargins(0, 15, 0, 15);
            card.setLayoutParams(cp);

            LinearLayout logo = new LinearLayout(this);
            logo.setOrientation(LinearLayout.VERTICAL);
            logo.setPadding(20, 35, 20, 35);
            int radius = (i % 4 == 0) ? 200 : (i % 4 == 1) ? 60 :
                         (i % 4 == 2) ? 0 : 120;
            logo.setBackground(bg(colors[i], radius));
            logo.addView(text(shops[shop][0], 55, Color.WHITE, true));
            card.addView(logo);

            card.addView(text(name, 26, colors[i], true));
            card.addView(text(free ? "✅ مجاني - شكل " + (i + 1)
                                   : "🔒 اشتراك - شكل " + (i + 1),
                16, free ? 0xFF2E7D32 : 0xFFFF8F00, true));

            card.setOnClickListener(v -> {
                if (free) {
                    Toast.makeText(this, "اخترت شكل مجاني ✅",
                        Toast.LENGTH_LONG).show();
                } else {
                    openWhatsapp();
                }
            });
            content.addView(card);
        }
    }

    void openWhatsapp() {
        String msg = "مرحباً، أريد الاشتراك في صانع الشعارات 👑";
        Intent intent = new Intent(Intent.ACTION_VIEW,
            Uri.parse("https://wa.me/" + whatsapp +
                "?text=" + Uri.encode(msg)));
        startActivity(intent);
    }
}
