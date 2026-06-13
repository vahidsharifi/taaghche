package defpackage;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@WorkerThread
public final class nf4 implements Runnable {
    public final if4 a;
    public final int b;
    public final Throwable c;
    public final byte[] d;
    public final String e;
    public final Map<String, List<String>> f;

    public /* synthetic */ nf4(String str, if4 if4Var, int i, Throwable th, byte[] bArr, Map map) {
        Preconditions.checkNotNull(if4Var);
        this.a = if4Var;
        this.b = i;
        this.c = th;
        this.d = bArr;
        this.e = str;
        this.f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.e, this.b, this.c, this.d, this.f);
    }
}
