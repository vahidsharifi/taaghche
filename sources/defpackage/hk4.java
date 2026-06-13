package defpackage;

import com.google.android.gms.measurement.internal.zzhv;

/* JADX INFO: loaded from: classes2.dex */
public final class hk4 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;
    public final /* synthetic */ zzhv e;

    public hk4(zzhv zzhvVar, String str, String str2, Object obj, long j) {
        this.e = zzhvVar;
        this.a = str;
        this.b = str2;
        this.c = obj;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.k(this.a, this.b, this.c, this.d);
    }
}
