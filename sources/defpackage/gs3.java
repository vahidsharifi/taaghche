package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.RestrictTo;
import com.facebook.c;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class gs3 {
    public static SharedPreferences a;
    public static AtomicBoolean b = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> d = new ConcurrentHashMap<>();

    public static synchronized void a() {
        if (b.get()) {
            return;
        }
        HashSet<uv1> hashSet = c.a;
        at3.d();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(c.i);
        a = defaultSharedPreferences;
        String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
        String string2 = a.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
        c.putAll(us3.a(string));
        d.putAll(us3.a(string2));
        b.set(true);
    }
}
