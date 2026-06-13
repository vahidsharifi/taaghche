package defpackage;

import android.os.Bundle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import defpackage.dk3;
import defpackage.p62;
import io.realm.l;
import ir.mservices.mybook.fragments.SendGiftFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ek3 implements p62.d, SwipeRefreshLayout.OnRefreshListener, l.a, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;

    public /* synthetic */ ek3(Object obj) {
        this.a = obj;
    }

    @Override // p62.d
    public final void b(Object obj) {
        dk3.b bVar = (dk3.b) this.a;
        Bundle bundle = (Bundle) obj;
        bVar.getClass();
        if (bundle != null) {
            SendGiftFragment.x2(dk3.this.k.serialize(bundle)).show(dk3.this.j.getSupportFragmentManager(), (String) null);
        }
    }

    @Override // io.realm.l.a
    public final void e(l lVar) {
        String[] strArr = (String[]) this.a;
        int i = he0.f;
        vr2 vr2VarM0 = lVar.m0(up2.class);
        vr2VarM0.b.b();
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("Non-empty 'values' must be provided.");
        }
        vr2VarM0.c.k();
        vr2VarM0.l("localId", strArr[0]);
        for (int i2 = 1; i2 < strArr.length; i2++) {
            vr2VarM0.c.w();
            vr2VarM0.l("localId", strArr[i2]);
        }
        vr2VarM0.c.d();
        vr2VarM0.m().a();
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        int i = he0.f;
        lVar.close();
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        ln3 ln3Var = (ln3) this.a;
        int i = ln3.y;
        kb.f(ln3Var, "this$0");
        ln3Var.r.refresh();
    }
}
