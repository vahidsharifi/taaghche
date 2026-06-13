package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.measurement.zzha;

/* JADX INFO: loaded from: classes2.dex */
public final class uj4 extends ContentObserver {
    public final /* synthetic */ zzha a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj4(zzha zzhaVar) {
        super(null);
        this.a = zzhaVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.zzf();
    }
}
