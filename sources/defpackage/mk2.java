package defpackage;

import android.content.SharedPreferences;
import com.facebook.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class mk2 {
    public static SharedPreferences b;
    public static final Map<String, String> a = new HashMap();
    public static final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static void a(String str, String str2) {
        AtomicBoolean atomicBoolean = c;
        if (!atomicBoolean.get() && !atomicBoolean.get()) {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            SharedPreferences sharedPreferences = c.i.getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            b = sharedPreferences;
            a.putAll(us3.a(sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "")));
            atomicBoolean.set(true);
        }
        Map<String, String> map = a;
        map.put(str, str2);
        b.edit().putString("SUGGESTED_EVENTS_HISTORY", us3.s(map)).apply();
    }
}
