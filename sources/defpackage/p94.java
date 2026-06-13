package defpackage;

import com.google.android.gms.measurement.internal.zzd;

/* JADX INFO: loaded from: classes2.dex */
public final class p94 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ zzd b;

    public p94(zzd zzdVar, long j) {
        this.b = zzdVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c(this.a);
    }
}
