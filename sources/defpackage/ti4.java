package defpackage;

import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzgk;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class ti4 implements Callable<byte[]> {
    public final /* synthetic */ zzgk a;

    public ti4(zzgk zzgkVar, zzat zzatVar, String str) {
        this.a = zzgkVar;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() {
        this.a.a.a();
        this.a.a.zzr().zzg();
        zzfs.c();
        throw null;
    }
}
