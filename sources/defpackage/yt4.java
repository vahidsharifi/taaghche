package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.clearcut.zzy;

/* JADX INFO: loaded from: classes2.dex */
public final class yt4 extends ContentObserver {
    public yt4() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzy.c.set(true);
    }
}
