package defpackage;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbv;

/* JADX INFO: loaded from: classes.dex */
public final class ft4 extends zzbs {
    public boolean a;
    public int b;
    public long c;
    public boolean d;
    public long e;
    public final /* synthetic */ Tracker f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft4(Tracker tracker, zzbv zzbvVar) {
        super(zzbvVar);
        this.f = tracker;
        this.c = -1L;
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashSet, java.util.Set<ft4>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashSet, java.util.Set<ft4>] */
    public final void zzg() {
        if (this.c < 0 && !this.a) {
            GoogleAnalytics googleAnalyticsZzp = zzp();
            googleAnalyticsZzp.g.remove(this.f.e);
            return;
        }
        GoogleAnalytics googleAnalyticsZzp2 = zzp();
        googleAnalyticsZzp2.g.add(this.f.e);
        Context contextZza = googleAnalyticsZzp2.d.zza();
        if (contextZza instanceof Application) {
            googleAnalyticsZzp2.enableAutoActivityReports((Application) contextZza);
        }
    }
}
