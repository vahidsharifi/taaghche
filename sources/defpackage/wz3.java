package defpackage;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zabf;

/* JADX INFO: loaded from: classes.dex */
public final class wz3 extends n04 {
    public final /* synthetic */ ConnectionResult b;
    public final /* synthetic */ yz3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz3(yz3 yz3Var, zabf zabfVar, ConnectionResult connectionResult) {
        super(zabfVar);
        this.c = yz3Var;
        this.b = connectionResult;
    }

    @Override // defpackage.n04
    public final void a() {
        this.c.c.d(this.b);
    }
}
