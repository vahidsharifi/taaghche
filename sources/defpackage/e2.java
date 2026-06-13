package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.facebook.c;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b2.d.get() <= 0) {
                z83.b(e2.this.b, b2.e, b2.g);
                HashSet<uv1> hashSet = c.a;
                at3.d();
                SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(c.i).edit();
                editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
                editorEdit.apply();
                at3.d();
                SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(c.i).edit();
                editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                editorEdit2.apply();
                b2.e = null;
            }
            synchronized (b2.c) {
                b2.b = null;
            }
        }
    }

    public e2(long j, String str) {
        this.a = j;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (b2.e == null) {
            b2.e = new y83(Long.valueOf(this.a), null);
        }
        b2.e.b = Long.valueOf(this.a);
        if (b2.d.get() <= 0) {
            a aVar = new a();
            synchronized (b2.c) {
                ScheduledExecutorService scheduledExecutorService = b2.a;
                HashSet<uv1> hashSet = c.a;
                at3.d();
                b2.b = scheduledExecutorService.schedule(aVar, vx0.b(c.c) == null ? 60 : r4.b, TimeUnit.SECONDS);
            }
        }
        long j = b2.h;
        long j2 = j > 0 ? (this.a - j) / 1000 : 0L;
        String str = this.b;
        pj1 pj1Var = fh.a;
        HashSet<uv1> hashSet2 = c.a;
        at3.d();
        Context context = c.i;
        at3.d();
        String str2 = c.c;
        at3.b(context, "context");
        ux0 ux0VarF = vx0.f(str2, false);
        if (ux0VarF != null && ux0VarF.d && j2 > 0) {
            xb xbVar = new xb(context, (String) null);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_aa_time_spent_view_name", str);
            double d = j2;
            if (c.a()) {
                xbVar.e("fb_aa_time_spent_on_view", Double.valueOf(d), bundle, false, b2.b());
            }
        }
        b2.e.a();
    }
}
