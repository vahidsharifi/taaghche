package defpackage;

import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzby;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v54 {
    public static volatile zzby d;
    public final hj4 a;
    public final r54 b;
    public volatile long c;

    public v54(hj4 hj4Var) {
        Preconditions.checkNotNull(hj4Var);
        this.a = hj4Var;
        this.b = new r54(this, hj4Var, 0);
    }

    public final void a() {
        this.c = 0L;
        d().removeCallbacks(this.b);
    }

    public abstract void b();

    public final void c(long j) {
        a();
        if (j >= 0) {
            this.c = this.a.zzav().currentTimeMillis();
            if (d().postDelayed(this.b, j)) {
                return;
            }
            this.a.zzay().zzd().zzb("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public final Handler d() {
        zzby zzbyVar;
        if (d != null) {
            return d;
        }
        synchronized (v54.class) {
            if (d == null) {
                d = new zzby(this.a.zzau().getMainLooper());
            }
            zzbyVar = d;
        }
        return zzbyVar;
    }
}
