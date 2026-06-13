package defpackage;

import android.widget.Toast;
import defpackage.g13;
import defpackage.u63;

/* JADX INFO: loaded from: classes2.dex */
public final class t63 extends g13.a {
    public final /* synthetic */ u63.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t63(u63.a aVar) {
        super();
        this.b = aVar;
    }

    @Override // g13.a
    public final void d(String str) {
        u63 u63Var = u63.this;
        int i = u63.D;
        u63Var.h.Y();
        u63.P2(u63.this, str);
    }

    @Override // g13.a
    public final void e(String str) {
        u63 u63Var = u63.this;
        int i = u63.D;
        u63Var.h.Y();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(u63.this.getActivity(), str, 0).show();
    }
}
