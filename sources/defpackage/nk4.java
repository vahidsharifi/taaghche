package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.measurement.zzhu;

/* JADX INFO: loaded from: classes2.dex */
public final class nk4 extends ContentObserver {
    public nk4() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzhu.h.incrementAndGet();
    }
}
