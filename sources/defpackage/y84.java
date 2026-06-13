package defpackage;

import com.google.android.gms.internal.places.zzbh;

/* JADX INFO: loaded from: classes2.dex */
public final class y84 extends w84 {
    public static <E> zzbh<E> c(Object obj, long j) {
        return (zzbh) zd4.v(obj, j);
    }

    @Override // defpackage.w84
    public final void a(Object obj, long j) {
        c(obj, j).zzab();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.places.zzbh, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // defpackage.w84
    public final <E> void b(Object obj, Object obj2, long j) {
        zzbh zzbhVarC = c(obj, j);
        ?? C = c(obj2, j);
        int size = zzbhVarC.size();
        int size2 = C.size();
        ?? r0 = zzbhVarC;
        r0 = zzbhVarC;
        if (size > 0 && size2 > 0) {
            boolean zZzaa = zzbhVarC.zzaa();
            ?? Zzh = zzbhVarC;
            if (!zZzaa) {
                Zzh = zzbhVarC.zzh(size2 + size);
            }
            Zzh.addAll(C);
            r0 = Zzh;
        }
        if (size > 0) {
            C = r0;
        }
        zd4.g(obj, j, C);
    }
}
