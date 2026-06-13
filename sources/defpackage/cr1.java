package defpackage;

import com.google.android.material.tabs.c;
import defpackage.dg1;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cr1 implements dg1.d, c.b, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;

    public /* synthetic */ cr1(Object obj) {
        this.a = obj;
    }

    @Override // dg1.d
    public final void c(int i) {
        ((dr1) this.a).a.q.c(i);
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        int i = he0.f;
        lVar.close();
    }
}
