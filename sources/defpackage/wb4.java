package defpackage;

import com.google.android.gms.internal.clearcut.zzcn;

/* JADX INFO: loaded from: classes2.dex */
public final class wb4 extends eb4 {
    public static <E> zzcn<E> c(Object obj, long j) {
        return (zzcn) sg4.x(obj, j);
    }

    @Override // defpackage.eb4
    public final void a(Object obj, long j) {
        c(obj, j).zzv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.clearcut.zzcn, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // defpackage.eb4
    public final <E> void b(Object obj, Object obj2, long j) {
        zzcn zzcnVarC = c(obj, j);
        ?? C = c(obj2, j);
        int size = zzcnVarC.size();
        int size2 = C.size();
        ?? r0 = zzcnVarC;
        r0 = zzcnVarC;
        if (size > 0 && size2 > 0) {
            boolean zZzu = zzcnVarC.zzu();
            ?? Zzi = zzcnVarC;
            if (!zZzu) {
                Zzi = zzcnVarC.zzi(size2 + size);
            }
            Zzi.addAll(C);
            r0 = Zzi;
        }
        if (size > 0) {
            C = r0;
        }
        sg4.i(obj, j, C);
    }
}
