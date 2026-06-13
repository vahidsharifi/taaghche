package defpackage;

import com.google.android.gms.measurement.internal.zzgk;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class uh4 implements Callable<List<mo4>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzgk d;

    public uh4(zzgk zzgkVar, String str, String str2, String str3) {
        this.d = zzgkVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ List<mo4> call() {
        this.d.a.a();
        return this.d.a.zzi().F(this.a, this.b, this.c);
    }
}
