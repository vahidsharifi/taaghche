package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzic;
import com.google.android.gms.measurement.internal.zzij;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes2.dex */
public final class ql4 implements Runnable {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ zzic b;
    public final /* synthetic */ zzic c;
    public final /* synthetic */ long d;
    public final /* synthetic */ zzij e;

    public ql4(zzij zzijVar, Bundle bundle, zzic zzicVar, zzic zzicVar2, long j) {
        this.e = zzijVar;
        this.a = bundle;
        this.b = zzicVar;
        this.c = zzicVar2;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzij zzijVar = this.e;
        Bundle bundle = this.a;
        zzic zzicVar = this.b;
        zzic zzicVar2 = this.c;
        long j = this.d;
        bundle.remove(FirebaseAnalytics.Param.SCREEN_NAME);
        bundle.remove(FirebaseAnalytics.Param.SCREEN_CLASS);
        zzijVar.d(zzicVar, zzicVar2, j, true, zzijVar.a.zzv().T(null, FirebaseAnalytics.Event.SCREEN_VIEW, bundle, null, false));
    }
}
