package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.service.zaa;

/* JADX INFO: loaded from: classes.dex */
public final class f14 extends zaa {
    public final BaseImplementation.ResultHolder<Status> a;

    public f14(BaseImplementation.ResultHolder<Status> resultHolder) {
        this.a = resultHolder;
    }

    @Override // com.google.android.gms.common.internal.service.zaa, com.google.android.gms.common.internal.service.zak
    public final void zab(int i) {
        this.a.setResult(new Status(i));
    }
}
