package defpackage;

import io.realm.OrderedRealmCollection;
import io.realm.internal.OsResults;
import io.realm.internal.SortDescriptor;
import io.realm.internal.UncheckedRow;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yc2<E> extends AbstractList<E> implements OrderedRealmCollection<E> {
    public final io.realm.a a;
    public final Class<E> b;
    public final String c;
    public final OsResults d;

    public class a extends OsResults.a<E> {
        public a() {
            super(yc2.this.d);
        }

        @Override // io.realm.internal.OsResults.a
        public final E b(UncheckedRow uncheckedRow) {
            yc2 yc2Var = yc2.this;
            return (E) yc2Var.a.E(yc2Var.b, yc2Var.c, uncheckedRow);
        }
    }

    public class b extends OsResults.b<E> {
        public b(int i) {
            super(yc2.this.d, i);
        }

        @Override // io.realm.internal.OsResults.a
        public final E b(UncheckedRow uncheckedRow) {
            yc2 yc2Var = yc2.this;
            return (E) yc2Var.a.E(yc2Var.b, yc2Var.c, uncheckedRow);
        }
    }

    public yc2(io.realm.a aVar, OsResults osResults, Class<E> cls) {
        this.a = aVar;
        this.d = osResults;
        this.b = cls;
        this.c = null;
    }

    public final boolean a() {
        this.a.b();
        if (size() <= 0) {
            return false;
        }
        this.d.a();
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    public final wr2 b() {
        OsResults osResultsH = this.d.h(SortDescriptor.getInstanceForSort(new f23(this.a.I()), this.d.c, "id", cd3.DESCENDING));
        String str = this.c;
        wr2 wr2Var = str != null ? new wr2(this.a, osResultsH, str) : new wr2(this.a, osResultsH, this.b);
        wr2Var.a.b();
        OsResults osResults = wr2Var.d;
        if (!osResults.d) {
            osResults.notifyChangeListeners(0L);
        }
        return wr2Var;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        wr2 wr2Var = (wr2) this;
        wr2Var.a.b();
        if (!wr2Var.d.d || ((obj instanceof nr2) && ((nr2) obj).b().c == ck1.a)) {
            return false;
        }
        a aVar = new a();
        while (aVar.hasNext()) {
            if (aVar.next().equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        this.a.b();
        return (E) this.a.E(this.b, this.c, this.d.e(i));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return new a();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return new b(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        wr2 wr2Var = (wr2) this;
        wr2Var.a.b();
        if (!wr2Var.d.d) {
            return 0;
        }
        long jG = this.d.g();
        if (jG > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jG;
    }

    @Override // java.util.AbstractList, java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i) {
        return new b(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("This method is not supported by 'RealmResults' or 'OrderedRealmCollectionSnapshot'.");
    }

    public yc2(io.realm.a aVar, OsResults osResults, String str) {
        this.a = aVar;
        this.d = osResults;
        this.b = null;
        this.c = str;
    }
}
