package defpackage;

import com.google.android.gms.measurement.internal.zzab;
import com.google.android.gms.measurement.internal.zzgk;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zh4 implements Callable<List<zzab>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzgk d;

    public zh4(zzgk zzgkVar, String str, String str2, String str3) {
        this.d = zzgkVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ List<zzab> call() {
        this.d.a.a();
        return this.d.a.zzi().C(this.a, this.b, this.c);
    }
}
