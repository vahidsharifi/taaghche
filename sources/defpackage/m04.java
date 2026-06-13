package defpackage;

import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.common.api.internal.zabw;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class m04 extends zabw {
    public final WeakReference<zabe> a;

    public m04(zabe zabeVar) {
        this.a = new WeakReference<>(zabeVar);
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void zaa() {
        zabe zabeVar = this.a.get();
        if (zabeVar == null) {
            return;
        }
        zabe.c(zabeVar);
    }
}
