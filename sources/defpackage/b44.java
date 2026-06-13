package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.clearcut.zzab;
import com.google.android.gms.internal.clearcut.zzad;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class b44 extends ContentObserver {
    public final /* synthetic */ zzab a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b44(zzab zzabVar) {
        super(null);
        this.a = zzabVar;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.clearcut.zzad>] */
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.zzh();
        zzab zzabVar = this.a;
        synchronized (zzabVar.f) {
            Iterator it = zzabVar.g.iterator();
            while (it.hasNext()) {
                ((zzad) it.next()).zzk();
            }
        }
    }
}
