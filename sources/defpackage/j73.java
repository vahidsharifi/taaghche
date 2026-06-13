package defpackage;

import android.widget.Toast;
import defpackage.g13;
import defpackage.k73;

/* JADX INFO: loaded from: classes2.dex */
public final class j73 extends g13.a {
    public final /* synthetic */ k73.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j73(k73.a aVar) {
        super();
        this.b = aVar;
    }

    @Override // g13.a
    public final void d(String str) {
        k73 k73Var = k73.this;
        int i = k73.H;
        k73Var.h.Y();
        k73.P2(k73.this, str);
    }

    @Override // g13.a
    public final void e(String str) {
        k73 k73Var = k73.this;
        int i = k73.H;
        k73Var.h.Y();
        if (!ma0.m(str)) {
            Toast.makeText(k73.this.getActivity(), str, 0).show();
        }
        k73.this.E = true;
    }
}
