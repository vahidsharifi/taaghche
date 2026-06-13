package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.auth.zzcb;

/* JADX INFO: loaded from: classes2.dex */
public final class s94 extends ContentObserver {
    public s94() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzcb.a.set(true);
    }
}
