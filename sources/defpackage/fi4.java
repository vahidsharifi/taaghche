package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.phenotype.zzf;

/* JADX INFO: loaded from: classes2.dex */
public final class fi4 extends ContentObserver {
    public fi4() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        zzf.e.set(true);
    }
}
