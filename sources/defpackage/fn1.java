package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fn1 extends hn1 implements Iterable<hn1> {
    public final List<hn1> a = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // defpackage.hn1
    public final long d() {
        if (this.a.size() == 1) {
            return ((hn1) this.a.get(0)).d();
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // defpackage.hn1
    public final String e() {
        if (this.a.size() == 1) {
            return ((hn1) this.a.get(0)).e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof fn1) && ((fn1) obj).a.equals(this.a));
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<hn1>] */
    @Override // java.lang.Iterable
    public final Iterator<hn1> iterator() {
        return this.a.iterator();
    }
}
