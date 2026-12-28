package com.example.arabiclogo;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String WA = "9677356341747";
    private static final int BG = 0xFF090806, CARD = 0xFF15120C, ELEV = 0xFF1D1810, GOLD = 0xFFD4AF37,
            GL = 0xFFF7E092, GD = 0xFF8C6B19, BRD = 0xFF332917, TXT = 0xFFF7F1E3, MUT = 0xFFBBA984;
    private static final String[] CATS = {"مطاعم", "مقاهي", "حلاقة", "عطور", "ملابس", "جوالات",
            "بقالة", "صيدلية", "ورش سيارات", "عقارات", "حلويات", "أثاث"};
    private static final String[] DEF_NAMES = {"الديوان الملكي", "مذاق البن", "الأنيق الملكي", "عود الملوك",
            "دار الأناقة", "عالم التقنية", "الخير والبركة", "شفاء بلس", "القمة للصيانة", "أبراج الرؤية", "مذاق الشام", "بيت الفخامة"};
    private static final String[] FRAMES = {"دائرة ملكية", "ختم الشريط", "معين فاخر", "أنيق عصري", "درع عربي",
            "ميدالية التاج", "نجمة مثمّنة", "إكليل الغار", "محراب أندلسي", "إشعاع شمسي",
            "سداسي ملكي", "إطار مزخرف", "راية الفخامة", "هلال ذهبي", "ختم بيضاوي"};
    private static final int[][] PALS = {
            {0xFF15120B, 0xFF070604, 0xFFD4AF37, 0xFFF7E092, 0xFF8C6B19},
            {0xFF191111, 0xFF090606, 0xFFD49A89, 0xFFF3CEC3, 0xFF8E5B4E},
            {0xFF141619, 0xFF07080A, 0xFFC5CCD6, 0xFFF0F4FA, 0xFF77808E},
            {0xFF0A1713, 0xFF040A08, 0xFFD8B348, 0xFFF6DF8F, 0xFF286E55},
            {0xFF17110B, 0xFF080604, 0xFFC88F4A, 0xFFEBC58B, 0xFF7E5222}};
    private static final int[] TP = {0, 1, 0, 2, 4, 0, 3, 0, 4, 1, 2, 0, 3, 0, 4};

    private int selCat = 0, selTpl = 0;
    private String shop = "";
    private LogoView hero;
    private TextView heroBadge, gridTitle;
    private LinearLayout catRow;
    private GridLayout grid;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.setBackgroundColor(0xFF100E0A);
        top.setPadding(dp(16), dp(12), dp(16), dp(10));
        LinearLayout tBox = new LinearLayout(this);
        tBox.setOrientation(LinearLayout.VERTICAL);
        tBox.addView(txt("👑 شعار فاخر", 20, GL, true));
        tBox.addView(txt("استوديو الشعارات العربية الملكية", 11, MUT, false));
        top.addView(tBox, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        TextView proTop = txt("👑 اشتراك", 13, GL, true);
        proTop.setPadding(dp(14), dp(8), dp(14), dp(8));
        proTop.setBackground(rect(0xFF282010, GOLD, 1, 20));
        proTop.setOnClickListener(v -> showSub(null));
        top.addView(proTop);
        root.addView(top);

        ScrollView sv = new ScrollView(this);
        root.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(14), dp(12), dp(14), dp(18));
        sv.addView(body);

        HorizontalScrollView hsv = new HorizontalScrollView(this);
        hsv.setHorizontalScrollBarEnabled(false);
        catRow = new LinearLayout(this);
        catRow.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        hsv.addView(catRow);
        body.addView(hsv);

        body.addView(gap(12));
        LinearLayout hCard = new LinearLayout(this);
        hCard.setGravity(Gravity.CENTER);
        hCard.setPadding(dp(10), dp(10), dp(10), dp(10));
        hCard.setBackground(rect(CARD, GOLD, 1.5f, 18));
        FrameLayout stage = new FrameLayout(this);
        hero = new LogoView(this);
        stage.addView(hero, new FrameLayout.LayoutParams(-1, -1));
        heroBadge = txt("", 11, 0xFF9BF0C9, true);
        heroBadge.setPadding(dp(10), dp(4), dp(10), dp(4));
        heroBadge.setBackground(rect(0xFF164C35, 0xFF34A876, 1, 14));
        FrameLayout.LayoutParams blp = new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.END);
        blp.setMargins(dp(8), dp(8), dp(8), dp(8));
        stage.addView(heroBadge, blp);
        hCard.addView(stage, new LinearLayout.LayoutParams(dp(236), dp(236)));
        body.addView(hCard);

        body.addView(gap(10));
        EditText input = new EditText(this);
        input.setHint("اكتب اسم محلك هنا...");
        input.setHintTextColor(0x88BBA984);
        input.setTextColor(TXT);
        input.setSingleLine(true);
        input.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        input.setPadding(dp(14), dp(12), dp(14), dp(12));
        input.setBackground(rect(ELEV, GOLD, 1.2f, 14));
        input.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void onTextChanged(CharSequence s, int st, int bf, int c) {
                shop = s == null ? "" : s.toString();
                refresh();
            }
            @Override public void afterTextChanged(Editable s) {}
        });
        body.addView(input, new LinearLayout.LayoutParams(-1, -2));

        body.addView(gap(14));
        gridTitle = txt("", 15, GL, true);
        body.addView(gridTitle);
        body.addView(txt("15 قالباً (5 مجانية • 10 باشتراك 👑)", 12, MUT, false));
        body.addView(gap(8));
        grid = new GridLayout(this);
        grid.setColumnCount(2);
        grid.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        body.addView(grid, new LinearLayout.LayoutParams(-1, -2));

        LinearLayout bot = new LinearLayout(this);
        bot.setPadding(dp(14), dp(8), dp(14), dp(12));
        bot.setBackgroundColor(BG);
        Button subBtn = new Button(this);
        subBtn.setText("👑  اشترك لفتح جميع الشعارات الملكية");
        subBtn.setTextColor(BG);
        subBtn.setTypeface(Typeface.DEFAULT_BOLD);
        subBtn.setAllCaps(false);
        GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{GD, GL, GOLD});
        gd.setCornerRadius(dp(16));
        subBtn.setBackground(gd);
        subBtn.setOnClickListener(v -> showSub(null));
        bot.addView(subBtn, new LinearLayout.LayoutParams(-1, dp(50)));
        root.addView(bot);

        setContentView(root);
        renderCats();
        renderGrid();
        updateHero();
    }

    private void renderCats() {
        catRow.removeAllViews();
        for (int i = 0; i < CATS.length; i++) {
            final int idx = i;
            boolean s = i == selCat;
            TextView tv = txt(CATS[i], 13, s ? BG : TXT, true);
            tv.setPadding(dp(15), dp(9), dp(15), dp(9));
            tv.setBackground(rect(s ? GOLD : CARD, s ? GL : BRD, 1.2f, 14));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
            lp.setMargins(dp(4), 0, dp(4), 0);
            tv.setOnClickListener(v -> {
                selCat = idx;
                if (selTpl >= 5) selTpl = 0;
                renderCats();
                renderGrid();
                updateHero();
            });
            catRow.addView(tv, lp);
        }
    }

    private void renderGrid() {
        grid.removeAllViews();
        gridTitle.setText("قوالب قسم " + CATS[selCat]);
        int cellW = (getResources().getDisplayMetrics().widthPixels - dp(50)) / 2;
        for (int i = 0; i < FRAMES.length; i++) {
            final int idx = i;
            final boolean pro = i >= 5, sel = i == selTpl;
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(6), dp(6), dp(6), dp(8));
            card.setBackground(rect(CARD, sel ? GL : (pro ? 0x66D4AF37 : BRD), sel ? 2 : 1, 16));
            FrameLayout box = new FrameLayout(this);
            LogoView lv = new LogoView(this);
            lv.set(selCat, idx, TP[idx], name());
            box.addView(lv, new FrameLayout.LayoutParams(-1, -1));
            TextView bg = txt(pro ? "👑" : "مجاني", pro ? 12 : 10, pro ? GL : 0xFF9BF0C9, true);
            bg.setPadding(dp(7), dp(2), dp(7), dp(2));
            bg.setBackground(rect(pro ? 0xDD090806 : 0xFF164C35, pro ? GOLD : 0xFF34A876, 1, 12));
            FrameLayout.LayoutParams flp = new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.END);
            flp.setMargins(dp(5), dp(5), dp(5), dp(5));
            box.addView(bg, flp);
            card.addView(box, new LinearLayout.LayoutParams(-1, cellW - dp(12)));
            TextView tt = txt(FRAMES[idx] + (pro ? " 👑" : ""), 12, sel ? GL : TXT, true);
            tt.setGravity(Gravity.CENTER);
            tt.setPadding(0, dp(5), 0, 0);
            card.addView(tt, new LinearLayout.LayoutParams(-1, -2));
            card.setOnClickListener(v -> {
                if (pro) showSub(FRAMES[idx]);
                else { selTpl = idx; renderGrid(); updateHero(); }
            });
            GridLayout.LayoutParams glp = new GridLayout.LayoutParams();
            glp.width = cellW;
            glp.setMargins(dp(5), dp(5), dp(5), dp(5));
            grid.addView(card, glp);
        }
    }

    private void updateHero() {
        hero.set(selCat, selTpl, TP[selTpl], name());
        heroBadge.setText(FRAMES[selTpl] + " • مجاني");
    }

    private void refresh() {
        updateHero();
        for (int i = 0; i < grid.getChildCount(); i++) {
            FrameLayout fl = (FrameLayout) ((LinearLayout) grid.getChildAt(i)).getChildAt(0);
            ((LogoView) fl.getChildAt(0)).set(selCat, i, TP[i], name());
        }
    }

    private String name() {
        String s = shop.trim();
        return s.isEmpty() ? DEF_NAMES[selCat] : s;
    }

    private void showSub(String locked) {
        Dialog d = new Dialog(this);
        d.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        LinearLayout b = new LinearLayout(this);
        b.setOrientation(LinearLayout.VERTICAL);
        b.setGravity(Gravity.CENTER_HORIZONTAL);
        b.setPadding(dp(20), dp(20), dp(20), dp(18));
        b.setBackground(rect(0xFF14110C, GOLD, 1.5f, 20));
        b.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        b.addView(txt("👑 باقات الاشتراك الملكي", 19, GL, true));
        TextView info = txt((locked != null ? "قالب «" + locked + "» باشتراك.\n" : "") + "افتح 120 قالباً ملكياً في كل الأقسام:", 13, MUT, false);
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, dp(6), 0, dp(14));
        b.addView(info);

        final String[] plans = {"الاشتراك 2000 عملة صنعاء", "الاشتراك 4000 عملة عدن"};
        final String[] pick = {plans[0]};
        Spinner sp = new Spinner(this);
        sp.setBackground(rect(ELEV, GOLD, 1.2f, 12));
        sp.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, plans) {
            @Override public View getView(int p, View v, ViewGroup pr) {
                TextView t = txt(plans[p], 14, GL, true);
                t.setPadding(dp(14), dp(12), dp(14), dp(12));
                return t;
            }
            @Override public View getDropDownView(int p, View v, ViewGroup pr) {
                TextView t = txt(plans[p], 14, TXT, true);
                t.setBackgroundColor(CARD);
                t.setPadding(dp(16), dp(13), dp(16), dp(13));
                return t;
            }
        });
        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> a, View v, int p, long id) { pick[0] = plans[p]; }
            @Override public void onNothingSelected(AdapterView<?> a) {}
        });
        b.addView(sp, new LinearLayout.LayoutParams(-1, dp(50)));
        b.addView(gap(14));

        Button wa = new Button(this);
        wa.setText("تواصل عبر واتساب لتفعيل الاشتراك");
        wa.setTextColor(Color.WHITE);
        wa.setTypeface(Typeface.DEFAULT_BOLD);
        wa.setBackground(rect(0xFF1E9E52, 0xFF3FD07A, 1, 14));
        wa.setOnClickListener(v -> {
            String msg = "مرحباً، أرغب بالاشتراك في تطبيق شعار فاخر — " + pick[0] + " (اسم المحل: " + name() + ")";
            try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/" + WA + "?text=" + Uri.encode(msg)))); }
            catch (Exception e) { Toast.makeText(this, "واتساب: +" + WA, Toast.LENGTH_LONG).show(); }
            d.dismiss();
        });
        b.addView(wa, new LinearLayout.LayoutParams(-1, dp(48)));
        TextView cl = txt("إغلاق", 13, MUT, true);
        cl.setPadding(dp(20), dp(10), dp(20), dp(4));
        cl.setOnClickListener(v -> d.dismiss());
        b.addView(cl);
        d.setContentView(b);
        if (d.getWindow() != null) d.getWindow().setLayout((int) (getResources().getDisplayMetrics().widthPixels * 0.9f), -2);
        d.show();
    }

    private TextView txt(String s, float sp, int c, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        t.setTextColor(c);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private View gap(int d) {
        View v = new View(this);
        v.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(d)));
        return v;
    }

    private GradientDrawable rect(int f, int s, float sw, float r) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(f);
        g.setCornerRadius(dp(r));
        if (sw > 0) g.setStroke(dp(sw), s);
        return g;
    }

    private int dp(float v) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics()));
    }

    private static class LogoView extends View {
        int cat, frm, pal;
        String nm = "شعار فاخر";
        LogoView(Context c) { super(c); }
        void set(int c, int f, int p, String n) { cat = c; frm = f; pal = p; nm = n; invalidate(); }

        @Override
        protected void onDraw(Canvas c) {
            float w = getWidth(), h = getHeight();
            if (w <= 0 || h <= 0) return;
            int[] p = PALS[pal % PALS.length];
            float cx = w / 2f, cy = h / 2f, r = Math.min(w, h) * 0.41f, u = Math.min(w, h) / 400f;
            Paint bg = new Paint(1);
            bg.setShader(new LinearGradient(0, 0, w, h, p[0], p[1], Shader.TileMode.CLAMP));
            c.drawRect(0, 0, w, h, bg);
            Paint hl = new Paint(1);
            hl.setShader(new RadialGradient(cx, cy * 0.9f, r * 1.15f, Color.argb(48, Color.red(p[2]), Color.green(p[2]), Color.blue(p[2])), 0, Shader.TileMode.CLAMP));
            c.drawCircle(cx, cy * 0.9f, r * 1.15f, hl);
            Shader sh = new LinearGradient(cx - r, cy - r, cx + r, cy + r, new int[]{p[4], p[3], p[2], p[3], p[4]}, new float[]{0f, .25f, .52f, .78f, 1f}, Shader.TileMode.CLAMP);
            Paint st = new Paint(1); st.setStyle(Paint.Style.STROKE); st.setStrokeCap(Paint.Cap.ROUND); st.setStrokeJoin(Paint.Join.ROUND); st.setShader(sh);
            Paint fl = new Paint(1); fl.setShader(sh);
            Paint cut = new Paint(1); cut.setColor(p[1]);

            float iy = cy - r * .25f, is = r * .31f, ty = cy + r * .34f, mw = r * 1.24f, dy = cy + r * .10f;
            boolean div = true;
            if (frm == 0 || frm == 5) {
                st.setStrokeWidth(4.5f * u); c.drawCircle(cx, cy + (frm == 5 ? r * .06f : 0), r * (frm == 5 ? .8f : 1f), st);
                st.setStrokeWidth(1.6f * u); c.drawCircle(cx, cy + (frm == 5 ? r * .06f : 0), r * (frm == 5 ? .71f : .9f), st);
                crown(c, cx, cy - r * (frm == 5 ? .82f : .72f), (frm == 5 ? 40 : 24) * u, fl);
            } else if (frm == 1 || frm == 12) {
                st.setStrokeWidth(4f * u);
                if (frm == 1) c.drawCircle(cx, cy - r * .05f, r * .88f, st);
                else { c.drawOval(new RectF(cx - r * .72f, cy - r * .84f, cx + r * .72f, cy + r * .56f), st); crown(c, cx, cy - r * .88f, 28 * u, fl); }
                banner(c, cx, cy + r * .14f, cy + r * .52f, r, u, cut, st, fl);
                iy = cy - r * .30f; ty = cy + r * .33f; mw = r * 1.54f; div = false;
            } else if (frm == 2) {
                st.setStrokeWidth(4.4f * u); c.drawPath(diam(cx, cy, r * .97f), st);
                st.setStrokeWidth(1.6f * u); c.drawPath(diam(cx, cy, r * .86f), st);
                RectF pr = new RectF(cx - r * .86f, cy - r * .04f, cx + r * .86f, cy + r * .33f);
                c.drawRoundRect(pr, 8 * u, 8 * u, cut); c.drawRoundRect(pr, 8 * u, 8 * u, st);
                iy = cy - r * .31f; is = r * .26f; ty = cy + r * .145f; mw = r * 1.44f; div = false;
            } else if (frm == 3) {
                float d = r * .92f, l = r * .27f; st.setStrokeWidth(3.5f * u);
                float[][] pts = {{-1, -1}, {1, -1}, {-1, 1}, {1, 1}};
                for (float[] k : pts) {
                    c.drawLine(cx + k[0] * d, cy + k[1] * d, cx + k[0] * (d - l), cy + k[1] * d, st);
                    c.drawLine(cx + k[0] * d, cy + k[1] * d, cx + k[0] * d, cy + k[1] * (d - l), st);
                }
                st.setStrokeWidth(1.5f * u);
                c.drawLine(cx - r * .65f, cy + r * .08f, cx + r * .65f, cy + r * .08f, st);
                c.drawLine(cx - r * .65f, cy + r * .50f, cx + r * .65f, cy + r * .50f, st);
                iy = cy - r * .30f; is = r * .37f; ty = cy + r * .29f; mw = r * 1.48f; div = false;
            } else if (frm == 4 || frm == 8) {
                Path p1 = frm == 4 ? shield(cx, cy, r * .88f, r * .96f) : arch(cx, cy, r * .83f, r * .94f);
                Path p2 = frm == 4 ? shield(cx, cy, r * .78f, r * .85f) : arch(cx, cy, r * .73f, r * .84f);
                st.setStrokeWidth(4.8f * u); c.drawPath(p1, st);
                st.setStrokeWidth(1.6f * u); c.drawPath(p2, st);
            } else if (frm == 6 || frm == 10) {
                if (frm == 6) {
                    st.setStrokeWidth(3.8f * u);
                    c.drawRect(cx - r * .77f, cy - r * .77f, cx + r * .77f, cy + r * .77f, st);
                    c.save(); c.rotate(45, cx, cy); c.drawRect(cx - r * .77f, cy - r * .77f, cx + r * .77f, cy + r * .77f, st); c.restore();
                    c.drawCircle(cx, cy, r * .76f, cut); st.setStrokeWidth(2.2f * u); c.drawCircle(cx, cy, r * .76f, st);
                } else {
                    st.setStrokeWidth(4.6f * u); c.drawPath(poly(cx, cy, r * .95f, 6), st);
                    st.setStrokeWidth(1.8f * u); c.drawPath(poly(cx, cy, r * .84f, 6), st);
                }
            } else if (frm == 7) {
                st.setStrokeWidth(2.4f * u); RectF lr = new RectF(cx - r * .88f, cy - r * .88f, cx + r * .88f, cy + r * .88f);
                c.drawArc(lr, -55, 110, false, st); c.drawArc(lr, 125, 110, false, st);
                for (int i = 0; i < 7; i++) for (int s : new int[]{-1, 1}) {
                    double a = Math.toRadians((s > 0 ? -48 : 132) + i * 16);
                    c.save(); c.translate(cx + (float) (r * .88f * Math.cos(a)), cy + (float) (r * .88f * Math.sin(a)));
                    c.rotate((float) Math.toDegrees(a) + 25); c.drawOval(new RectF(-3 * u, -12 * u, 3 * u, 0), fl); c.restore();
                }
                crown(c, cx, cy - r * .78f, 26 * u, fl); mw = r * 1.08f;
            } else if (frm == 9) {
                iy = cy - r * .24f; is = r * .25f; st.setStrokeWidth(2 * u);
                for (int i = 0; i < 20; i++) {
                    double a = Math.toRadians(i * 18); float ro = i % 2 == 0 ? r * .66f : r * .52f;
                    c.drawLine(cx + (float) (r * .36f * Math.cos(a)), iy + (float) (r * .36f * Math.sin(a)), cx + (float) (ro * Math.cos(a)), iy + (float) (ro * Math.sin(a)), st);
                }
                c.drawCircle(cx, iy, r * .36f, cut); st.setStrokeWidth(2.5f * u); c.drawCircle(cx, iy, r * .36f, st);
                RectF nr = new RectF(cx - r * .88f, cy + r * .20f, cx + r * .88f, cy + r * .58f);
                c.drawRoundRect(nr, 12 * u, 12 * u, cut); c.drawRoundRect(nr, 12 * u, 12 * u, st);
                ty = cy + r * .39f; mw = r * 1.54f; div = false;
            } else if (frm == 11) {
                st.setStrokeWidth(4.2f * u); c.drawRoundRect(new RectF(cx - r * .95f, cy - r * .84f, cx + r * .95f, cy + r * .84f), 18 * u, 18 * u, st);
                st.setStrokeWidth(1.6f * u); c.drawRoundRect(new RectF(cx - r * .86f, cy - r * .75f, cx + r * .86f, cy + r * .75f), 12 * u, 12 * u, st);
                crown(c, cx, cy - r * .92f, 28 * u, fl); mw = r * 1.48f;
            } else if (frm == 13) {
                st.setStrokeWidth(7.5f * u); c.drawArc(new RectF(cx - r * .88f, cy - r * .88f, cx + r * .88f, cy + r * .88f), 110, 220, false, st);
                st.setStrokeWidth(2 * u); c.drawCircle(cx, cy, r * .78f, st);
                star(c, cx + r * .74f, cy - r * .40f, 12 * u, fl); star(c, cx + r * .84f, cy - r * .20f, 7 * u, fl);
            } else {
                st.setStrokeWidth(4.6f * u); c.drawOval(new RectF(cx - r * .98f, cy - r * .78f, cx + r * .98f, cy + r * .78f), st);
                st.setStrokeWidth(1.8f * u); st.setPathEffect(new DashPathEffect(new float[]{4 * u, 5 * u}, 0));
                c.drawOval(new RectF(cx - r * .89f, cy - r * .69f, cx + r * .89f, cy + r * .69f), st);
                st.setPathEffect(null); star(c, cx - r * .75f, cy, 9 * u, fl); star(c, cx + r * .75f, cy, 9 * u, fl);
            }

            drawIcon(c, cat, cx, iy, is, u, sh, cut);
            if (div) {
                st.setStrokeWidth(1.8f * u);
                c.drawLine(cx - r * .42f, dy, cx - 10 * u, dy, st);
                c.drawLine(cx + 10 * u, dy, cx + r * .42f, dy, st);
                c.drawPath(diam(cx, dy, 5 * u), fl);
            }
            drawText(c, nm, cx, ty, mw, r * .44f, 30 * u, 10 * u, p);
        }

        private void drawText(Canvas c, String t, float cx, float cy, float mw, float mh, float maxS, float minS, int[] p) {
            Paint tp = new Paint(1); tp.setTextAlign(Paint.Align.CENTER);
            tp.setTypeface(Typeface.create(Typeface.SERIF, Typeface.BOLD));
            float sz = maxS; tp.setTextSize(sz);
            while (sz > minS && tp.measureText(t) > mw) tp.setTextSize(sz -= 1f);
            String l1 = t, l2 = null;
            if (tp.measureText(t) > mw && t.contains(" ")) {
                String[] w = t.trim().split("\\s+");
                if (w.length >= 2) {
                    int m = w.length / 2;
                    StringBuilder a = new StringBuilder(), b = new StringBuilder();
                    for (int i = 0; i < w.length; i++) (i < m ? a : b).append(w[i]).append(" ");
                    l1 = a.toString().trim(); l2 = b.toString().trim();
                    sz = maxS * .85f; tp.setTextSize(sz);
                    while (sz > minS * .85f && (tp.measureText(l1) > mw || tp.measureText(l2) > mw || tp.getFontSpacing() * 1.9f > mh)) tp.setTextSize(sz -= .8f);
                }
            }
            tp.setShader(new LinearGradient(cx, cy - mh / 2, cx, cy + mh / 2, p[3], p[2], Shader.TileMode.CLAMP));
            tp.setShadowLayer(4, 0, 2, 0xAA000000);
            float sh = -(tp.getFontMetrics().ascent + tp.getFontMetrics().descent) / 2f;
            if (l2 == null) c.drawText(l1, cx, cy + sh, tp);
            else { float lh = tp.getFontSpacing() * .95f; c.drawText(l1, cx, cy - lh / 2 + sh, tp); c.drawText(l2, cx, cy + lh / 2 + sh, tp); }
        }

        private void drawIcon(Canvas c, int cat, float cx, float cy, float s, float u, Shader sh, Paint cut) {
            Paint st = new Paint(1); st.setStyle(Paint.Style.STROKE); st.setStrokeWidth(Math.max(2 * u, s * .08f)); st.setStrokeCap(Paint.Cap.ROUND); st.setShader(sh);
            Paint fl = new Paint(1); fl.setShader(sh);
            switch (cat) {
                case 0: c.drawArc(new RectF(cx - s * .78f, cy - s * .36f, cx + s * .78f, cy + s * .70f), 180, 180, true, fl);
                    c.drawCircle(cx, cy - s * .44f, s * .10f, fl); c.drawLine(cx - s * .88f, cy + s * .25f, cx + s * .88f, cy + s * .25f, st); break;
                case 1: c.drawRoundRect(new RectF(cx - s * .5f, cy - s * .14f, cx + s * .44f, cy + s * .46f), s * .18f, s * .18f, fl);
                    c.drawArc(new RectF(cx + s * .28f, cy - s * .02f, cx + s * .72f, cy + s * .34f), -85, 185, false, st);
                    c.drawLine(cx - s * .72f, cy + s * .56f, cx + s * .68f, cy + s * .56f, st);
                    c.drawLine(cx - s * .16f, cy - s * .26f, cx - s * .10f, cy - s * .60f, st); c.drawLine(cx + s * .12f, cy - s * .26f, cx + s * .18f, cy - s * .60f, st); break;
                case 2: st.setStrokeWidth(s * .11f);
                    c.drawLine(cx - s * .4f, cy + s * .32f, cx + s * .6f, cy - s * .56f, st); c.drawLine(cx + s * .4f, cy + s * .32f, cx - s * .6f, cy - s * .56f, st);
                    c.drawCircle(cx - s * .44f, cy + s * .42f, s * .22f, st); c.drawCircle(cx + s * .44f, cy + s * .42f, s * .22f, st); break;
                case 3: c.drawRoundRect(new RectF(cx - s * .5f, cy - s * .16f, cx + s * .5f, cy + s * .64f), s * .2f, s * .2f, fl);
                    c.drawRoundRect(new RectF(cx - s * .26f, cy + s * .08f, cx + s * .26f, cy + s * .42f), s * .06f, s * .06f, cut);
                    c.drawRoundRect(new RectF(cx - s * .24f, cy - s * .58f, cx + s * .24f, cy - s * .18f), s * .08f, s * .08f, fl); star(c, cx + s * .64f, cy - s * .46f, s * .14f, fl); break;
                case 4: Path h = new Path(); h.moveTo(cx, cy - s * .3f); h.lineTo(cx + s * .78f, cy + s * .34f); h.lineTo(cx - s * .78f, cy + s * .34f); h.close();
                    c.drawPath(h, st); c.drawLine(cx, cy - s * .3f, cx, cy - s * .58f, st); c.drawPath(diam(cx, cy + s * .1f, s * .15f), fl); break;
                case 5: c.drawRoundRect(new RectF(cx - s * .42f, cy - s * .62f, cx + s * .42f, cy + s * .62f), s * .16f, s * .16f, st);
                    c.drawRoundRect(new RectF(cx - s * .3f, cy - s * .44f, cx + s * .3f, cy + s * .40f), s * .06f, s * .06f, fl); star(c, cx, cy, s * .2f, cut); break;
                case 6: Path b = new Path(); b.moveTo(cx - s * .7f, cy); b.lineTo(cx + s * .7f, cy); b.lineTo(cx + s * .52f, cy + s * .56f); b.lineTo(cx - s * .52f, cy + s * .56f); b.close();
                    c.drawPath(b, fl); c.drawArc(new RectF(cx - s * .44f, cy - s * .54f, cx + s * .44f, cy + s * .08f), 180, 180, false, st); break;
                case 7: c.drawPath(shield(cx, cy, s * .66f, s * .74f), fl);
                    c.drawRect(cx - s * .09f, cy - s * .36f, cx + s * .09f, cy + s * .20f, cut); c.drawRect(cx - s * .28f, cy - s * .17f, cx + s * .28f, cy + s * .01f, cut); break;
                case 8: Path g = new Path(); for (int i = 0; i < 16; i++) { float rr = i % 2 == 0 ? s * .68f : s * .5f; double a = i * Math.PI / 8; if (i == 0) g.moveTo(cx + (float) (rr * Math.cos(a)), cy + (float) (rr * Math.sin(a))); else g.lineTo(cx + (float) (rr * Math.cos(a)), cy + (float) (rr * Math.sin(a))); }
                    g.close(); c.drawPath(g, fl); c.drawCircle(cx, cy, s * .3f, cut); c.save(); c.rotate(-45, cx, cy); c.drawRect(cx - s * .45f, cy - s * .09f, cx + s * .45f, cy + s * .09f, fl); c.restore(); break;
                case 9: c.drawRect(cx - s * .66f, cy - s * .12f, cx - s * .26f, cy + s * .5f, fl); c.drawRect(cx - s * .22f, cy - s * .6f, cx + s * .22f, cy + s * .5f, fl);
                    c.drawRect(cx + s * .26f, cy - s * .24f, cx + s * .66f, cy + s * .5f, fl); c.drawRect(cx - s * .08f, cy - s * .36f, cx + s * .08f, cy - s * .22f, cut); c.drawLine(cx - s * .84f, cy + s * .54f, cx + s * .84f, cy + s * .54f, st); break;
                case 10: c.drawRoundRect(new RectF(cx - s * .64f, cy + s * .08f, cx + s * .64f, cy + s * .52f), s * .08f, s * .08f, fl);
                    c.drawRoundRect(new RectF(cx - s * .42f, cy - s * .34f, cx + s * .42f, cy + s * .08f), s * .08f, s * .08f, fl); c.drawCircle(cx, cy - s * .48f, s * .13f, fl); break;
                default: c.drawRoundRect(new RectF(cx - s * .5f, cy - s * .54f, cx + s * .5f, cy + s * .10f), s * .2f, s * .2f, fl);
                    c.drawRoundRect(new RectF(cx - s * .68f, cy - s * .04f, cx + s * .68f, cy + s * .34f), s * .12f, s * .12f, fl);
                    c.drawLine(cx - s * .5f, cy + s * .34f, cx - s * .6f, cy + s * .6f, st); c.drawLine(cx + s * .5f, cy + s * .34f, cx + s * .6f, cy + s * .6f, st); break;
            }
        }

        private void crown(Canvas c, float cx, float cy, float w, Paint fl) {
            float h = w * .52f, hw = w / 2; Path p = new Path();
            p.moveTo(cx - hw, cy + h * .55f); p.lineTo(cx - hw * 1.1f, cy - h * .2f); p.lineTo(cx - hw * .45f, cy + h * .1f);
            p.lineTo(cx, cy - h * .56f); p.lineTo(cx + hw * .45f, cy + h * .1f); p.lineTo(cx + hw * 1.1f, cy - h * .2f); p.lineTo(cx + hw, cy + h * .55f); p.close(); c.drawPath(p, fl);
        }
        private void star(Canvas c, float cx, float cy, float r, Paint fl) {
            float i = r * .28f; Path p = new Path();
            p.moveTo(cx, cy - r); p.quadTo(cx + i, cy - i, cx + r, cy); p.quadTo(cx + i, cy + i, cx, cy + r);
            p.quadTo(cx - i, cy + i, cx - r, cy); p.quadTo(cx - i, cy - i, cx, cy - r); p.close(); c.drawPath(p, fl);
        }
        private void banner(Canvas c, float cx, float t, float b, float hw, float u, Paint cut, Paint st, Paint fl) {
            RectF r = new RectF(cx - hw * .96f, t, cx + hw * .96f, b);
            c.drawRoundRect(r, 8 * u, 8 * u, cut); st.setStrokeWidth(3 * u); c.drawRoundRect(r, 8 * u, 8 * u, st);
            c.drawPath(diam(cx - hw * .86f, (t + b) / 2, 4 * u), fl); c.drawPath(diam(cx + hw * .86f, (t + b) / 2, 4 * u), fl);
        }
        private Path diam(float cx, float cy, float r) {
            Path p = new Path(); p.moveTo(cx, cy - r); p.lineTo(cx + r, cy); p.lineTo(cx, cy + r); p.lineTo(cx - r, cy); p.close(); return p;
        }
        private Path shield(float cx, float cy, float hw, float hh) {
            Path p = new Path(); p.moveTo(cx, cy - hh); p.lineTo(cx + hw, cy - hh * .66f);
            p.cubicTo(cx + hw * 1.04f, cy + hh * .16f, cx + hw * .62f, cy + hh * .68f, cx, cy + hh);
            p.cubicTo(cx - hw * .62f, cy + hh * .68f, cx - hw * 1.04f, cy + hh * .16f, cx - hw, cy - hh * .66f); p.close(); return p;
        }
        private Path arch(float cx, float cy, float hw, float hh) {
            Path p = new Path(); p.moveTo(cx - hw, cy + hh * .85f); p.lineTo(cx - hw, cy - hh * .18f);
            p.cubicTo(cx - hw, cy - hh * .66f, cx - hw * .42f, cy - hh * .8f, cx, cy - hh);
            p.cubicTo(cx + hw * .42f, cy - hh * .8f, cx + hw, cy - hh * .66f, cx + hw, cy - hh * .18f); p.lineTo(cx + hw, cy + hh * .85f); p.close(); return p;
        }
        private Path poly(float cx, float cy, float r, int n) {
            Path p = new Path();
            for (int i = 0; i < n; i++) {
                double a = Math.toRadians(-90 + 360f / n * i);
                if (i == 0) p.moveTo(cx + (float) (r * Math.cos(a)), cy + (float) (r * Math.sin(a)));
                else p.lineTo(cx + (float) (r * Math.cos(a)), cy + (float) (r * Math.sin(a)));
            }
            p.close(); return p;
        }
    }
}
