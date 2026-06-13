package defpackage;

import defpackage.wk3;
import defpackage.zt0;
import java.lang.Comparable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class vk3<T extends wk3 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;
    public T[] a;

    public final void a(T t) {
        zt0.b bVar = (zt0.b) t;
        bVar.e(this);
        T[] tArr = this.a;
        if (tArr == null) {
            tArr = (T[]) new wk3[4];
            this.a = tArr;
        } else if (this._size >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, this._size * 2);
            kb.e(objArrCopyOf, "copyOf(this, newSize)");
            tArr = (T[]) ((wk3[]) objArrCopyOf);
            this.a = tArr;
        }
        int i = this._size;
        this._size = i + 1;
        tArr[i] = bVar;
        bVar.b = i;
        f(i);
    }

    public final T b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final boolean c() {
        return this._size == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T d(int r8) {
        /*
            r7 = this;
            T extends wk3 & java.lang.Comparable<? super T>[] r0 = r7.a
            defpackage.kb.c(r0)
            int r1 = r7._size
            r2 = -1
            int r1 = r1 + r2
            r7._size = r1
            int r1 = r7._size
            if (r8 >= r1) goto L72
            int r1 = r7._size
            r7.g(r8, r1)
            int r1 = r8 + (-1)
            int r1 = r1 / 2
            if (r8 <= 0) goto L33
            r3 = r0[r8]
            defpackage.kb.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            defpackage.kb.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L33
            r7.g(r8, r1)
            r7.f(r1)
            goto L72
        L33:
            int r1 = r8 * 2
            int r1 = r1 + 1
            int r3 = r7._size
            if (r1 < r3) goto L3c
            goto L72
        L3c:
            T extends wk3 & java.lang.Comparable<? super T>[] r3 = r7.a
            defpackage.kb.c(r3)
            int r4 = r1 + 1
            int r5 = r7._size
            if (r4 >= r5) goto L5a
            r5 = r3[r4]
            defpackage.kb.c(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            r6 = r3[r1]
            defpackage.kb.c(r6)
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L5a
            r1 = r4
        L5a:
            r4 = r3[r8]
            defpackage.kb.c(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r3 = r3[r1]
            defpackage.kb.c(r3)
            int r3 = r4.compareTo(r3)
            if (r3 > 0) goto L6d
            goto L72
        L6d:
            r7.g(r8, r1)
            r8 = r1
            goto L33
        L72:
            int r8 = r7._size
            r8 = r0[r8]
            defpackage.kb.c(r8)
            r1 = 0
            r8.e(r1)
            r8.d(r2)
            int r2 = r7._size
            r0[r2] = r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk3.d(int):wk3");
    }

    public final T e() {
        T t;
        synchronized (this) {
            t = this._size > 0 ? (T) d(0) : null;
        }
        return t;
    }

    public final void f(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            kb.c(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            kb.c(t);
            T t2 = tArr[i];
            kb.c(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            g(i, i2);
            i = i2;
        }
    }

    public final void g(int i, int i2) {
        T[] tArr = this.a;
        kb.c(tArr);
        T t = tArr[i2];
        kb.c(t);
        T t2 = tArr[i];
        kb.c(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.d(i);
        t2.d(i2);
    }
}
