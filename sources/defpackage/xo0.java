package defpackage;

import io.realm.internal.OsObjectStore;
import io.realm.internal.SharedRealm;
import io.realm.internal.Table;
import io.realm.m;

/* JADX INFO: loaded from: classes2.dex */
public final class xo0 extends io.realm.a {
    public static final /* synthetic */ int k = 0;
    public final u52 j;

    public class a {
        public final /* synthetic */ ar2 a;

        public a(ar2 ar2Var) {
            this.a = ar2Var;
        }

        public final void a(int i) {
            if (i <= 0 && !this.a.c.m && OsObjectStore.d(xo0.this.d) == -1) {
                xo0.this.d.beginTransaction();
                if (OsObjectStore.d(xo0.this.d) == -1) {
                    OsObjectStore.f(xo0.this.d);
                }
                xo0.this.d.commitTransaction();
            }
        }
    }

    public xo0(ar2 ar2Var) {
        super(ar2Var, null);
        m mVar = ar2Var.c;
        a aVar = new a(ar2Var);
        synchronized (ar2.e) {
            ar2 ar2VarC = ar2.c(mVar.c, false);
            if (ar2VarC == null) {
                aVar.a(0);
            } else {
                synchronized (ar2VarC) {
                    aVar.a(ar2VarC.d());
                }
            }
        }
        this.j = new u52(this);
    }

    @Override // io.realm.a
    public final xr2 I() {
        return this.j;
    }

    public final vr2<yo0> V(String str) {
        b();
        if (this.d.hasTable(Table.n(str))) {
            return new vr2<>(this, str);
        }
        throw new IllegalArgumentException(th3.a("Class does not exist in the Realm and cannot be queried: ", str));
    }

    public xo0(SharedRealm sharedRealm) {
        super(sharedRealm);
        this.j = new u52(this);
    }
}
