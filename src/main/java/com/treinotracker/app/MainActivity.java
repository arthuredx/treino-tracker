package com.treinotracker.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Typeface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(16,20,16), CARD = Color.rgb(29,35,29);
    private final int TEXT = Color.rgb(239,244,235), MUTED = Color.rgb(166,178,160);
    private final int ACCENT = Color.rgb(163,230,53);
    private final String[] GROUPS = {"Peito", "Perna", "Costas"};
    private LinearLayout root, historyBox;
    private JSONArray sessions = new JSONArray();
    private android.content.SharedPreferences prefs;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        prefs = getSharedPreferences("tracker", MODE_PRIVATE);
        load();
        render();
    }

    private void load() {
        try { sessions = new JSONArray(prefs.getString("sessions", "[]")); }
        catch (Exception e) { sessions = new JSONArray(); }
    }
    private void save() { prefs.edit().putString("sessions", sessions.toString()).apply(); }

    private void render() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(22), dp(20), dp(28));
        root.setBackgroundColor(BG);
        scroll.addView(root);
        setContentView(scroll);

        TextView brand = text("TREINO TRACKER", 13, ACCENT, true);
        brand.setLetterSpacing(.12f);
        root.addView(brand);
        TextView title = text("Seu treino.\nNo seu ritmo.", 30, TEXT, true);
        LinearLayout.LayoutParams tp = params(-1, -2); tp.topMargin = dp(8);
        root.addView(title, tp);
        TextView subtitle = text("Registre o que você realmente treinou. Faltou? É só continuar quando voltar.", 14, MUTED, false);
        LinearLayout.LayoutParams sp = params(-1, -2); sp.topMargin = dp(8);
        root.addView(subtitle, sp);

        int next = sessions.length() % 3;
        LinearLayout suggestion = card();
        LinearLayout.LayoutParams cp = params(-1, -2); cp.topMargin = dp(22);
        root.addView(suggestion, cp);
        suggestion.addView(text("PRÓXIMO SUGERIDO", 11, MUTED, true));
        TextView nextName = text(GROUPS[next], 25, ACCENT, true);
        LinearLayout.LayoutParams np = params(-1, -2); np.topMargin = dp(5);
        suggestion.addView(nextName, np);
        TextView nextInfo = text("A sequência só avança quando você registra um treino.", 12, MUTED, false);
        LinearLayout.LayoutParams nip = params(-1, -2); nip.topMargin = dp(5);
        suggestion.addView(nextInfo, nip);

        section("REGISTRAR TREINO");
        for (String g : GROUPS) {
            Button btn = new Button(this);
            btn.setAllCaps(false);
            btn.setText("＋  Treinei " + g);
            btn.setTextColor(BG);
            btn.setTextSize(15);
            btn.setTypeface(null, Typeface.BOLD);
            btn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(ACCENT));
            LinearLayout.LayoutParams bp = params(-1, dp(54)); bp.topMargin = dp(9);
            root.addView(btn, bp);
            btn.setOnClickListener(v -> addSession(g));
        }

        section("RESUMO");
        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams stp = params(-1, -2); stp.topMargin = dp(8);
        root.addView(stats, stp);
        for (String g : GROUPS) {
            LinearLayout box = card();
            LinearLayout.LayoutParams bxp = new LinearLayout.LayoutParams(0, dp(86), 1);
            bxp.setMargins(dp(3), 0, dp(3), 0);
            stats.addView(box, bxp);
            box.setPadding(dp(10), dp(12), dp(8), dp(8));
            box.addView(text(String.valueOf(countGroup(g)), 24, ACCENT, true));
            box.addView(text(g, 12, MUTED, false));
        }

        section("HISTÓRICO");
        historyBox = new LinearLayout(this);
        historyBox.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams hp = params(-1, -2); hp.topMargin = dp(8);
        root.addView(historyBox, hp);
        renderHistory();
        TextView foot = text("Seus registros ficam salvos somente neste aparelho.", 11, MUTED, false);
        LinearLayout.LayoutParams fp = params(-1, -2); fp.topMargin = dp(20);
        root.addView(foot, fp);
    }

    private void section(String s) {
        TextView t = text(s, 12, MUTED, true);
        LinearLayout.LayoutParams p = params(-1, -2); p.topMargin = dp(24);
        root.addView(t, p);
    }

    private void addSession(String group) {
        try {
            JSONObject o = new JSONObject();
            o.put("group", group);
            o.put("date", new SimpleDateFormat("dd/MM/yyyy • HH:mm", Locale.getDefault()).format(new Date()));
            o.put("stamp", System.currentTimeMillis());
            sessions.put(o);
            save();
            render();
            Toast.makeText(this, group + " registrado!", Toast.LENGTH_SHORT).show();
        } catch (Exception ignored) {}
    }

    private int countGroup(String g) {
        int n = 0;
        for (int i=0; i<sessions.length(); i++)
            if (g.equals(sessions.optJSONObject(i).optString("group"))) n++;
        return n;
    }

    private void renderHistory() {
        historyBox.removeAllViews();
        if (sessions.length() == 0) {
            LinearLayout empty = card();
            historyBox.addView(empty);
            empty.addView(text("Nenhum treino registrado ainda.", 14, MUTED, false));
            return;
        }
        for (int i=sessions.length()-1; i>=0; i--) {
            final int index = i;
            JSONObject o = sessions.optJSONObject(i);
            LinearLayout row = card();
            LinearLayout.LayoutParams rp = params(-1, -2); rp.topMargin = dp(7);
            historyBox.addView(row, rp);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout info = new LinearLayout(this);
            info.setOrientation(LinearLayout.VERTICAL);
            row.addView(info, new LinearLayout.LayoutParams(0, -2, 1));
            info.addView(text(o.optString("group"), 17, TEXT, true));
            info.addView(text(o.optString("date"), 12, MUTED, false));
            TextView del = text("✕", 18, MUTED, true);
            del.setPadding(dp(15), dp(8), dp(4), dp(8));
            row.addView(del);
            del.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Excluir registro?")
                .setMessage("Este treino será removido do histórico.")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Excluir", (d,w) -> {
                    JSONArray updated = new JSONArray();
                    for (int j=0; j<sessions.length(); j++) if (j != index) updated.put(sessions.opt(j));
                    sessions = updated; save(); render();
                }).show());
        }
    }

    private LinearLayout card() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(16), dp(15), dp(16), dp(15));
        l.setBackground(round(CARD, 18));
        return l;
    }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private android.graphics.drawable.GradientDrawable round(int color, int radius) {
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private LinearLayout.LayoutParams params(int w, int h) { return new LinearLayout.LayoutParams(w, h); }
    private int dp(int x) { return (int)(x * getResources().getDisplayMetrics().density + .5f); }
}
