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
import android.view.inputmethod.EditorInfo;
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

    private static final String WHATSAPP_NUMBER = "9677356341747";

    private static final int BG_DARK = 0xFF090806;
    private static final int BG_CARD = 0xFF15120C;
    private static final int BG_ELEVATED = 0xFF1D1810;
    private static final int GOLD = 0xFFD4AF37;
    private static final int GOLD_LIGHT = 0xFFF7E092;
    private static final int GOLD_DEEP = 0xFF8C6B19;
    private static final int BORDER_SUBTLE = 0xFF332917;
    private static final int TEXT_IVORY = 0xFFF7F1E3;
    private static final int TEXT_MUTED = 0xFFBBA984;
    private static final int FREE_BG = 0xFF164C35;
    private static final int FREE_BORDER = 0xFF34A876;
    private static final int FREE_TEXT = 0xFF9BF0C9;
    private static final int WA_GREEN = 0xFF1E9E52;

    private static final String[] CATEGORIES = {
            "مطاعم", "مقاهي", "حلاقة", "عطور",
            "ملابس", "جوالات", "بقالة", "صيدلية",
            "ورش سيارات", "عقارات", "حلويات", "أثاث"
    };

    private static final String[] DEFAULT_NAMES = {
            "الديوان الملكي", "مذاق البن", "الأنيق الملكي", "عود الملوك",
            "دار الأناقة", "عالم التقنية", "الخير والبركة", "شفاء بلس",
            "القمة للصيانة", "أبراج الرؤية", "مذاق الشام", "بيت الفخامة"
    };

    private static final String[] FRAME_NAMES = {
            "دائرة ملكية", "ختم الشريط", "معين فاخر", "أنيق عصري", "درع عربي",
            "ميدالية التاج", "نجمة مثمّنة", "إكليل الغار", "محراب أندلسي", "إشعاع شمسي",
            "سداسي ملكي", "إطار مزخرف", "راية الفخامة", "هلال ذهبي", "ختم بيضاوي"
    };

    private static final int[][] PALETTES = {
            {0xFF15120B, 0xFF070604, 0xFFD4AF37, 0xFFF7E092, 0xFF8C6B19},
            {0xFF191111, 0xFF090606, 0xFFD49A89, 0xFFF3CEC3, 0xFF8E5B4E},
            {0xFF141619, 0xFF07080A, 0xFFC5CCD6, 0xFFF0F4FA, 0xFF77808E},
            {0xFF0A1713, 0xFF040A08, 0xFFD8B348, 0xFFF6DF8F, 0xFF286E55},
            {0xFF17110B, 0xFF080604, 0xFFC88F4A, 0xFFEBC58B, 0xFF7E5222}
    };

    private static final int[] TEMPLATE_DEFAULT_PALETTE = {
            0, 1, 0, 2, 4, 0, 3, 0, 4, 1, 2, 0, 3, 0, 4
    };

    private int selectedCategory = 0;
    private int selectedTemplate = 0;
    private String currentShopName = "";

    private LogoView heroLogoView;
    private TextView heroBadgeView;
    private TextView templatesHeaderView;
    private LinearLayout categoriesRow;
    private GridLayout templatesGrid;
    private EditText nameInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG_DARK);
        getWindow().setNavigationBarColor(BG_DARK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG_DARK);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        // Top Bar
        root.addView(buildTopBar());

        // Scrollable Body
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        LinearLayout.LayoutParams scrollLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        );
        root.addView(scrollView, scrollLp);

        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(14), dp(12), dp(14), dp(20));
        body.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        scrollView.addView(body);

        // Categories label + horizontal strip
        TextView catLabel = makeText("أقسام المحلات", 12, TEXT_MUTED, true);
        catLabel.setPadding(dp(4), 0, dp(4), dp(6));
        body.addView(catLabel);

        HorizontalScrollView catScroll = new HorizontalScrollView(this);
        catScroll.setHorizontalScrollBarEnabled(false);
        catScroll.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        categoriesRow = new LinearLayout(this);
        categoriesRow.setOrientation(LinearLayout.HORIZONTAL);
        categoriesRow.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        catScroll.addView(categoriesRow);
        body.addView(catScroll);

        // Hero Preview Card
        body.addView(spacer(14));
        body.addView(buildHeroPreview());

        // Shop Name Input
        body.addView(spacer(12));
        nameInput = new EditText(this);
        nameInput.setHint("اكتب اسم محلك أو علامتك التجارية...");
        nameInput.setHintTextColor(0x88BBA984);
        nameInput.setTextColor(TEXT_IVORY);
        nameInput.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        nameInput.setSingleLine(true);
        nameInput.setImeOptions(EditorInfo.IME_ACTION_DONE);
        nameInput.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        nameInput.setPadding(dp(16), dp(13), dp(16), dp(13));
        nameInput.setBackground(roundRect(BG_ELEVATED, GOLD, dp(1.2f), dp(14)));
        nameInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) {
                currentShopName = s == null ? "" : s.toString();
                refreshLogos();
            }
            @Override public void afterTextChanged(Editable s) {}
        });
        body.addView(nameInput, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        // Templates Section Header
        body.addView(spacer(16));
        templatesHeaderView = makeText("", 15, GOLD_LIGHT, true);
        templatesHeaderView.setPadding(dp(4), 0, dp(4), dp(2));
        body.addView(templatesHeaderView);

        TextView templatesSub = makeText("15 قالباً مختلفاً (5 مجانية • 10 باشتراك 👑)", 12, TEXT_MUTED, false);
        templatesSub.setPadding(dp(4), 0, dp(4), dp(10));
        body.addView(templatesSub);

        // 2-Column Templates Grid
        templatesGrid = new GridLayout(this);
        templatesGrid.setColumnCount(2);
        templatesGrid.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        body.addView(templatesGrid, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        // Sticky Bottom Golden Subscription Button
        root.addView(buildBottomSubscribeBar());

        setContentView(root);
        renderCategories();
        renderTemplatesGrid();
        updateHeroPreview();
    }

    private View buildTopBar() {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.VERTICAL);
        bar.setBackgroundColor(0xFF100E0A);
        bar.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(16), dp(12), dp(16), dp(10));

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.addView(makeText("👑 شعار فاخر", 21, GOLD_LIGHT, true));
        titles.addView(makeText("استوديو الشعارات العربية الملكية", 11, TEXT_MUTED, false));
        row.addView(titles, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView proBtn = makeText("👑 اشتراك", 13, GOLD_LIGHT, true);
        proBtn.setPadding(dp(14), dp(8), dp(14), dp(8));
        proBtn.setBackground(roundRect(0xFF282010, GOLD, dp(1f), dp(22)));
        proBtn.setOnClickListener(v -> showSubscriptionDialog(null));
        row.addView(proBtn);

        bar.addView(row);

        View divider = new View(this);
        divider.setBackgroundColor(0x44D4AF37);
        bar.addView(divider, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(1)
        ));
        return bar;
    }

    private View buildHeroPreview() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER_HORIZONTAL);
        card.setPadding(dp(12), dp(12), dp(12), dp(12));
        card.setBackground(roundRect(BG_CARD, GOLD, dp(1.5f), dp(20)));

        FrameLayout stage = new FrameLayout(this);
        int stageSize = dp(250);
        heroLogoView = new LogoView(this);
        heroLogoView.setBackground(roundRect(0xFF070604, BORDER_SUBTLE, dp(1f), dp(16)));
        stage.addView(heroLogoView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
        ));

        heroBadgeView = makeText("", 11, FREE_TEXT, true);
        heroBadgeView.setPadding(dp(10), dp(4), dp(10), dp(4));
        heroBadgeView.setBackground(roundRect(FREE_BG, FREE_BORDER, dp(1f), dp(16)));
        FrameLayout.LayoutParams badgeLp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.TOP | Gravity.END
        );
        badgeLp.setMargins(dp(10), dp(10), dp(10), dp(10));
        stage.addView(heroBadgeView, badgeLp);

        card.addView(stage, new LinearLayout.LayoutParams(stageSize, stageSize));
        return card;
    }

    private View buildBottomSubscribeBar() {
        LinearLayout wrap = new LinearLayout(this);
        wrap.setOrientation(LinearLayout.VERTICAL);
        wrap.setBackgroundColor(BG_DARK);
        wrap.setPadding(dp(14), dp(8), dp(14), dp(12));

        Button btn = new Button(this);
        btn.setText("👑  اشترك لفتح جميع الشعارات الملكية");
        btn.setTextColor(BG_DARK);
        btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setAllCaps(false);

        GradientDrawable grad = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{GOLD_DEEP, GOLD_LIGHT, GOLD}
        );
        grad.setCornerRadius(dp(16));
        btn.setBackground(grad);
        btn.setOnClickListener(v -> showSubscriptionDialog(null));

        wrap.addView(btn, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(52)
        ));
        return wrap;
    }

    private void renderCategories() {
        categoriesRow.removeAllViews();
        for (int i = 0; i < CATEGORIES.length; i++) {
            final int idx = i;
            boolean isSel = (i == selectedCategory);
            TextView chip = makeText(CATEGORIES[i], 13, isSel ? BG_DARK : TEXT_IVORY, true);
            chip.setPadding(dp(16), dp(10), dp(16), dp(10));
            chip.setBackground(roundRect(
                    isSel ? GOLD : BG_CARD,
                    isSel ? GOLD_LIGHT : BORDER_SUBTLE,
                    dp(1.2f), dp(14)
            ));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            );
            lp.setMargins(dp(4), 0, dp(4), 0);
            chip.setOnClickListener(v -> {
                selectedCategory = idx;
                if (selectedTemplate >= 5) selectedTemplate = 0;
                renderCategories();
                renderTemplatesGrid();
                updateHeroPreview();
            });
            categoriesRow.addView(chip, lp);
        }
    }

    private void renderTemplatesGrid() {
        templatesGrid.removeAllViews();
        templatesHeaderView.setText("اختر قالب الشعار — " + CATEGORIES[selectedCategory]);

        int screenW = getResources().getDisplayMetrics().widthPixels;
        int cellW = (screenW - dp(28) - dp(24)) / 2;

        for (int i = 0; i < FRAME_NAMES.length; i++) {
            final int idx = i;
            final boolean isPro = i >= 5;
            final boolean isSelected = (i == selectedTemplate);

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(7), dp(7), dp(7), dp(9));
            card.setBackground(roundRect(
                    BG_CARD,
                    isSelected ? GOLD_LIGHT : (isPro ? 0x66D4AF37 : BORDER_SUBTLE),
                    dp(isSelected ? 2f : 1f),
                    dp(16)
            ));

            FrameLayout box = new FrameLayout(this);
            LogoView thumb = new LogoView(this);
            thumb.setParams(selectedCategory, idx, TEMPLATE_DEFAULT_PALETTE[idx], effectiveShopName(), true);
            box.addView(thumb, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            ));

            // Badge (مجاني or 👑)
            TextView badge = makeText(isPro ? "👑" : "مجاني", isPro ? 12 : 10,
                    isPro ? GOLD_LIGHT : FREE_TEXT, true);
            badge.setPadding(dp(8), dp(3), dp(8), dp(3));
            badge.setBackground(roundRect(
                    isPro ? 0xDD090806 : FREE_BG,
                    isPro ? GOLD : FREE_BORDER,
                    dp(1f), dp(14)
            ));
            FrameLayout.LayoutParams bLp = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP | Gravity.END
            );
            bLp.setMargins(dp(6), dp(6), dp(6), dp(6));
            box.addView(badge, bLp);

            // Number chip
            TextView num = makeText(String.valueOf(idx + 1), 10, GOLD_LIGHT, true);
            num.setPadding(dp(7), dp(2), dp(7), dp(2));
            num.setBackground(roundRect(0xBB090806, BORDER_SUBTLE, dp(0.5f), dp(12)));
            FrameLayout.LayoutParams nLp = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP | Gravity.START
            );
            nLp.setMargins(dp(6), dp(6), dp(6), dp(6));
            box.addView(num, nLp);

            int thumbSize = cellW - dp(14);
            card.addView(box, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, thumbSize
            ));

            TextView title = makeText(
                    isPro ? (FRAME_NAMES[idx] + " 👑") : FRAME_NAMES[idx],
                    12, isSelected ? GOLD_LIGHT : TEXT_IVORY, true
            );
            title.setGravity(Gravity.CENTER);
            title.setPadding(dp(2), dp(6), dp(2), 0);
            card.addView(title, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ));

            card.setOnClickListener(v -> {
                if (isPro) {
                    showSubscriptionDialog(FRAME_NAMES[idx]);
                } else {
                    selectedTemplate = idx;
                    renderTemplatesGrid();
                    updateHeroPreview();
                }
            });

            GridLayout.LayoutParams gLp = new GridLayout.LayoutParams();
            gLp.width = cellW;
            gLp.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            gLp.setMargins(dp(5), dp(5), dp(5), dp(5));
            templatesGrid.addView(card, gLp);
        }
    }

    private void updateHeroPreview() {
        heroLogoView.setParams(
                selectedCategory,
                selectedTemplate,
                TEMPLATE_DEFAULT_PALETTE[selectedTemplate],
                effectiveShopName(),
                false
        );
        heroBadgeView.setText(FRAME_NAMES[selectedTemplate] + " • مجاني");
    }

    private void refreshLogos() {
        updateHeroPreview();
        int count = templatesGrid.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = templatesGrid.getChildAt(i);
            if (child instanceof LinearLayout) {
                View first = ((LinearLayout) child).getChildAt(0);
                if (first instanceof FrameLayout) {
                    View lv = ((FrameLayout) first).getChildAt(0);
                    if (lv instanceof LogoView) {
                        ((LogoView) lv).setParams(
                                selectedCategory, i, TEMPLATE_DEFAULT_PALETTE[i], effectiveShopName(), true
                        );
                    }
                }
            }
        }
    }

    private String effectiveShopName() {
        String trimmed = currentShopName == null ? "" : currentShopName.trim();
        return trimmed.isEmpty() ? DEFAULT_NAMES[selectedCategory] : trimmed;
    }

    private void showSubscriptionDialog(String lockedTemplateName) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER_HORIZONTAL);
        box.setPadding(dp(20), dp(20), dp(20), dp(20));
        box.setBackground(roundRect(0xFF14110C, GOLD, dp(1.6f), dp(22)));
        box.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView title = makeText("👑 باقات الاشتراك الملكي", 20, GOLD_LIGHT, true);
        title.setGravity(Gravity.CENTER);
        box.addView(title);

        box.addView(spacer(6));
        String subMsg = lockedTemplateName != null
                ? ("قالب «" + lockedTemplateName + "» ضمن الباقة الملكية.\nافتح 120 قالباً حصرياً في جميع الأقسام:")
                : "افتح 120 قالباً ملكياً حصرياً في جميع الأقسام الـ 12:";
        TextView sub = makeText(subMsg, 13, TEXT_MUTED, false);
        sub.setGravity(Gravity.CENTER);
        box.addView(sub);

        box.addView(spacer(14));
        TextView label = makeText("اختر الباقة والعملة:", 13, TEXT_IVORY, true);
        LinearLayout.LayoutParams lLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        );
        label.setPadding(dp(2), 0, dp(2), dp(6));
        box.addView(label, lLp);

        final String[] plans = {
                "الاشتراك 2000 عملة صنعاء",
                "الاشتراك 4000 عملة عدن"
        };
        final String[] selectedPlan = {plans[0]};

        Spinner spinner = new Spinner(this);
        spinner.setBackground(roundRect(BG_ELEVATED, GOLD, dp(1.3f), dp(14)));
        spinner.setPadding(dp(12), dp(10), dp(12), dp(10));
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this, android.R.lay
