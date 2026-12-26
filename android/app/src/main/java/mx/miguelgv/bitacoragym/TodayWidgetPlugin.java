package mx.miguelgv.bitacoragym;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Recibe de la app los números de hoy y refresca el widget de la pantalla de inicio. */
@CapacitorPlugin(name = "TodayWidget")
public class TodayWidgetPlugin extends Plugin {
    @PluginMethod
    public void update(PluginCall call) {
        JSObject d = call.getData();
        getContext().getSharedPreferences(TodayWidget.PREFS, android.content.Context.MODE_PRIVATE).edit()
            .putString("date", d.optString("date", ""))
            .putInt("kcal", (int) Math.round(d.optDouble("kcal", 0)))
            .putInt("goal", (int) Math.round(d.optDouble("goal", 0)))
            .putInt("prot", (int) Math.round(d.optDouble("prot", 0)))
            .putInt("pGoal", (int) Math.round(d.optDouble("pGoal", 0)))
            .putBoolean("free", d.optBoolean("free", false))
            .putString("tag", d.optString("tag", ""))
            .apply();
        TodayWidget.updateAll(getContext());
        call.resolve();
    }
}
