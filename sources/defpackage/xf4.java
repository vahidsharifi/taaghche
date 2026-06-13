package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class xf4 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ bf4 d;

    public xf4(bf4 bf4Var) {
        this.d = bf4Var;
    }

    public final Iterator a() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a + 1 < this.d.b.size() || (!this.d.c.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        return (Map.Entry) (i < this.d.b.size() ? this.d.b.get(this.a) : a().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        bf4 bf4Var = this.d;
        int i = bf4.h;
        bf4Var.g();
        if (this.a >= this.d.b.size()) {
            a().remove();
            return;
        }
        bf4 bf4Var2 = this.d;
        int i2 = this.a;
        this.a = i2 - 1;
        bf4Var2.d(i2);
    }
}
