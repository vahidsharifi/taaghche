package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class hq4 implements Iterator<Map.Entry> {
    public int a = -1;
    public boolean b;
    public Iterator<Map.Entry> c;
    public final /* synthetic */ jq4 d;

    public final Iterator<Map.Entry> a() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a + 1 >= this.d.b.size()) {
            return !this.d.c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Map.Entry next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        return i < this.d.b.size() ? this.d.b.get(this.a) : a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        jq4 jq4Var = this.d;
        int i = jq4.g;
        jq4Var.h();
        if (this.a >= this.d.b.size()) {
            a().remove();
            return;
        }
        jq4 jq4Var2 = this.d;
        int i2 = this.a;
        this.a = i2 - 1;
        jq4Var2.f(i2);
    }
}
