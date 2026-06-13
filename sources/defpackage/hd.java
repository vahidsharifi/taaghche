package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class hd<E> extends e0<E> {
    public static final Object[] d = new Object[0];
    public int a;
    public Object[] b = d;
    public int c;

    public final void a(E e) {
        e(this.c + 1);
        int iD = d(this.a);
        this.a = iD;
        this.b[iD] = e;
        this.c++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        b(e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> collection) {
        kb.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        e(collection.size() + this.c);
        c(h(this.a + this.c), collection);
        return true;
    }

    public final void b(E e) {
        e(this.c + 1);
        this.b[h(this.a + this.c)] = e;
        this.c++;
    }

    public final void c(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = collection.size() + this.c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iH = h(this.a + this.c);
        int i = this.a;
        if (i < iH) {
            nd.x(this.b, i, iH);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            nd.x(objArr, this.a, objArr.length);
            nd.x(this.b, 0, iH);
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i) {
        return i == 0 ? nd.y(this.b) : i - 1;
    }

    public final void e(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i < 10) {
                i = 10;
            }
            this.b = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        nd.v(objArr, objArr2, 0, this.a, objArr.length);
        Object[] objArr3 = this.b;
        int length2 = objArr3.length;
        int i3 = this.a;
        nd.v(objArr3, objArr2, length2 - i3, 0, i3);
        this.a = 0;
        this.b = objArr2;
    }

    public final int f(int i) {
        if (i == nd.y(this.b)) {
            return 0;
        }
        return i + 1;
    }

    public final int g(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        a0.Companion.a(i, this.c);
        return (E) this.b[h(this.a + i)];
    }

    public final int h(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final E i() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.b;
        int i = this.a;
        E e = (E) objArr[i];
        objArr[i] = null;
        this.a = f(i);
        this.c--;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iH = h(this.a + this.c);
        int length = this.a;
        if (length < iH) {
            while (length < iH) {
                if (kb.a(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iH) {
            return -1;
        }
        int length2 = this.b.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iH; i2++) {
                    if (kb.a(obj, this.b[i2])) {
                        length = i2 + this.b.length;
                        i = this.a;
                    }
                }
                return -1;
            }
            if (kb.a(obj, this.b[length])) {
                i = this.a;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.c == 0;
    }

    public final E j() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iH = h(fm1.j(this) + this.a);
        Object[] objArr = this.b;
        E e = (E) objArr[iH];
        objArr[iH] = null;
        this.c--;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int iY;
        int i;
        int iH = h(this.a + this.c);
        int i2 = this.a;
        if (i2 < iH) {
            iY = iH - 1;
            if (i2 <= iY) {
                while (!kb.a(obj, this.b[iY])) {
                    if (iY != i2) {
                        iY--;
                    }
                }
                i = this.a;
                return iY - i;
            }
            return -1;
        }
        if (i2 > iH) {
            int i3 = iH - 1;
            while (true) {
                if (-1 >= i3) {
                    iY = nd.y(this.b);
                    int i4 = this.a;
                    if (i4 <= iY) {
                        while (!kb.a(obj, this.b[iY])) {
                            if (iY != i4) {
                                iY--;
                            }
                        }
                        i = this.a;
                    }
                } else {
                    if (kb.a(obj, this.b[i3])) {
                        iY = i3 + this.b.length;
                        i = this.a;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<? extends Object> collection) {
        int i;
        kb.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if (!(this.b.length == 0)) {
                int iH = h(this.a + this.c);
                int i2 = this.a;
                if (i2 < iH) {
                    i = i2;
                    while (i2 < iH) {
                        Object obj = this.b[i2];
                        if (!collection.contains(obj)) {
                            this.b[i] = obj;
                            i++;
                        } else {
                            z = true;
                        }
                        i2++;
                    }
                    nd.x(this.b, i, iH);
                } else {
                    int length = this.b.length;
                    int i3 = i2;
                    boolean z2 = false;
                    while (i2 < length) {
                        Object[] objArr = this.b;
                        Object obj2 = objArr[i2];
                        objArr[i2] = null;
                        if (!collection.contains(obj2)) {
                            this.b[i3] = obj2;
                            i3++;
                        } else {
                            z2 = true;
                        }
                        i2++;
                    }
                    int iH2 = h(i3);
                    for (int i4 = 0; i4 < iH; i4++) {
                        Object[] objArr2 = this.b;
                        Object obj3 = objArr2[i4];
                        objArr2[i4] = null;
                        if (!collection.contains(obj3)) {
                            this.b[iH2] = obj3;
                            iH2 = f(iH2);
                        } else {
                            z2 = true;
                        }
                    }
                    i = iH2;
                    z = z2;
                }
                if (z) {
                    this.c = g(i - this.a);
                }
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<? extends Object> collection) {
        int i;
        kb.f(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty()) {
            if (!(this.b.length == 0)) {
                int iH = h(this.a + this.c);
                int i2 = this.a;
                if (i2 < iH) {
                    i = i2;
                    while (i2 < iH) {
                        Object obj = this.b[i2];
                        if (collection.contains(obj)) {
                            this.b[i] = obj;
                            i++;
                        } else {
                            z = true;
                        }
                        i2++;
                    }
                    nd.x(this.b, i, iH);
                } else {
                    int length = this.b.length;
                    int i3 = i2;
                    boolean z2 = false;
                    while (i2 < length) {
                        Object[] objArr = this.b;
                        Object obj2 = objArr[i2];
                        objArr[i2] = null;
                        if (collection.contains(obj2)) {
                            this.b[i3] = obj2;
                            i3++;
                        } else {
                            z2 = true;
                        }
                        i2++;
                    }
                    int iH2 = h(i3);
                    for (int i4 = 0; i4 < iH; i4++) {
                        Object[] objArr2 = this.b;
                        Object obj3 = objArr2[i4];
                        objArr2[i4] = null;
                        if (collection.contains(obj3)) {
                            this.b[iH2] = obj3;
                            iH2 = f(iH2);
                        } else {
                            z2 = true;
                        }
                    }
                    i = iH2;
                    z = z2;
                }
                if (z) {
                    this.c = g(i - this.a);
                }
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        a0.Companion.a(i, this.c);
        int iH = h(this.a + i);
        Object[] objArr = this.b;
        E e2 = (E) objArr[iH];
        objArr[iH] = e;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.c]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        a0.Companion.b(i, this.c);
        int i2 = this.c;
        if (i == i2) {
            b(e);
            return;
        }
        if (i == 0) {
            a(e);
            return;
        }
        e(i2 + 1);
        int iH = h(this.a + i);
        int i3 = this.c;
        if (i < ((i3 + 1) >> 1)) {
            int iD = d(iH);
            int iD2 = d(this.a);
            int i4 = this.a;
            if (iD >= i4) {
                Object[] objArr = this.b;
                objArr[iD2] = objArr[i4];
                nd.v(objArr, objArr, i4, i4 + 1, iD + 1);
            } else {
                Object[] objArr2 = this.b;
                nd.v(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.b;
                objArr3[objArr3.length - 1] = objArr3[0];
                nd.v(objArr3, objArr3, 0, 1, iD + 1);
            }
            this.b[iD] = e;
            this.a = iD2;
        } else {
            int iH2 = h(this.a + i3);
            if (iH < iH2) {
                Object[] objArr4 = this.b;
                nd.v(objArr4, objArr4, iH + 1, iH, iH2);
            } else {
                Object[] objArr5 = this.b;
                nd.v(objArr5, objArr5, 1, 0, iH2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                nd.v(objArr6, objArr6, iH + 1, iH, objArr6.length - 1);
            }
            this.b[iH] = e;
        }
        this.c++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] tArr) {
        kb.f(tArr, "array");
        int length = tArr.length;
        int i = this.c;
        if (length < i) {
            Object objNewInstance = Array.newInstance(tArr.getClass().getComponentType(), i);
            kb.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            tArr = (T[]) ((Object[]) objNewInstance);
        }
        int iH = h(this.a + this.c);
        int i2 = this.a;
        if (i2 < iH) {
            nd.w(this.b, tArr, 0, i2, iH, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            nd.v(objArr, tArr, 0, this.a, objArr.length);
            Object[] objArr2 = this.b;
            nd.v(objArr2, tArr, objArr2.length - this.a, 0, iH);
        }
        int length2 = tArr.length;
        int i3 = this.c;
        if (length2 > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends E> collection) {
        kb.f(collection, "elements");
        a0.Companion.b(i, this.c);
        if (collection.isEmpty()) {
            return false;
        }
        int i2 = this.c;
        if (i == i2) {
            return addAll(collection);
        }
        e(collection.size() + i2);
        int iH = h(this.a + this.c);
        int iH2 = h(this.a + i);
        int size = collection.size();
        if (i < ((this.c + 1) >> 1)) {
            int i3 = this.a;
            int length = i3 - size;
            if (iH2 < i3) {
                Object[] objArr = this.b;
                nd.v(objArr, objArr, length, i3, objArr.length);
                if (size >= iH2) {
                    Object[] objArr2 = this.b;
                    nd.v(objArr2, objArr2, objArr2.length - size, 0, iH2);
                } else {
                    Object[] objArr3 = this.b;
                    nd.v(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.b;
                    nd.v(objArr4, objArr4, 0, size, iH2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.b;
                nd.v(objArr5, objArr5, length, i3, iH2);
            } else {
                Object[] objArr6 = this.b;
                length += objArr6.length;
                int i4 = iH2 - i3;
                int length2 = objArr6.length - length;
                if (length2 >= i4) {
                    nd.v(objArr6, objArr6, length, i3, iH2);
                } else {
                    nd.v(objArr6, objArr6, length, i3, i3 + length2);
                    Object[] objArr7 = this.b;
                    nd.v(objArr7, objArr7, 0, this.a + length2, iH2);
                }
            }
            this.a = length;
            c(g(iH2 - size), collection);
        } else {
            int i5 = iH2 + size;
            if (iH2 < iH) {
                int i6 = size + iH;
                Object[] objArr8 = this.b;
                if (i6 <= objArr8.length) {
                    nd.v(objArr8, objArr8, i5, iH2, iH);
                } else if (i5 >= objArr8.length) {
                    nd.v(objArr8, objArr8, i5 - objArr8.length, iH2, iH);
                } else {
                    int length3 = iH - (i6 - objArr8.length);
                    nd.v(objArr8, objArr8, 0, length3, iH);
                    Object[] objArr9 = this.b;
                    nd.v(objArr9, objArr9, i5, iH2, length3);
                }
            } else {
                Object[] objArr10 = this.b;
                nd.v(objArr10, objArr10, size, 0, iH);
                Object[] objArr11 = this.b;
                if (i5 >= objArr11.length) {
                    nd.v(objArr11, objArr11, i5 - objArr11.length, iH2, objArr11.length);
                } else {
                    nd.v(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.b;
                    nd.v(objArr12, objArr12, i5, iH2, objArr12.length - size);
                }
            }
            c(iH2, collection);
        }
        return true;
    }
}
