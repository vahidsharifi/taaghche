package defpackage;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class ub {
    public xb a;

    public ub(Context context) {
        this.a = new xb(context, (String) null);
    }

    public static String a(Context context) {
        if (xb.e == null) {
            synchronized (xb.d) {
                if (xb.e == null) {
                    String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                    xb.e = string;
                    if (string == null) {
                        xb.e = "XZ" + UUID.randomUUID().toString();
                        context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", xb.e).apply();
                    }
                }
            }
        }
        return xb.e;
    }

    public static ub b(Context context) {
        return new ub(context);
    }
}
