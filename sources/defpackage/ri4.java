package defpackage;

import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzgk;

/* JADX INFO: loaded from: classes2.dex */
public final class ri4 implements Runnable {
    public final /* synthetic */ zzat a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zzgk c;

    public ri4(zzgk zzgkVar, zzat zzatVar, String str) {
        this.c = zzgkVar;
        this.a = zzatVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.a();
        this.c.a.e(this.a, this.b);
    }
}
