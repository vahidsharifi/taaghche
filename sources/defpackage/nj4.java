package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.measurement.zzgv;

/* JADX INFO: loaded from: classes2.dex */
public final class nj4 extends ContentObserver {
    public nj4() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzgv.a.set(true);
    }
}
