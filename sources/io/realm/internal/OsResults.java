package io.realm.internal;

import defpackage.j72;
import defpackage.jp;
import defpackage.o12;
import defpackage.p12;
import io.realm.internal.ObservableCollection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class OsResults implements j72, ObservableCollection {
    public static final long g = nativeGetFinalizerPtr();
    public final long a;
    public final SharedRealm b;
    public final Table c;
    public boolean d;
    public boolean e = false;
    public final c<ObservableCollection.b> f = new c<>();

    public static abstract class a<T> implements Iterator<T> {
        public OsResults a;
        public int b = -1;

        public a(OsResults osResults) {
            if (osResults.b.isClosed()) {
                throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
            }
            this.a = osResults;
            if (osResults.e) {
                return;
            }
            if (osResults.b.isInTransaction()) {
                this.a = this.a.c();
            } else {
                this.a.b.addIterator(this);
            }
        }

        public final void a() {
            if (this.a == null) {
                throw new ConcurrentModificationException("No outside changes to a Realm is allowed while iterating a living Realm collection.");
            }
        }

        public abstract T b(UncheckedRow uncheckedRow);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            a();
            return ((long) (this.b + 1)) < this.a.g();
        }

        @Override // java.util.Iterator
        public final T next() {
            a();
            int i = this.b + 1;
            this.b = i;
            if (i < this.a.g()) {
                return b(this.a.e(this.b));
            }
            StringBuilder sbA = p12.a("Cannot access index ");
            sbA.append(this.b);
            sbA.append(" when size is ");
            sbA.append(this.a.g());
            sbA.append(". Remember to check hasNext() before using next().");
            throw new NoSuchElementException(sbA.toString());
        }

        @Override // java.util.Iterator
        @Deprecated
        public final void remove() {
            throw new UnsupportedOperationException("remove() is not supported by RealmResults iterators.");
        }
    }

    public static abstract class b<T> extends a<T> implements ListIterator<T> {
        public b(OsResults osResults, int i) {
            super(osResults);
            if (i >= 0 && i <= this.a.g()) {
                this.b = i - 1;
                return;
            }
            StringBuilder sbA = p12.a("Starting location must be a valid index: [0, ");
            sbA.append(this.a.g() - 1);
            sbA.append("]. Yours was ");
            sbA.append(i);
            throw new IndexOutOfBoundsException(sbA.toString());
        }

        @Override // java.util.ListIterator
        @Deprecated
        public final void add(T t) {
            throw new UnsupportedOperationException("Adding an element is not supported. Use Realm.createObject() instead.");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            a();
            return this.b >= 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            a();
            return this.b + 1;
        }

        @Override // java.util.ListIterator
        public final T previous() {
            a();
            try {
                this.b--;
                return b(this.a.e(this.b));
            } catch (IndexOutOfBoundsException unused) {
                throw new NoSuchElementException(o12.a(p12.a("Cannot access index less than zero. This was "), this.b, ". Remember to check hasPrevious() before using previous()."));
            }
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            a();
            return this.b;
        }

        @Override // java.util.ListIterator
        @Deprecated
        public final void set(T t) {
            throw new UnsupportedOperationException("Replacing and element is not supported.");
        }
    }

    public OsResults(SharedRealm sharedRealm, TableQuery tableQuery, SortDescriptor sortDescriptor) {
        tableQuery.x();
        this.a = nativeCreateResults(sharedRealm.getNativePtr(), tableQuery.b, sortDescriptor, null);
        this.b = sharedRealm;
        io.realm.internal.b bVar = sharedRealm.context;
        this.c = tableQuery.a;
        bVar.a(this);
        this.d = false;
    }

    public static OsResults b(SharedRealm sharedRealm, UncheckedRow uncheckedRow, Table table) {
        return new OsResults(sharedRealm, table, nativeCreateResultsFromBacklinks(sharedRealm.getNativePtr(), uncheckedRow.b, table.a, table.i(jp.COL_USER_CATEGORY)), true);
    }

    private static native Object nativeAggregate(long j, long j2, byte b2);

    private static native void nativeClear(long j);

    private static native boolean nativeContains(long j, long j2);

    private static native long nativeCreateResults(long j, long j2, SortDescriptor sortDescriptor, SortDescriptor sortDescriptor2);

    private static native long nativeCreateResultsFromBacklinks(long j, long j2, long j3, long j4);

    private static native long nativeCreateResultsFromList(long j, long j2, SortDescriptor sortDescriptor);

    private static native long nativeCreateSnapshot(long j);

    private static native void nativeDelete(long j, long j2);

    private static native boolean nativeDeleteFirst(long j);

    private static native boolean nativeDeleteLast(long j);

    private static native long nativeDistinct(long j, SortDescriptor sortDescriptor);

    private static native long nativeFirstRow(long j);

    private static native long nativeGetFinalizerPtr();

    private static native byte nativeGetMode(long j);

    private static native long nativeGetRow(long j, int i);

    private static native long nativeIndexOf(long j, long j2);

    private static native boolean nativeIsValid(long j);

    private static native long nativeLastRow(long j);

    private static native long nativeSize(long j);

    private static native long nativeSort(long j, SortDescriptor sortDescriptor);

    private native void nativeStartListening(long j);

    private native void nativeStopListening(long j);

    private static native long nativeWhere(long j);

    public final void a() {
        nativeClear(this.a);
    }

    public final OsResults c() {
        if (this.e) {
            return this;
        }
        OsResults osResults = new OsResults(this.b, this.c, nativeCreateSnapshot(this.a), false);
        osResults.e = true;
        return osResults;
    }

    public final UncheckedRow d() {
        long jNativeFirstRow = nativeFirstRow(this.a);
        if (jNativeFirstRow != 0) {
            return this.c.p(jNativeFirstRow);
        }
        return null;
    }

    public final UncheckedRow e(int i) {
        return this.c.p(nativeGetRow(this.a, i));
    }

    public final UncheckedRow f() {
        long jNativeLastRow = nativeLastRow(this.a);
        if (jNativeLastRow != 0) {
            return this.c.p(jNativeLastRow);
        }
        return null;
    }

    public final long g() {
        return nativeSize(this.a);
    }

    @Override // defpackage.j72
    public final long getNativeFinalizerPtr() {
        return g;
    }

    @Override // defpackage.j72
    public final long getNativePtr() {
        return this.a;
    }

    public final OsResults h(SortDescriptor sortDescriptor) {
        return new OsResults(this.b, this.c, nativeSort(this.a, sortDescriptor), false);
    }

    @Override // io.realm.internal.ObservableCollection
    public final void notifyChangeListeners(long j) {
        if (j == 0 && this.d) {
            return;
        }
        boolean z = this.d;
        this.d = true;
        this.f.b(new ObservableCollection.a((j == 0 || !z) ? null : new OsCollectionChangeSet(j)));
    }

    public OsResults(SharedRealm sharedRealm, Table table, long j, boolean z) {
        this.b = sharedRealm;
        io.realm.internal.b bVar = sharedRealm.context;
        this.c = table;
        this.a = j;
        bVar.a(this);
        this.d = z;
    }
}
