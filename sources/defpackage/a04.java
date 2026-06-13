package defpackage;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.common.api.internal.zabf;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;

/* JADX INFO: loaded from: classes.dex */
public final class a04 extends n04 {
    public final /* synthetic */ zaaw b;
    public final /* synthetic */ zak c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a04(zabf zabfVar, zaaw zaawVar, zak zakVar) {
        super(zabfVar);
        this.b = zaawVar;
        this.c = zakVar;
    }

    @Override // defpackage.n04
    public final void a() {
        zaaw zaawVar = this.b;
        zak zakVar = this.c;
        boolean z = false;
        if (zaawVar.g(0)) {
            ConnectionResult connectionResultZaa = zakVar.zaa();
            if (!connectionResultZaa.isSuccess()) {
                if (zaawVar.l && !connectionResultZaa.hasResolution()) {
                    z = true;
                }
                if (!z) {
                    zaawVar.d(connectionResultZaa);
                    return;
                } else {
                    zaawVar.a();
                    zaawVar.f();
                    return;
                }
            }
            zav zavVar = (zav) Preconditions.checkNotNull(zakVar.zab());
            ConnectionResult connectionResultZaa2 = zavVar.zaa();
            if (!connectionResultZaa2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZaa2);
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zaawVar.d(connectionResultZaa2);
                return;
            }
            zaawVar.n = true;
            zaawVar.o = (IAccountAccessor) Preconditions.checkNotNull(zavVar.zab());
            zaawVar.p = zavVar.zac();
            zaawVar.q = zavVar.zad();
            zaawVar.f();
        }
    }
}
