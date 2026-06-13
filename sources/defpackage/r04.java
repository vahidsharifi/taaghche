package defpackage;

import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes.dex */
public final class r04 implements BaseGmsClient.SignOutCallbacks {
    public final /* synthetic */ zabq a;

    public r04(zabq zabqVar) {
        this.a = zabqVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.SignOutCallbacks
    public final void onSignOutComplete() {
        this.a.m.n.post(new q04(this));
    }
}
