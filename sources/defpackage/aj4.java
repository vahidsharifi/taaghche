package defpackage;

import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzic;

/* JADX INFO: loaded from: classes2.dex */
public final class aj4 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ zzgk e;

    public aj4(zzgk zzgkVar, String str, String str2, String str3, long j) {
        this.e = zzgkVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.a;
        if (str == null) {
            this.e.a.l.zzs().zzy(this.b, null);
        } else {
            this.e.a.l.zzs().zzy(this.b, new zzic(this.c, str, this.d));
        }
    }
}
