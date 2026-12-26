package mx.miguelgv.bitacoragym;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.RemoteViews;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Widget "Comida de hoy": kcal y proteína que te quedan. Los datos los manda la app (TodayWidgetPlugin). */
public class TodayWidget extends AppWidgetProvider {
    static final String PREFS = "today_widget";

    @Override
    public void onUpdate(Context ctx, AppWidgetManager mgr, int[] ids) {
        for (int id : ids) mgr.updateAppWidget(id, build(ctx));
    }

    static void updateAll(Context ctx) {
        AppWidgetManager mgr = AppWidgetManager.getInstance(ctx);
        int[] ids = mgr.getAppWidgetIds(new ComponentName(ctx, TodayWidget.class));
        if (ids == null || ids.length == 0) return;
        RemoteViews v = build(ctx);
        for (int id : ids) mgr.updateAppWidget(id, v);
    }

    static RemoteViews build(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        RemoteViews v = new RemoteViews(ctx.getPackageName(), R.layout.widget_today);
        NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("es", "MX"));

        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        boolean has = sp.contains("goal");
        boolean sameDay = today.equals(sp.getString("date", ""));
        int goal = sp.getInt("goal", 0), pGoal = sp.getInt("pGoal", 0);
        int kcal = sameDay ? sp.getInt("kcal", 0) : 0;
        int prot = sameDay ? sp.getInt("prot", 0) : 0;
        boolean free = sameDay && sp.getBoolean("free", false);
        String tag = sameDay ? sp.getString("tag", "") : "";

        v.setTextViewText(R.id.w_title, "HOY · " + new SimpleDateFormat("EEE d MMM", new Locale("es", "MX")).format(new Date()).toUpperCase(new Locale("es", "MX")));
        v.setTextViewText(R.id.w_tag, free ? "DÍA LIBRE" : tag);

        if (!has) {
            v.setTextViewText(R.id.w_kcal, "–");
            v.setTextViewText(R.id.w_kcal_lbl, "abre la app");
            v.setTextViewText(R.id.w_kcal_sub, "");
            v.setTextViewText(R.id.w_prot, "–");
        } else {
            int left = goal - kcal;
            boolean over = left < 0;
            v.setTextViewText(R.id.w_kcal, nf.format(Math.abs(left)));
            v.setTextViewText(R.id.w_kcal_lbl, over ? "kcal de más" : "kcal te quedan");
            v.setTextColor(R.id.w_kcal, over && !free ? 0xFFFF6B6B : 0xFFF1F1EE);
            v.setTextViewText(R.id.w_kcal_sub, nf.format(kcal) + " de " + nf.format(goal) + " kcal");
            v.setViewVisibility(R.id.w_kcal_bar, over ? View.GONE : View.VISIBLE);
            v.setViewVisibility(R.id.w_kcal_bar_over, over ? View.VISIBLE : View.GONE);
            v.setProgressBar(R.id.w_kcal_bar, 100, goal > 0 ? Math.min(100, Math.round(kcal * 100f / goal)) : 0, false);
            int pLeft = pGoal - prot;
            v.setTextViewText(R.id.w_prot, pLeft > 0 ? prot + " / " + pGoal + " g · faltan " + pLeft : prot + " / " + pGoal + " g ✓");
            v.setProgressBar(R.id.w_prot_bar, 100, pGoal > 0 ? Math.min(100, Math.round(prot * 100f / pGoal)) : 0, false);
        }

        Intent open = new Intent(ctx, MainActivity.class);
        open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        open.putExtra("openView", "food");
        PendingIntent pi = PendingIntent.getActivity(ctx, 41, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        v.setOnClickPendingIntent(R.id.w_root, pi);
        return v;
    }
}
