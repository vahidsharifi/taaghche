package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzfp;
import java.lang.Thread;

/* JADX INFO: loaded from: classes2.dex */
public final class eh4 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ zzfp b;

    public eh4(zzfp zzfpVar, String str) {
        this.b = zzfpVar;
        Preconditions.checkNotNull(str);
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.a.zzay().zzd().zzb(this.a, th);
    }
}
