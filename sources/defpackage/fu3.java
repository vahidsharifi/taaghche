package defpackage;

import android.app.Activity;
import android.view.View;
import com.facebook.c;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.iu3;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class fu3 extends TimerTask {
    public final /* synthetic */ iu3 a;

    public fu3(iu3 iu3Var) {
        this.a = iu3Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            Activity activity = this.a.b.get();
            if (activity == null) {
                return;
            }
            String simpleName = activity.getClass().getSimpleName();
            View rootView = activity.getWindow().getDecorView().getRootView();
            if (v40.f.booleanValue()) {
                FutureTask futureTask = new FutureTask(new iu3.b(rootView));
                this.a.a.post(futureTask);
                String str = "";
                try {
                    str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                } catch (Exception unused) {
                    int i = iu3.e;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("screenname", simpleName);
                    jSONObject.put("screenshot", str);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(du3.c(rootView));
                    jSONObject.put(Promotion.ACTION_VIEW, jSONArray);
                } catch (JSONException unused2) {
                    int i2 = iu3.e;
                }
                String string = jSONObject.toString();
                iu3 iu3Var = this.a;
                iu3Var.getClass();
                c.b().execute(new hu3(iu3Var, string));
            }
        } catch (Exception unused3) {
            int i3 = iu3.e;
        }
    }
}
