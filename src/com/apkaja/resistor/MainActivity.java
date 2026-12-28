package com.apkaja.resistor;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Kalkulator Resistor - APK Aja (com.apkaja.resistor)
 * Kode warna 4/5 gelang, kode SMD (3/4 digit, notasi R), seri-paralel, dan resistor LED (E12).
 * Offline, tanpa iklan, tanpa izin.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0B1B14;
    private static final int CARD = 0xFF14291F;
    private static final int ACCENT = 0xFF2ECC71;
    private static final int GOLD = 0xFFE9C46A;
    private static final int TEXT = 0xFFF2F7F4;
    private static final int MUTED = 0xFF8FA79C;
    private static final int DARK = 0xFF06231A;

    private static final String[] WARNA = {"Hitam", "Coklat", "Merah", "Oranye", "Kuning", "Hijau", "Biru", "Ungu", "Abu-abu", "Putih"};
    private static final String[] PENGALI = {"Hitam (x1)", "Coklat (x10)", "Merah (x100)", "Oranye (x1.000)", "Kuning (x10.000)",
            "Hijau (x100.000)", "Biru (x1.000.000)", "Emas (x0,1)", "Perak (x0,01)"};
    private static final double[] PENGALI_V = {1, 10, 100, 1000, 10000, 100000, 1000000, 0.1, 0.01};
    private static final String[] TOLERANSI = {"Coklat (\u00b11%)", "Merah (\u00b12%)", "Hijau (\u00b10,5%)", "Biru (\u00b10,25%)",
            "Ungu (\u00b10,1%)", "Abu-abu (\u00b10,05%)", "Emas (\u00b15%)", "Perak (\u00b110%)"};
    private static final double[] TOLERANSI_V = {1, 2, 0.5, 0.25, 0.1, 0.05, 5, 10};

    private RadioGroup rgBand;
    private RadioButton rb4, rb5;
    private Spinner sp1, sp2, sp3, sp4, spTol;
    private LinearLayout row3;
    private EditText inSmd, inR1, inR2, inVs, inVf, inIl;
    private TextView tvDetail;

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint, String value) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF6B8579);
        e.setTextSize(16);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0D211A, 0x332ECC71, 12));
        e.setPadding(dp(10), dp(8), dp(10), dp(8));
        e.setLayoutParams(new LinearLayout.LayoutParams(0, dp(46), 1));
        return e;
    }

    private EditText txt(String hint, String value) {
        EditText e = num(hint, value);
        e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        return e;
    }

    private Spinner spinner(String[] items) {
        Spinner sp = new Spinner(this);
        ArrayAdapter<String> ad = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, items) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView t = (TextView) super.getView(position, convertView, parent);
                t.setTextColor(TEXT);
                t.setTextSize(14);
                t.setPadding(dp(8), dp(8), dp(8), dp(8));
                return t;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                TextView t = (TextView) super.getDropDownView(position, convertView, parent);
                t.setTextColor(TEXT);
                t.setBackgroundColor(0xFF14291F);
                t.setTextSize(15);
                t.setPadding(dp(12), dp(10), dp(12), dp(10));
                return t;
            }
        };
        sp.setAdapter(ad);
        sp.setBackground(round(0xFF0D211A, 0x332ECC71, 12));
        sp.setPadding(dp(4), 0, dp(4), 0);
        return sp;
    }

    private LinearLayout bandRow(String name, View field) {
        LinearLayout r = new LinearLayout(this);
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(6);
        r.setLayoutParams(lp);
        TextView t = label(name, MUTED, 13, false);
        r.addView(t, new LinearLayout.LayoutParams(dp(86), ViewGroup.LayoutParams.WRAP_CONTENT));
        r.addView(field, new LinearLayout.LayoutParams(0, dp(46), 1));
        return r;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Kalkulator Resistor", GOLD, 23, true));
        root.addView(label("Gelang warna \u2022 SMD \u2022 seri-paralel \u2022 LED \u2014 offline, tanpa iklan, tanpa izin", MUTED, 12, false));

        // ---- color bands ----
        LinearLayout c1 = new LinearLayout(this);
        c1.setOrientation(LinearLayout.VERTICAL);
        c1.setBackground(round(CARD, 0, 20));
        c1.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams c1lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        c1lp.topMargin = dp(16);
        root.addView(c1, c1lp);
        c1.addView(label("1. Kode warna resistor", TEXT, 15, true));

        rgBand = new RadioGroup(this);
        rgBand.setOrientation(RadioGroup.HORIZONTAL);
        rb4 = new RadioButton(this);
        rb4.setText("4 gelang");
        rb4.setTextColor(TEXT);
        rb4.setButtonTintList(android.content.res.ColorStateList.valueOf(ACCENT));
        rb5 = new RadioButton(this);
        rb5.setText("5 gelang");
        rb5.setTextColor(TEXT);
        rb5.setButtonTintList(android.content.res.ColorStateList.valueOf(ACCENT));
        rgBand.addView(rb4);
        rgBand.addView(rb5);
        rb4.setChecked(true);
        c1.addView(rgBand);

        sp1 = spinner(WARNA);
        sp2 = spinner(WARNA);
        sp3 = spinner(WARNA);
        sp4 = spinner(PENGALI);
        spTol = spinner(TOLERANSI);
        row3 = bandRow("Gelang 3", sp3);
        c1.addView(bandRow("Gelang 1", sp1));
        c1.addView(bandRow("Gelang 2", sp2));
        c1.addView(row3);
        c1.addView(bandRow("Pengali", sp4));
        c1.addView(bandRow("Toleransi", spTol));

        rgBand.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup group, int id) {
                row3.setVisibility(id == rb5.getId() ? View.VISIBLE : View.GONE);
            }
        });
        row3.setVisibility(View.GONE);

        // ---- SMD ----
        LinearLayout c2 = new LinearLayout(this);
        c2.setOrientation(LinearLayout.VERTICAL);
        c2.setBackground(round(CARD, 0, 20));
        c2.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams c2lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        c2lp.topMargin = dp(12);
        root.addView(c2, c2lp);
        c2.addView(label("2. Kode SMD", TEXT, 15, true));
        c2.addView(label("Contoh: 103 = 10 k\u03a9, 4702 = 47 k\u03a9, 4R7 = 4,7 \u03a9", MUTED, 12, false));
        LinearLayout rSmd = new LinearLayout(this);
        LinearLayout.LayoutParams rslp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rslp.topMargin = dp(6);
        c2.addView(rSmd, rslp);
        inSmd = txt("103", "");
        rSmd.addView(inSmd);

        // ---- seri paralel ----
        LinearLayout c3 = new LinearLayout(this);
        c3.setOrientation(LinearLayout.VERTICAL);
        c3.setBackground(round(CARD, 0, 20));
        c3.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams c3lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        c3lp.topMargin = dp(12);
        root.addView(c3, c3lp);
        c3.addView(label("3. Seri & paralel (ohm)", TEXT, 15, true));
        LinearLayout rSp = new LinearLayout(this);
        rSp.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rsplp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rsplp.topMargin = dp(6);
        c3.addView(rSp, rsplp);
        inR1 = num("R1: 1000", "");
        inR2 = num("R2: 2200", "");
        rSp.addView(inR1);
        View spc = new View(this);
        rSp.addView(spc, new LinearLayout.LayoutParams(dp(8), 1));
        rSp.addView(inR2);

        // ---- LED ----
        LinearLayout c4 = new LinearLayout(this);
        c4.setOrientation(LinearLayout.VERTICAL);
        c4.setBackground(round(CARD, 0, 20));
        c4.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams c4lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        c4lp.topMargin = dp(12);
        root.addView(c4, c4lp);
        c4.addView(label("4. Resistor untuk LED", TEXT, 15, true));
        c4.addView(label("Tegangan sumber (V), tegangan LED (V), arus LED (mA)", MUTED, 12, false));
        LinearLayout rLed = new LinearLayout(this);
        rLed.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rllp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rllp.topMargin = dp(6);
        c4.addView(rLed, rllp);
        inVs = num("5", "");
        inVf = num("2", "");
        inIl = num("15", "");
        rLed.addView(inVs);
        rLed.addView(new View(this), new LinearLayout.LayoutParams(dp(6), 1));
        rLed.addView(inVf);
        rLed.addView(new View(this), new LinearLayout.LayoutParams(dp(6), 1));
        rLed.addView(inIl);

        TextView btn = label("Hitung", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(16);
        root.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { hitung(); }
        });

        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF0D211A, 0x552ECC71, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(14);
        root.addView(res, rlp);
        res.addView(label("Hasil", GOLD, 12, true));
        tvDetail = label("Atur warna gelang / isi kode lalu tekan Hitung.", MUTED, 14, false);
        tvDetail.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(6);
        res.addView(tvDetail, dlp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56706A, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        // keep spinner reference used
        sp3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) { }
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        setContentView(sv);
        hitung();
    }

    private String fmt(double v) {
        DecimalFormat df = new DecimalFormat("0.###", new DecimalFormatSymbols(new Locale("in", "ID")));
        return df.format(v);
    }

    private String ohm(double v) {
        if (v >= 1e6) return fmt(v / 1e6) + " M\u03a9";
        if (v >= 1e3) return fmt(v / 1e3) + " k\u03a9";
        return fmt(v) + " \u03a9";
    }

    private double numOr(String s, double dflt) {
        if (s == null) return dflt;
        s = s.trim().replace(',', '.');
        if (s.isEmpty()) return dflt;
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return -1;
        }
    }

    private double smd(String s) {
        s = s.trim().toUpperCase(Locale.US);
        if (s.isEmpty()) return -1;
        if (s.indexOf('R') >= 0) {
            if (s.indexOf('R') != s.lastIndexOf('R')) return -1;
            s = s.replace('R', '.');
            try {
                return Double.parseDouble(s.charAt(0) == '.' ? "0" + s : s);
            } catch (Exception e) {
                return -1;
            }
        }
        for (int i = 0; i < s.length(); i++) if (!Character.isDigit(s.charAt(i))) return -1;
        if (s.length() == 3) {
            int base = Integer.parseInt(s.substring(0, 2));
            int mul = s.charAt(2) - '0';
            return base * Math.pow(10, mul);
        }
        if (s.length() == 4) {
            int base = Integer.parseInt(s.substring(0, 3));
            int mul = s.charAt(3) - '0';
            return base * Math.pow(10, mul);
        }
        return -1;
    }

    private double e12(double r) {
        double[] seri = {10, 12, 15, 18, 22, 27, 33, 39, 47, 56, 68, 82};
        double decade = Math.pow(10, Math.floor(Math.log10(r)));
        for (double s : seri) {
            double val = s * decade;
            if (val + 1e-9 >= r) return val;
        }
        return 10 * decade * 10; // 100 x decade (seri 10 dekade berikutnya)
    }

    private void hitung() {
        StringBuilder sb = new StringBuilder();

        // 1) gelang warna
        int d1 = sp1.getSelectedItemPosition();
        int d2 = sp2.getSelectedItemPosition();
        int d3 = sp3.getSelectedItemPosition();
        int mul = sp4.getSelectedItemPosition();
        int tol = spTol.getSelectedItemPosition();
        boolean lima = rb5.isChecked();
        double nilai;
        if (lima) {
            nilai = (d1 * 100 + d2 * 10 + d3) * PENGALI_V[mul];
        } else {
            nilai = (d1 * 10 + d2) * PENGALI_V[mul];
        }
        double t = TOLERANSI_V[tol];
        sb.append("Kode warna (").append(lima ? "5" : "4").append(" gelang): ")
                .append(ohm(nilai)).append(" \u00b1").append(fmt(t)).append("%\n");
        sb.append("  Rentang: ").append(ohm(nilai * (1 - t / 100))).append(" \u2013 ").append(ohm(nilai * (1 + t / 100))).append("\n");
        if (!lima && tol == 6) {
            sb.append("  Catatan: gelang emas/perak umumnya hanya untuk pengali atau toleransi \u2014 pastikan urutan gelangnya.\n");
        }

        // 2) SMD
        String sSmd = inSmd.getText().toString();
        if (sSmd.trim().length() > 0) {
            double v = smd(sSmd);
            if (v < 0) sb.append("Kode SMD tidak valid (pakai 3 digit, 4 digit, atau notasi R seperti 4R7).\n");
            else sb.append("SMD ").append(sSmd.trim().toUpperCase(Locale.US)).append(": ").append(ohm(v)).append("\n");
        }

        // 3) seri paralel
        double r1 = numOr(inR1.getText().toString(), -1);
        double r2 = numOr(inR2.getText().toString(), -1);
        if (r1 > 0 && r2 > 0) {
            sb.append("Seri R1+R2: ").append(ohm(r1 + r2)).append("\n");
            sb.append("Paralel R1||R2: ").append(ohm(r1 * r2 / (r1 + r2))).append("\n");
        } else if ((r1 >= 0 && inR1.getText().length() > 0) || (r2 >= 0 && inR2.getText().length() > 0)) {
            if (r1 <= 0 || r2 <= 0) sb.append("Seri/paralel: isi kedua nilai R1 dan R2 (keduanya > 0).\n");
        }

        // 4) LED
        double vs = numOr(inVs.getText().toString(), -1);
        double vf = numOr(inVf.getText().toString(), -1);
        double il = numOr(inIl.getText().toString(), -1);
        if (vs > 0 && vf >= 0 && il > 0) {
            if (vs <= vf) {
                sb.append("LED: tegangan sumber harus lebih besar dari tegangan LED (Vf).\n");
            } else {
                double r = (vs - vf) / (il / 1000.0);
                double std = e12(r);
                sb.append("Resistor LED: R = (Vs \u2212 Vf) / I = ").append(ohm(r)).append("\n");
                sb.append("  Nilai standar E12 terdekat (\u2265 R): ").append(ohm(std)).append("\n");
            }
        }

        tvDetail.setText(sb.toString().trim());
    }
}