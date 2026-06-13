package defpackage;

import io.realm.OrderedRealmCollection;
import io.realm.internal.OsList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class fr2<E> extends AbstractList<E> implements OrderedRealmCollection<E> {
    public Class<E> a;
    public String b;
    public final pz1<E> c;
    public final io.realm.a d;
    public List<E> e;

    public class a implements Iterator<E> {
        public int a = 0;
        public int b = -1;
        public int c;

        public a() {
            this.c = ((AbstractList) fr2.this).modCount;
        }

        public final void a() {
            if (((AbstractList) fr2.this).modCount != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            fr2.this.f();
            a();
            return this.a != fr2.this.size();
        }

        @Override // java.util.Iterator
        public final E next() {
            fr2.this.f();
            a();
            int i = this.a;
            try {
                E e = (E) fr2.this.get(i);
                this.b = i;
                this.a = i + 1;
                return e;
            } catch (IndexOutOfBoundsException unused) {
                a();
                StringBuilder sbE = wc0.e("Cannot access index ", i, " when size is ");
                sbE.append(fr2.this.size());
                sbE.append(". Remember to check hasNext() before using next().");
                throw new NoSuchElementException(sbE.toString());
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            fr2.this.f();
            if (this.b < 0) {
                throw new IllegalStateException("Cannot call remove() twice. Must call next() in between.");
            }
            a();
            try {
                fr2.this.remove(this.b);
                int i = this.b;
                int i2 = this.a;
                if (i < i2) {
                    this.a = i2 - 1;
                }
                this.b = -1;
                this.c = ((AbstractList) fr2.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    public class b extends fr2<E>.a implements ListIterator<E> {
        public b(int i) {
            super();
            if (i >= 0 && i <= fr2.this.size()) {
                this.a = i;
                return;
            }
            StringBuilder sbA = p12.a("Starting location must be a valid index: [0, ");
            sbA.append(fr2.this.size() - 1);
            sbA.append("]. Index was ");
            sbA.append(i);
            throw new IndexOutOfBoundsException(sbA.toString());
        }

        @Override // java.util.ListIterator
        public final void add(E e) {
            fr2.this.d.b();
            a();
            try {
                int i = this.a;
                fr2.this.add(i, e);
                this.b = -1;
                this.a = i + 1;
                this.c = ((AbstractList) fr2.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.a != 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            a();
            int i = this.a - 1;
            try {
                E e = (E) fr2.this.get(i);
                this.a = i;
                this.b = i;
                return e;
            } catch (IndexOutOfBoundsException unused) {
                a();
                throw new NoSuchElementException(it1.a("Cannot access index less than zero. This was ", i, ". Remember to check hasPrevious() before using previous()."));
            }
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e) {
            fr2.this.d.b();
            if (this.b < 0) {
                throw new IllegalStateException();
            }
            a();
            try {
                fr2.this.set(this.b, e);
                this.c = ((AbstractList) fr2.this).modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    public fr2() {
        this.d = null;
        this.c = null;
        this.e = new ArrayList();
    }

    public static boolean j(Class<?> cls) {
        return gr2.class.isAssignableFrom(cls);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        if (k()) {
            f();
            pz1<E> pz1Var = this.c;
            pz1Var.b(e);
            if (e == null) {
                pz1Var.d(i);
            } else {
                pz1Var.e(i, e);
            }
        } else {
            this.e.add(i, e);
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (k()) {
            f();
            this.c.b.A();
        } else {
            this.e.clear();
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!k()) {
            return this.e.contains(obj);
        }
        this.d.b();
        if ((obj instanceof nr2) && ((nr2) obj).b().c == ck1.a) {
            return false;
        }
        return super.contains(obj);
    }

    public final void f() {
        this.d.b();
    }

    public final boolean g() {
        if (!k()) {
            throw new UnsupportedOperationException("This method is only available in managed mode.");
        }
        f();
        if (this.c.b.w()) {
            return false;
        }
        this.c.b.k();
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        if (!k()) {
            return (E) this.e.get(i);
        }
        f();
        return this.c.c(i);
    }

    public final void h(int i) {
        if (!k()) {
            throw new UnsupportedOperationException("This method is only available in managed mode.");
        }
        f();
        this.c.b.j(i);
        ((AbstractList) this).modCount++;
    }

    public final pz1<E> i(io.realm.a aVar, OsList osList, Class<E> cls, String str) {
        if (cls == null || j(cls)) {
            return new hr2(aVar, osList, cls, str);
        }
        if (cls == String.class) {
            return new rf3(aVar, osList, cls);
        }
        if (cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class) {
            return new xw1(aVar, osList, cls);
        }
        if (cls == Boolean.class) {
            return new kq(aVar, osList, cls);
        }
        if (cls == byte[].class) {
            return new ml(aVar, osList, cls);
        }
        if (cls == Double.class) {
            return new mm0(aVar, osList, cls);
        }
        if (cls == Float.class) {
            return new hz0(aVar, osList, cls);
        }
        if (cls == Date.class) {
            return new pd0(aVar, osList, cls);
        }
        StringBuilder sbA = p12.a("Unexpected value class: ");
        sbA.append(cls.getName());
        throw new IllegalArgumentException(sbA.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return k() ? new a() : super.iterator();
    }

    public final boolean k() {
        return this.d != null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i) {
        E e;
        if (k()) {
            f();
            e = get(i);
            this.c.b.z(i);
        } else {
            e = (E) this.e.remove(i);
        }
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> collection) {
        if (!k() || this.d.N()) {
            return super.removeAll(collection);
        }
        throw new IllegalStateException("Objects can only be removed from inside a write transaction.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        if (!k()) {
            return (E) this.e.set(i, e);
        }
        f();
        pz1<E> pz1Var = this.c;
        pz1Var.b(e);
        E eC = pz1Var.c(i);
        if (e == null) {
            pz1Var.f(i);
            return eC;
        }
        pz1Var.g(i, e);
        return eC;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        if (!k()) {
            return this.e.size();
        }
        f();
        long jK = this.c.b.K();
        if (jK < 2147483647L) {
            return (int) jK;
        }
        return Integer.MAX_VALUE;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (k()) {
            sb.append("RealmList<");
            String str = this.b;
            if (str != null) {
                sb.append(str);
            } else if (j(this.a)) {
                sb.append(this.d.I().d(this.a).h());
            } else {
                Class<E> cls = this.a;
                if (cls == byte[].class) {
                    sb.append(cls.getSimpleName());
                } else {
                    sb.append(cls.getName());
                }
            }
            sb.append(">@[");
            pz1<E> pz1Var = this.c;
            if (!(pz1Var != null && pz1Var.b.x())) {
                sb.append("invalid");
            } else if (j(this.a)) {
                while (i < size()) {
                    sb.append(((nr2) get(i)).b().c.a());
                    sb.append(",");
                    i++;
                }
                if (size() > 0) {
                    sb.setLength(sb.length() - 1);
                }
            } else {
                while (i < size()) {
                    Object obj = get(i);
                    if (obj instanceof byte[]) {
                        sb.append("byte[");
                        sb.append(((byte[]) obj).length);
                        sb.append("]");
                    } else {
                        sb.append(obj);
                    }
                    sb.append(",");
                    i++;
                }
                if (size() > 0) {
                    sb.setLength(sb.length() - 1);
                }
            }
            sb.append("]");
        } else {
            sb.append("RealmList<?>@[");
            int size = size();
            while (i < size) {
                Object obj2 = get(i);
                if (obj2 instanceof gr2) {
                    sb.append(System.identityHashCode(obj2));
                } else if (obj2 instanceof byte[]) {
                    sb.append("byte[");
                    sb.append(((byte[]) obj2).length);
                    sb.append("]");
                } else {
                    sb.append(obj2);
                }
                sb.append(",");
                i++;
            }
            if (size() > 0) {
                sb.setLength(sb.length() - 1);
            }
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i) {
        return k() ? new b(i) : super.listIterator(i);
    }

    public fr2(Class<E> cls, OsList osList, io.realm.a aVar) {
        this.a = cls;
        this.c = i(aVar, osList, cls, null);
        this.d = aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        if (k() && !this.d.N()) {
            throw new IllegalStateException("Objects can only be removed from inside a write transaction.");
        }
        return super.remove(obj);
    }

    public fr2(String str, OsList osList, io.realm.a aVar) {
        this.d = aVar;
        this.b = str;
        this.c = i(aVar, osList, null, str);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        if (k()) {
            f();
            pz1<E> pz1Var = this.c;
            pz1Var.b(e);
            if (e == null) {
                pz1Var.b.g();
            } else {
                pz1Var.a(e);
            }
        } else {
            this.e.add(e);
        }
        ((AbstractList) this).modCount++;
        return true;
    }
}
