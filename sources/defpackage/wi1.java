package defpackage;

import com.facebook.c;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class wi1 {

    public interface a {
    }

    public static void a() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        c.i.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
