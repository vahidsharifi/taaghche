package io.realm.internal;

import io.realm.internal.c.b;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T extends b> {
    public List<T> a = new CopyOnWriteArrayList();
    public boolean b = false;

    public interface a<T extends b> {
        void a(T t, Object obj);
    }

    public static abstract class b<T, S> {
        public final WeakReference<T> a;
        public final S b;
        public boolean c = false;

        public b(T t, S s) {
            this.b = s;
            this.a = new WeakReference<>(t);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b.equals(bVar.b) && this.a.get() == bVar.a.get();
        }

        public final int hashCode() {
            T t = this.a.get();
            int iHashCode = (527 + (t != null ? t.hashCode() : 0)) * 31;
            S s = this.b;
            return iHashCode + (s != null ? s.hashCode() : 0);
        }
    }

    public final void a(T t) {
        if (!this.a.contains(t)) {
            this.a.add(t);
            t.c = false;
        }
        if (this.b) {
            this.b = false;
        }
    }

    public final void b(a<T> aVar) {
        for (T t : this.a) {
            if (this.b) {
                return;
            }
            Object obj = t.a.get();
            if (obj == null) {
                this.a.remove(t);
            } else if (!t.c) {
                aVar.a(t, obj);
            }
        }
    }

    public final boolean c() {
        return this.a.isEmpty();
    }

    public final <S, U> void d(S s, U u) {
        for (T t : this.a) {
            if (s == t.a.get() && u.equals(t.b)) {
                t.c = true;
                this.a.remove(t);
                return;
            }
        }
    }

    public final void e(Object obj) {
        for (T t : this.a) {
            Object obj2 = t.a.get();
            if (obj2 == null || obj2 == obj) {
                t.c = true;
                this.a.remove(t);
            }
        }
    }
}
