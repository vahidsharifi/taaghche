package defpackage;

import android.database.ContentObserver;
import com.google.android.gms.internal.auth.zzcg;

/* JADX INFO: loaded from: classes2.dex */
public final class z94 extends ContentObserver {
    public final /* synthetic */ zzcg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z94(zzcg zzcgVar) {
        super(null);
        this.a = zzcgVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.zze();
    }
}
