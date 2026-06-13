package defpackage;

import com.google.android.gms.internal.measurement.zzib;

/* JADX INFO: loaded from: classes2.dex */
public final class rl4<T> implements zzib<T> {
    public volatile zzib<T> a;
    public volatile boolean b;
    public T c;

    public rl4(zzib<T> zzibVar) {
        zzibVar.getClass();
        this.a = zzibVar;
    }

    public final String toString() {
        Object objG = this.a;
        if (objG == null) {
            String strValueOf = String.valueOf(this.c);
            objG = th.g(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        }
        String strValueOf2 = String.valueOf(objG);
        return th.g(new StringBuilder(strValueOf2.length() + 19), "Suppliers.memoize(", strValueOf2, ")");
    }

    @Override // com.google.android.gms.internal.measurement.zzib
    public final T zza() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    zzib<T> zzibVar = this.a;
                    zzibVar.getClass();
                    T tZza = zzibVar.zza();
                    this.c = tZza;
                    this.b = true;
                    this.a = null;
                    return tZza;
                }
            }
        }
        return this.c;
    }
}
