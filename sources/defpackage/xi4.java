package defpackage;

import com.google.android.gms.measurement.internal.zzgk;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class xi4 implements Callable<List<mo4>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ zzgk b;

    public xi4(zzgk zzgkVar, String str) {
        this.b = zzgkVar;
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ List<mo4> call() {
        this.b.a.a();
        return this.b.a.zzi().E(this.a);
    }
}
