package defpackage;

import android.content.Context;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.appset.zzl;

/* JADX INFO: loaded from: classes2.dex */
public final class sm4 implements Runnable {
    public final /* synthetic */ zzl a;

    @Override // java.lang.Runnable
    public final void run() {
        long jA = this.a.a();
        if (jA == -1 || DefaultClock.getInstance().currentTimeMillis() <= jA) {
            return;
        }
        Context context = this.a.a;
        if (!context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id").commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            if (strValueOf.length() != 0) {
                "Failed to clear app set ID generated for App ".concat(strValueOf);
            }
        }
        if (context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
            return;
        }
        String strValueOf2 = String.valueOf(context.getPackageName());
        if (strValueOf2.length() != 0) {
            "Failed to clear app set ID last used time for App ".concat(strValueOf2);
        }
    }
}
