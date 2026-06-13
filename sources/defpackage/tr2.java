package defpackage;

import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class tr2 implements k03 {
    public ThreadLocal<d<gr2>> a;

    public class a extends ThreadLocal<d<wr2>> {
        @Override // java.lang.ThreadLocal
        public final d<wr2> initialValue() {
            return new d<>();
        }
    }

    public class b extends ThreadLocal<d<fr2>> {
        @Override // java.lang.ThreadLocal
        public final d<fr2> initialValue() {
            return new d<>();
        }
    }

    public class c extends ThreadLocal<d<gr2>> {
        @Override // java.lang.ThreadLocal
        public final d<gr2> initialValue() {
            return new d<>();
        }
    }

    public static class d<K> {
        public final Map<K, Integer> a = new IdentityHashMap();

        public final void a(K k) {
            Integer num = (Integer) this.a.get(k);
            if (num == null) {
                this.a.put(k, 1);
            } else {
                this.a.put(k, Integer.valueOf(num.intValue() + 1));
            }
        }

        public final void b(K k) {
            Integer num = (Integer) this.a.get(k);
            if (num == null) {
                throw new IllegalStateException(z6.a("Object does not have any references: ", k));
            }
            if (num.intValue() > 1) {
                this.a.put(k, Integer.valueOf(num.intValue() - 1));
            } else {
                if (num.intValue() == 1) {
                    this.a.remove(k);
                    return;
                }
                throw new IllegalStateException("Invalid reference count: " + num);
            }
        }
    }

    public tr2() {
        new a();
        new b();
        this.a = new c();
    }

    public final boolean equals(Object obj) {
        return obj instanceof tr2;
    }

    public final int hashCode() {
        return 37;
    }
}
