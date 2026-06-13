package defpackage;

import com.google.android.gms.internal.measurement.zzkg;

/* JADX INFO: loaded from: classes2.dex */
public final class no4 extends po4 {
    @Override // defpackage.po4
    public final void a(Object obj, long j) {
        ((zzkg) sq4.j(obj, j)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.gms.internal.measurement.zzkg, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // defpackage.po4
    public final <E> void b(Object obj, Object obj2, long j) {
        zzkg zzkgVar = (zzkg) sq4.j(obj, j);
        ?? r6 = (zzkg) sq4.j(obj2, j);
        int size = zzkgVar.size();
        int size2 = r6.size();
        ?? r0 = zzkgVar;
        r0 = zzkgVar;
        if (size > 0 && size2 > 0) {
            boolean zZzc = zzkgVar.zzc();
            ?? Zzd = zzkgVar;
            if (!zZzc) {
                Zzd = zzkgVar.zzd(size2 + size);
            }
            Zzd.addAll(r6);
            r0 = Zzd;
        }
        if (size > 0) {
            r6 = r0;
        }
        sq4.r(obj, j, r6);
    }
}
