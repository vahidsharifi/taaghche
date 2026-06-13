package io.realm.internal;

import defpackage.br2;
import defpackage.p12;
import defpackage.wc2;
import defpackage.xc2;
import io.realm.internal.c;

/* JADX INFO: loaded from: classes2.dex */
@Keep
interface ObservableCollection {

    public static class a implements c.a<b> {
        public final wc2 a;

        public a(wc2 wc2Var) {
            this.a = wc2Var;
        }

        @Override // io.realm.internal.c.a
        public final void a(c.b bVar, Object obj) {
            b bVar2 = (b) bVar;
            S s = bVar2.b;
            if (s instanceof xc2) {
                ((xc2) s).a(obj);
            } else if (s instanceof br2) {
                ((br2) s).a(obj);
            } else {
                StringBuilder sbA = p12.a("Unsupported listener type: ");
                sbA.append(bVar2.b);
                throw new RuntimeException(sbA.toString());
            }
        }
    }

    public static class b<T> extends c.b<T, Object> {
    }

    void notifyChangeListeners(long j);
}
