package ir.mservices.mybook.transaction;

import android.app.Application;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.PagingData;
import defpackage.cn3;
import defpackage.fn3;
import defpackage.ia3;
import defpackage.ic;
import defpackage.k;
import defpackage.m80;
import defpackage.p64;
import defpackage.pz;
import defpackage.qz;
import defpackage.sk;
import defpackage.sn3;
import defpackage.tz0;
import defpackage.ve3;
import defpackage.w52;

/* JADX INFO: loaded from: classes2.dex */
public final class TransactionViewModel extends sk {
    public final p64 c;
    public final pz<fn3> d;
    public final tz0<fn3> e;
    public final w52<PagingData<cn3>> f;

    public TransactionViewModel(Application application, p64 p64Var) {
        super(application);
        this.c = p64Var;
        pz pzVarA = ic.a(0, null, 7);
        this.d = (k) pzVarA;
        this.e = new qz(pzVarA, false);
        this.f = (ve3) ia3.c(null);
        m80.f(ViewModelKt.getViewModelScope(this), null, 0, new sn3(this, null), 3);
    }
}
