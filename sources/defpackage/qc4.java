package defpackage;

import com.google.android.gms.internal.auth.zzdg;

/* JADX INFO: loaded from: classes2.dex */
public final class qc4<T> implements zzdg<T> {
    public volatile zzdg<T> a;
    public volatile boolean b;
    public T c;

    public qc4(zzdg<T> zzdgVar) {
        zzdgVar.getClass();
        this.a = zzdgVar;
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

    @Override // com.google.android.gms.internal.auth.zzdg
    public final T zza() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    zzdg<T> zzdgVar = this.a;
                    zzdgVar.getClass();
                    T tZza = zzdgVar.zza();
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
