package defpackage;

import defpackage.xd3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z<T> implements Iterator<T> {
    public int a = 2;

    /* JADX INFO: Incorrect field signature: TT; */
    public String b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int iA;
        int i = this.a;
        if (!(i != 4)) {
            throw new IllegalStateException();
        }
        int iB = t6.b(i);
        if (iB == 0) {
            return true;
        }
        if (iB == 2) {
            return false;
        }
        this.a = 4;
        xd3.a aVar = (xd3.a) this;
        int i2 = aVar.f;
        while (true) {
            int i3 = aVar.f;
            if (i3 == -1) {
                aVar.a = 3;
                string = null;
                break;
            }
            vd3 vd3Var = (vd3) aVar;
            iA = vd3Var.h.a.a(vd3Var.c, i3);
            if (iA == -1) {
                iA = aVar.c.length();
                aVar.f = -1;
            } else {
                aVar.f = iA + 1;
            }
            int i4 = aVar.f;
            if (i4 == i2) {
                int i5 = i4 + 1;
                aVar.f = i5;
                if (i5 > aVar.c.length()) {
                    aVar.f = -1;
                }
            } else {
                while (i2 < iA && aVar.d.b(aVar.c.charAt(i2))) {
                    i2++;
                }
                while (iA > i2) {
                    int i6 = iA - 1;
                    if (!aVar.d.b(aVar.c.charAt(i6))) {
                        break;
                    }
                    iA = i6;
                }
                if (!aVar.e || i2 != iA) {
                    break;
                }
                i2 = aVar.f;
            }
        }
        int i7 = aVar.g;
        if (i7 == 1) {
            iA = aVar.c.length();
            aVar.f = -1;
            while (iA > i2) {
                int i8 = iA - 1;
                if (!aVar.d.b(aVar.c.charAt(i8))) {
                    break;
                }
                iA = i8;
            }
        } else {
            aVar.g = i7 - 1;
        }
        string = aVar.c.subSequence(i2, iA).toString();
        this.b = string;
        if (this.a == 3) {
            return false;
        }
        this.a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.a = 2;
        T t = (T) this.b;
        this.b = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
