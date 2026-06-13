package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.internal.p000authapi.zbd;

/* JADX INFO: loaded from: classes2.dex */
public final class b34 extends zbd {
    public final BaseImplementation.ResultHolder a;

    public b34(BaseImplementation.ResultHolder resultHolder) {
        this.a = resultHolder;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbd, com.google.android.gms.internal.p000authapi.zbs
    public final void zbc(Status status) {
        this.a.setResult(status);
    }
}
