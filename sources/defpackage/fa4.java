package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.auth.zzcz;

/* JADX INFO: loaded from: classes2.dex */
public final class fa4 extends ContentObserver {
    public fa4() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzcz.h.incrementAndGet();
    }
}
