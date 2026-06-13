package defpackage;

import com.google.android.gms.measurement.internal.zzhv;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class jk4 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ zzhv b;

    public jk4(zzhv zzhvVar, long j) {
        this.b = zzhvVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f(this.a, true);
        this.b.a.zzt().zzu(new AtomicReference<>());
    }
}
