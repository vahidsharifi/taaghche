package defpackage;

import com.google.android.gms.internal.auth.zzeu;

/* JADX INFO: loaded from: classes2.dex */
public final class tg4 extends vg4 {
    @Override // defpackage.vg4
    public final void a(Object obj, long j) {
        ((zzeu) wj4.f(obj, j)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.gms.internal.auth.zzeu, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // defpackage.vg4
    public final <E> void b(Object obj, Object obj2, long j) {
        zzeu zzeuVar = (zzeu) wj4.f(obj, j);
        ?? r6 = (zzeu) wj4.f(obj2, j);
        int size = zzeuVar.size();
        int size2 = r6.size();
        ?? r0 = zzeuVar;
        r0 = zzeuVar;
        if (size > 0 && size2 > 0) {
            boolean zZzc = zzeuVar.zzc();
            ?? Zzd = zzeuVar;
            if (!zZzc) {
                Zzd = zzeuVar.zzd(size2 + size);
            }
            Zzd.addAll(r6);
            r0 = Zzd;
        }
        if (size > 0) {
            r6 = r0;
        }
        wj4.p(obj, j, r6);
    }
}
