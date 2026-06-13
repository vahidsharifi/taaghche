package defpackage;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.gms.measurement.internal.zzji;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class en4 implements Runnable {
    public final /* synthetic */ zzji a;

    public en4(zzji zzjiVar) {
        this.a = zzjiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVar = this.a.c;
        Context contextZzau = zzjjVar.a.zzau();
        this.a.c.a.zzaw();
        zzjj.l(zzjjVar, new ComponentName(contextZzau, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
