package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.c;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (b2.e == null) {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(c.i);
            long j = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j2 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            y83 y83Var = null;
            y83Var = null;
            y83Var = null;
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j != 0 && j2 != 0 && string != null) {
                y83 y83Var2 = new y83(Long.valueOf(j), Long.valueOf(j2));
                y83Var2.c = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
                at3.d();
                SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(c.i);
                y83Var2.e = defaultSharedPreferences2.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage") ? new id3(defaultSharedPreferences2.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences2.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false)) : null;
                y83Var2.d = Long.valueOf(System.currentTimeMillis());
                y83Var2.f = UUID.fromString(string);
                y83Var = y83Var2;
            }
            b2.e = y83Var;
        }
    }
}
