package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.Weak;
import defpackage.us0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import wz1.i;
import wz1.n;

/* JADX INFO: loaded from: classes.dex */
public final class wz1<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    public static final b0<Object, Object, e> j = new a();
    public final transient int a;
    public final transient int b;
    public final transient n<K, V, E, S>[] c;
    public final int d;
    public final us0<Object> e;
    public final transient j<K, V, E, S> f;

    @NullableDecl
    public transient Set<K> g;

    @NullableDecl
    public transient Collection<V> h;

    @NullableDecl
    public transient Set<Map.Entry<K, V>> i;

    /* JADX INFO: loaded from: classes2.dex */
    public class a implements b0<Object, Object, e> {
        @Override // wz1.b0
        public final b0 a(ReferenceQueue<Object> referenceQueue, i iVar) {
            return this;
        }

        @Override // wz1.b0
        public final /* bridge */ /* synthetic */ i b() {
            return null;
        }

        @Override // wz1.b0
        public final void clear() {
        }

        @Override // wz1.b0
        public final Object get() {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface a0<K, V, E extends i<K, V, E>> extends i<K, V, E> {
        b0<K, V, E> b();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class b<K, V> extends g21<K, V> implements Serializable {
        public final p a;
        public final p b;
        public final us0<Object> c;
        public final int d;
        public transient ConcurrentMap<K, V> e;

        public b(p pVar, p pVar2, us0 us0Var, int i, ConcurrentMap concurrentMap) {
            this.a = pVar;
            this.b = pVar2;
            this.c = us0Var;
            this.d = i;
            this.e = concurrentMap;
        }

        @Override // defpackage.h21, defpackage.i21
        public final Object delegate() {
            return this.e;
        }

        @Override // defpackage.h21, defpackage.i21
        public final Map delegate() {
            return this.e;
        }
    }

    public interface b0<K, V, E extends i<K, V, E>> {
        b0<K, V, E> a(ReferenceQueue<V> referenceQueue, E e);

        E b();

        void clear();

        @NullableDecl
        V get();
    }

    public static abstract class c<K, V, E extends i<K, V, E>> implements i<K, V, E> {
        public final K a;
        public final int b;

        @NullableDecl
        public final E c;

        public c(K k, int i, @NullableDecl E e) {
            this.a = k;
            this.b = i;
            this.c = e;
        }

        @Override // wz1.i
        public final E a() {
            return this.c;
        }

        @Override // wz1.i
        public final int c() {
            return this.b;
        }

        @Override // wz1.i
        public final K getKey() {
            return this.a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class c0<K, V, E extends i<K, V, E>> extends WeakReference<V> implements b0<K, V, E> {

        @Weak
        public final E a;

        public c0(ReferenceQueue<V> referenceQueue, V v, E e) {
            super(v, referenceQueue);
            this.a = e;
        }

        @Override // wz1.b0
        public final b0<K, V, E> a(ReferenceQueue<V> referenceQueue, E e) {
            return new c0(referenceQueue, get(), e);
        }

        @Override // wz1.b0
        public final E b() {
            return this.a;
        }
    }

    public static abstract class d<K, V, E extends i<K, V, E>> extends WeakReference<K> implements i<K, V, E> {
        public final int a;

        @NullableDecl
        public final E b;

        public d(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl E e) {
            super(k, referenceQueue);
            this.a = i;
            this.b = e;
        }

        @Override // wz1.i
        public final E a() {
            return this.b;
        }

        @Override // wz1.i
        public final int c() {
            return this.a;
        }

        @Override // wz1.i
        public final K getKey() {
            return get();
        }
    }

    public final class d0 extends defpackage.d0<K, V> {
        public final K a;
        public V b;

        public d0(K k, V v) {
            this.a = k;
            this.b = v;
        }

        @Override // defpackage.d0, java.util.Map.Entry
        public final boolean equals(@NullableDecl Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.a.equals(entry.getKey()) && this.b.equals(entry.getValue());
        }

        @Override // defpackage.d0, java.util.Map.Entry
        public final K getKey() {
            return this.a;
        }

        @Override // defpackage.d0, java.util.Map.Entry
        public final V getValue() {
            return this.b;
        }

        @Override // defpackage.d0, java.util.Map.Entry
        public final int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            V v2 = (V) wz1.this.put(this.a, v);
            this.b = v;
            return v2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class e implements i<Object, Object, e> {
        public e() {
            throw new AssertionError();
        }

        @Override // wz1.i
        public final i a() {
            throw new AssertionError();
        }

        @Override // wz1.i
        public final int c() {
            throw new AssertionError();
        }

        @Override // wz1.i
        public final Object getKey() {
            throw new AssertionError();
        }

        @Override // wz1.i
        public final Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class f extends wz1<K, V, E, S>.h<Map.Entry<K, V>> {
        public f(wz1 wz1Var) {
            super();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return c();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class g extends m<Map.Entry<K, V>> {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            wz1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = wz1.this.get(key)) != null && wz1.this.d().c(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return wz1.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new f(wz1.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && wz1.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return wz1.this.size();
        }
    }

    public abstract class h<T> implements Iterator<T> {
        public int a;
        public int b = -1;

        @NullableDecl
        public n<K, V, E, S> c;

        @NullableDecl
        public AtomicReferenceArray<E> d;

        @NullableDecl
        public E e;

        @NullableDecl
        public wz1<K, V, E, S>.d0 f;

        @NullableDecl
        public wz1<K, V, E, S>.d0 g;

        public h() {
            this.a = wz1.this.c.length - 1;
            a();
        }

        public final void a() {
            this.f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i = this.a;
                if (i < 0) {
                    return;
                }
                n<K, V, E, S>[] nVarArr = wz1.this.c;
                this.a = i - 1;
                n<K, V, E, S> nVar = nVarArr[i];
                this.c = nVar;
                if (nVar.b != 0) {
                    this.d = this.c.e;
                    this.b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        public final boolean b(E e) {
            boolean z;
            try {
                Object key = e.getKey();
                wz1.this.getClass();
                Object value = e.getKey() == null ? null : e.getValue();
                if (value != null) {
                    this.f = new d0(key, value);
                    z = true;
                } else {
                    z = false;
                }
                return z;
            } finally {
                this.c.j();
            }
        }

        public final wz1<K, V, E, S>.d0 c() {
            wz1<K, V, E, S>.d0 d0Var = this.f;
            if (d0Var == null) {
                throw new NoSuchElementException();
            }
            this.g = d0Var;
            a();
            return this.g;
        }

        public final boolean d() {
            E e = this.e;
            if (e == null) {
                return false;
            }
            while (true) {
                this.e = (E) e.a();
                E e2 = this.e;
                if (e2 == null) {
                    return false;
                }
                if (b(e2)) {
                    return true;
                }
                e = this.e;
            }
        }

        public final boolean e() {
            while (true) {
                int i = this.b;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.d;
                this.b = i - 1;
                E e = atomicReferenceArray.get(i);
                this.e = e;
                if (e != null && (b(e) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            b50.d(this.g != null);
            wz1.this.remove(this.g.a);
            this.g = null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface i<K, V, E extends i<K, V, E>> {
        E a();

        int c();

        K getKey();

        V getValue();
    }

    public interface j<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> {
        n a(wz1 wz1Var, int i);

        p b();

        p c();

        E d(S s, E e, @NullableDecl E e2);

        void e(S s, E e, V v);

        E f(S s, K k, int i, @NullableDecl E e);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class k extends wz1<K, V, E, S>.h<K> {
        public k(wz1 wz1Var) {
            super();
        }

        @Override // java.util.Iterator
        public final K next() {
            return c().a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class l extends m<K> {
        public l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            wz1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return wz1.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return wz1.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new k(wz1.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            return wz1.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return wz1.this.size();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class m<E> extends AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            return wz1.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) wz1.a(this).toArray(tArr);
        }
    }

    public static abstract class n<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> extends ReentrantLock {
        public static final /* synthetic */ int g = 0;

        @Weak
        public final wz1<K, V, E, S> a;
        public volatile int b;
        public int c;
        public int d;

        @NullableDecl
        public volatile AtomicReferenceArray<E> e;
        public final AtomicInteger f = new AtomicInteger();

        public n(wz1 wz1Var, int i) {
            this.a = wz1Var;
            AtomicReferenceArray<E> atomicReferenceArray = new AtomicReferenceArray<>(i);
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.d = length;
            if (length == -1) {
                this.d = length + 1;
            }
            this.e = atomicReferenceArray;
        }

        public abstract S E();

        public final void I(E e, V v) {
            this.a.f.e(E(), e, v);
        }

        public final void N() {
            if (tryLock()) {
                try {
                    i();
                } finally {
                    unlock();
                }
            }
        }

        public final <T> void a(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        @GuardedBy("this")
        public final void b(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                i iVar = (i) referencePoll;
                wz1<K, V, E, S> wz1Var = this.a;
                wz1Var.getClass();
                int iC = iVar.c();
                n<K, V, E, S> nVarC = wz1Var.c(iC);
                nVarC.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = nVarC.e;
                    int length = iC & (atomicReferenceArray.length() - 1);
                    E e = atomicReferenceArray.get(length);
                    i iVarA = e;
                    while (true) {
                        if (iVarA == null) {
                            break;
                        }
                        if (iVarA == iVar) {
                            nVarC.c++;
                            i iVarX = nVarC.x(e, iVarA);
                            int i2 = nVarC.b - 1;
                            atomicReferenceArray.set(length, (E) iVarX);
                            nVarC.b = i2;
                            break;
                        }
                        iVarA = iVarA.a();
                    }
                    nVarC.unlock();
                    i++;
                } catch (Throwable th) {
                    nVarC.unlock();
                    throw th;
                }
            } while (i != 16);
        }

        @GuardedBy("this")
        public final void c(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                b0<K, V, E> b0Var = (b0) referencePoll;
                wz1<K, V, E, S> wz1Var = this.a;
                wz1Var.getClass();
                i iVarB = b0Var.b();
                int iC = iVarB.c();
                n<K, V, E, S> nVarC = wz1Var.c(iC);
                Object key = iVarB.getKey();
                nVarC.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = nVarC.e;
                    int length = (atomicReferenceArray.length() - 1) & iC;
                    E e = atomicReferenceArray.get(length);
                    i iVarA = e;
                    while (true) {
                        if (iVarA == null) {
                            break;
                        }
                        Object key2 = iVarA.getKey();
                        if (iVarA.c() != iC || key2 == null || !nVarC.a.e.c(key, key2)) {
                            iVarA = iVarA.a();
                        } else if (((a0) iVarA).b() == b0Var) {
                            nVarC.c++;
                            i iVarX = nVarC.x(e, iVarA);
                            int i2 = nVarC.b - 1;
                            atomicReferenceArray.set(length, (E) iVarX);
                            nVarC.b = i2;
                        }
                    }
                    nVarC.unlock();
                    i++;
                } catch (Throwable th) {
                    nVarC.unlock();
                    throw th;
                }
            } while (i != 16);
        }

        @GuardedBy("this")
        public final void d() {
            AtomicReferenceArray<E> atomicReferenceArray = this.e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.b;
            u13 u13Var = (AtomicReferenceArray<E>) new AtomicReferenceArray(length << 1);
            this.d = (u13Var.length() * 3) / 4;
            int length2 = u13Var.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                E eA = atomicReferenceArray.get(i2);
                if (eA != null) {
                    i iVarA = eA.a();
                    int iC = eA.c() & length2;
                    if (iVarA == null) {
                        u13Var.set(iC, eA);
                    } else {
                        i iVar = eA;
                        while (iVarA != null) {
                            int iC2 = iVarA.c() & length2;
                            if (iC2 != iC) {
                                iVar = iVarA;
                                iC = iC2;
                            }
                            iVarA = iVarA.a();
                        }
                        u13Var.set(iC, iVar);
                        while (eA != iVar) {
                            int iC3 = eA.c() & length2;
                            i iVarD = this.a.f.d(E(), eA, (i) u13Var.get(iC3));
                            if (iVarD != null) {
                                u13Var.set(iC3, iVarD);
                            } else {
                                i--;
                            }
                            eA = eA.a();
                        }
                    }
                }
            }
            this.e = u13Var;
            this.b = i;
        }

        public final E g(Object obj, int i) {
            if (this.b != 0) {
                for (E e = this.e.get((r0.length() - 1) & i); e != null; e = (E) e.a()) {
                    if (e.c() == i) {
                        Object key = e.getKey();
                        if (key == null) {
                            N();
                        } else if (this.a.e.c(obj, key)) {
                            return e;
                        }
                    }
                }
            }
            return null;
        }

        public void h() {
        }

        @GuardedBy("this")
        public void i() {
        }

        public final void j() {
            if ((this.f.incrementAndGet() & 63) == 0) {
                y();
            }
        }

        public final V l(K k, int i, V v, boolean z) {
            lock();
            try {
                y();
                int i2 = this.b + 1;
                if (i2 > this.d) {
                    d();
                    i2 = this.b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.e;
                int length = (atomicReferenceArray.length() - 1) & i;
                E e = atomicReferenceArray.get(length);
                for (i iVarA = e; iVarA != null; iVarA = iVarA.a()) {
                    Object key = iVarA.getKey();
                    if (iVarA.c() == i && key != null && this.a.e.c(k, key)) {
                        V v2 = (V) iVarA.getValue();
                        if (v2 == null) {
                            this.c++;
                            I(iVarA, v);
                            this.b = this.b;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.c++;
                        I(iVarA, v);
                        return v2;
                    }
                }
                this.c++;
                i iVarF = this.a.f.f(E(), k, i, e);
                I(iVarF, v);
                atomicReferenceArray.set(length, (E) iVarF);
                this.b = i2;
                return null;
            } finally {
                unlock();
            }
        }

        @GuardedBy("this")
        public final E x(E e, E e2) {
            int i = this.b;
            E e3 = (E) e2.a();
            while (e != e2) {
                i iVarD = this.a.f.d(E(), e, e3);
                if (iVarD != null) {
                    e3 = (E) iVarD;
                } else {
                    i--;
                }
                e = (E) e.a();
            }
            this.b = i;
            return e3;
        }

        public final void y() {
            if (tryLock()) {
                try {
                    i();
                    this.f.set(0);
                } finally {
                    unlock();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class o<K, V> extends b<K, V> {
        public o(p pVar, p pVar2, us0<Object> us0Var, us0<Object> us0Var2, int i, ConcurrentMap<K, V> concurrentMap) {
            super(pVar, pVar2, us0Var, i, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            int i = objectInputStream.readInt();
            vz1 vz1Var = new vz1();
            int i2 = vz1Var.b;
            fp0.n(i2 == -1, "initial capacity was already set to %s", i2);
            fp0.f(i >= 0);
            vz1Var.b = i;
            vz1Var.d(this.a);
            p pVar = this.b;
            p pVar2 = vz1Var.e;
            fp0.o(pVar2 == null, "Value strength was already set to %s", pVar2);
            pVar.getClass();
            vz1Var.e = pVar;
            if (pVar != p.a) {
                vz1Var.a = true;
            }
            us0<Object> us0Var = this.c;
            us0<Object> us0Var2 = vz1Var.f;
            fp0.o(us0Var2 == null, "key equivalence was already set to %s", us0Var2);
            us0Var.getClass();
            vz1Var.f = us0Var;
            vz1Var.a = true;
            int i3 = this.d;
            int i4 = vz1Var.c;
            fp0.n(i4 == -1, "concurrency level was already set to %s", i4);
            fp0.f(i3 > 0);
            vz1Var.c = i3;
            this.e = vz1Var.c();
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                } else {
                    this.e.put((K) object, (V) objectInputStream.readObject());
                }
            }
        }

        private Object readResolve() {
            return this.e;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeInt(this.e.size());
            for (Map.Entry<K, V> entry : this.e.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class p {
        public static final a a;
        public static final b b;
        public static final /* synthetic */ p[] c;

        public enum a extends p {
            public a() {
                super("STRONG", 0, null);
            }

            @Override // wz1.p
            public final us0<Object> a() {
                return us0.a.a;
            }
        }

        public enum b extends p {
            public b() {
                super("WEAK", 1, null);
            }

            @Override // wz1.p
            public final us0<Object> a() {
                return us0.b.a;
            }
        }

        static {
            a aVar = new a();
            a = aVar;
            b bVar = new b();
            b = bVar;
            c = new p[]{aVar, bVar};
        }

        public p(String str, int i, a aVar) {
        }

        public static p valueOf(String str) {
            return (p) Enum.valueOf(p.class, str);
        }

        public static p[] values() {
            return (p[]) c.clone();
        }

        public abstract us0<Object> a();
    }

    public static final class q<K, V> extends c<K, V, q<K, V>> {

        @NullableDecl
        public volatile V d;

        public static final class a<K, V> implements j<K, V, q<K, V>, r<K, V>> {
            public static final a<?, ?> a = new a<>();

            @Override // wz1.j
            public final n a(wz1 wz1Var, int i) {
                return new r(wz1Var, i);
            }

            @Override // wz1.j
            public final p b() {
                return p.a;
            }

            @Override // wz1.j
            public final p c() {
                return p.a;
            }

            @Override // wz1.j
            public final i d(n nVar, i iVar, @NullableDecl i iVar2) {
                q qVar = (q) iVar;
                q qVar2 = new q(qVar.a, qVar.b, (q) iVar2);
                qVar2.d = qVar.d;
                return qVar2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // wz1.j
            public final void e(n nVar, i iVar, Object obj) {
                ((q) iVar).d = obj;
            }

            @Override // wz1.j
            public final i f(n nVar, Object obj, int i, @NullableDecl i iVar) {
                return new q(obj, i, (q) iVar);
            }
        }

        public q(K k, int i, @NullableDecl q<K, V> qVar) {
            super(k, i, qVar);
            this.d = null;
        }

        @Override // wz1.i
        @NullableDecl
        public final V getValue() {
            return this.d;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class r<K, V> extends n<K, V, q<K, V>, r<K, V>> {
        public r(wz1 wz1Var, int i) {
            super(wz1Var, i);
        }

        @Override // wz1.n
        public final n E() {
            return this;
        }
    }

    public static final class s<K, V> extends c<K, V, s<K, V>> implements a0<K, V, s<K, V>> {
        public volatile b0<K, V, s<K, V>> d;

        public static final class a<K, V> implements j<K, V, s<K, V>, t<K, V>> {
            public static final a<?, ?> a = new a<>();

            @Override // wz1.j
            public final n a(wz1 wz1Var, int i) {
                return new t(wz1Var, i);
            }

            @Override // wz1.j
            public final p b() {
                return p.a;
            }

            @Override // wz1.j
            public final p c() {
                return p.b;
            }

            @Override // wz1.j
            public final i d(n nVar, i iVar, @NullableDecl i iVar2) {
                t tVar = (t) nVar;
                s sVar = (s) iVar;
                s sVar2 = (s) iVar2;
                int i = n.g;
                if (sVar.getValue() == null) {
                    return null;
                }
                ReferenceQueue<V> referenceQueue = tVar.h;
                s sVar3 = new s(sVar.a, sVar.b, sVar2);
                sVar3.d = sVar.d.a(referenceQueue, sVar3);
                return sVar3;
            }

            @Override // wz1.j
            public final void e(n nVar, i iVar, Object obj) {
                s sVar = (s) iVar;
                ReferenceQueue<V> referenceQueue = ((t) nVar).h;
                b0<K, V, s<K, V>> b0Var = sVar.d;
                sVar.d = new c0(referenceQueue, obj, sVar);
                b0Var.clear();
            }

            @Override // wz1.j
            public final i f(n nVar, Object obj, int i, @NullableDecl i iVar) {
                return new s(obj, i, (s) iVar);
            }
        }

        public s(K k, int i, @NullableDecl s<K, V> sVar) {
            super(k, i, sVar);
            b0<Object, Object, e> b0Var = wz1.j;
            this.d = (b0<K, V, s<K, V>>) wz1.j;
        }

        @Override // wz1.a0
        public final b0<K, V, s<K, V>> b() {
            return this.d;
        }

        @Override // wz1.i
        public final V getValue() {
            return this.d.get();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class t<K, V> extends n<K, V, s<K, V>, t<K, V>> {
        public final ReferenceQueue<V> h;

        public t(wz1 wz1Var, int i) {
            super(wz1Var, i);
            this.h = new ReferenceQueue<>();
        }

        @Override // wz1.n
        public final n E() {
            return this;
        }

        @Override // wz1.n
        public final void h() {
            a(this.h);
        }

        @Override // wz1.n
        public final void i() {
            c(this.h);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class u extends wz1<K, V, E, S>.h<V> {
        public u(wz1 wz1Var) {
            super();
        }

        @Override // java.util.Iterator
        public final V next() {
            return c().b;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class v extends AbstractCollection<V> {
        public v() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            wz1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return wz1.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return wz1.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new u(wz1.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return wz1.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final Object[] toArray() {
            return wz1.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) wz1.a(this).toArray(tArr);
        }
    }

    public static final class w<K, V> extends d<K, V, w<K, V>> {

        @NullableDecl
        public volatile V c;

        public static final class a<K, V> implements j<K, V, w<K, V>, x<K, V>> {
            public static final a<?, ?> a = new a<>();

            @Override // wz1.j
            public final n a(wz1 wz1Var, int i) {
                return new x(wz1Var, i);
            }

            @Override // wz1.j
            public final p b() {
                return p.b;
            }

            @Override // wz1.j
            public final p c() {
                return p.a;
            }

            @Override // wz1.j
            public final i d(n nVar, i iVar, @NullableDecl i iVar2) {
                x xVar = (x) nVar;
                w wVar = (w) iVar;
                w wVar2 = (w) iVar2;
                if (wVar.get() == null) {
                    return null;
                }
                w wVar3 = new w(xVar.h, wVar.get(), wVar.a, wVar2);
                wVar3.c = wVar.c;
                return wVar3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // wz1.j
            public final void e(n nVar, i iVar, Object obj) {
                ((w) iVar).c = obj;
            }

            @Override // wz1.j
            public final i f(n nVar, Object obj, int i, @NullableDecl i iVar) {
                return new w(((x) nVar).h, obj, i, (w) iVar);
            }
        }

        public w(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl w<K, V> wVar) {
            super(referenceQueue, k, i, wVar);
            this.c = null;
        }

        @Override // wz1.i
        @NullableDecl
        public final V getValue() {
            return this.c;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class x<K, V> extends n<K, V, w<K, V>, x<K, V>> {
        public final ReferenceQueue<K> h;

        public x(wz1 wz1Var, int i) {
            super(wz1Var, i);
            this.h = new ReferenceQueue<>();
        }

        @Override // wz1.n
        public final n E() {
            return this;
        }

        @Override // wz1.n
        public final void h() {
            a(this.h);
        }

        @Override // wz1.n
        public final void i() {
            b(this.h);
        }
    }

    public static final class y<K, V> extends d<K, V, y<K, V>> implements a0<K, V, y<K, V>> {
        public volatile b0<K, V, y<K, V>> c;

        public static final class a<K, V> implements j<K, V, y<K, V>, z<K, V>> {
            public static final a<?, ?> a = new a<>();

            @Override // wz1.j
            public final n a(wz1 wz1Var, int i) {
                return new z(wz1Var, i);
            }

            @Override // wz1.j
            public final p b() {
                return p.b;
            }

            @Override // wz1.j
            public final p c() {
                return p.b;
            }

            @Override // wz1.j
            public final i d(n nVar, i iVar, @NullableDecl i iVar2) {
                z zVar = (z) nVar;
                y yVar = (y) iVar;
                y yVar2 = (y) iVar2;
                if (yVar.get() == null) {
                    return null;
                }
                int i = n.g;
                if (yVar.getValue() == null) {
                    return null;
                }
                ReferenceQueue<K> referenceQueue = zVar.h;
                ReferenceQueue<V> referenceQueue2 = zVar.i;
                y yVar3 = new y(referenceQueue, yVar.get(), yVar.a, yVar2);
                yVar3.c = yVar.c.a(referenceQueue2, yVar3);
                return yVar3;
            }

            @Override // wz1.j
            public final void e(n nVar, i iVar, Object obj) {
                y yVar = (y) iVar;
                ReferenceQueue<V> referenceQueue = ((z) nVar).i;
                b0<K, V, y<K, V>> b0Var = yVar.c;
                yVar.c = new c0(referenceQueue, obj, yVar);
                b0Var.clear();
            }

            @Override // wz1.j
            public final i f(n nVar, Object obj, int i, @NullableDecl i iVar) {
                return new y(((z) nVar).h, obj, i, (y) iVar);
            }
        }

        public y(ReferenceQueue<K> referenceQueue, K k, int i, @NullableDecl y<K, V> yVar) {
            super(referenceQueue, k, i, yVar);
            b0<Object, Object, e> b0Var = wz1.j;
            this.c = (b0<K, V, y<K, V>>) wz1.j;
        }

        @Override // wz1.a0
        public final b0<K, V, y<K, V>> b() {
            return this.c;
        }

        @Override // wz1.i
        public final V getValue() {
            return this.c.get();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class z<K, V> extends n<K, V, y<K, V>, z<K, V>> {
        public final ReferenceQueue<K> h;
        public final ReferenceQueue<V> i;

        public z(wz1 wz1Var, int i) {
            super(wz1Var, i);
            this.h = new ReferenceQueue<>();
            this.i = new ReferenceQueue<>();
        }

        @Override // wz1.n
        public final n E() {
            return this;
        }

        @Override // wz1.n
        public final void h() {
            a(this.h);
        }

        @Override // wz1.n
        public final void i() {
            b(this.h);
            c(this.i);
        }
    }

    public wz1(vz1 vz1Var, j<K, V, E, S> jVar) {
        int i2 = vz1Var.c;
        this.d = Math.min(i2 == -1 ? 4 : i2, 65536);
        this.e = (us0) c42.a(vz1Var.f, vz1Var.a().a());
        this.f = jVar;
        int i3 = vz1Var.b;
        int iMin = Math.min(i3 == -1 ? 16 : i3, 1073741824);
        int i4 = 0;
        int i5 = 1;
        int i6 = 1;
        int i7 = 0;
        while (i6 < this.d) {
            i7++;
            i6 <<= 1;
        }
        this.b = 32 - i7;
        this.a = i6 - 1;
        this.c = new n[i6];
        int i8 = iMin / i6;
        while (i5 < (i6 * i8 < iMin ? i8 + 1 : i8)) {
            i5 <<= 1;
        }
        while (true) {
            n<K, V, E, S>[] nVarArr = this.c;
            if (i4 >= nVarArr.length) {
                return;
            }
            nVarArr[i4] = this.f.a(this, i5);
            i4++;
        }
    }

    public static ArrayList a(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        im1.a(arrayList, collection.iterator());
        return arrayList;
    }

    public final int b(Object obj) {
        us0<Object> us0Var = this.e;
        us0Var.getClass();
        int iB = obj == null ? 0 : us0Var.b(obj);
        int i2 = iB + ((iB << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = (i5 << 2) + (i5 << 14) + i5;
        return (i6 >>> 16) ^ i6;
    }

    public final n<K, V, E, S> c(int i2) {
        return this.c[(i2 >>> this.b) & this.a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        n<K, V, E, S>[] nVarArr = this.c;
        int length = nVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            n<K, V, E, S> nVar = nVarArr[i2];
            if (nVar.b != 0) {
                nVar.lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = nVar.e;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        atomicReferenceArray.set(i3, null);
                    }
                    nVar.h();
                    nVar.f.set(0);
                    nVar.c++;
                    nVar.b = 0;
                } finally {
                    nVar.unlock();
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@NullableDecl Object obj) {
        i iVarG;
        boolean z2 = false;
        if (obj == null) {
            return false;
        }
        int iB = b(obj);
        n<K, V, E, S> nVarC = c(iB);
        nVarC.getClass();
        try {
            if (nVarC.b != 0 && (iVarG = nVarC.g(obj, iB)) != null) {
                if (iVarG.getValue() != null) {
                    z2 = true;
                }
            }
            return z2;
        } finally {
            nVarC.j();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@NullableDecl Object obj) {
        Object value;
        if (obj == null) {
            return false;
        }
        n<K, V, E, S>[] nVarArr = this.c;
        long j2 = -1;
        int i2 = 0;
        while (i2 < 3) {
            long j3 = 0;
            int length = nVarArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                n<K, V, E, S> nVar = nVarArr[i3];
                int i4 = nVar.b;
                AtomicReferenceArray<E> atomicReferenceArray = nVar.e;
                for (int i5 = 0; i5 < atomicReferenceArray.length(); i5++) {
                    for (E eA = atomicReferenceArray.get(i5); eA != null; eA = eA.a()) {
                        if (eA.getKey() == null || (value = eA.getValue()) == null) {
                            nVar.N();
                            value = null;
                        }
                        if (value != null && d().c(obj, value)) {
                            return true;
                        }
                    }
                }
                j3 += (long) nVar.c;
            }
            if (j3 == j2) {
                return false;
            }
            i2++;
            j2 = j3;
        }
        return false;
    }

    public final us0<Object> d() {
        return this.f.c().a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.i;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.i = gVar;
        return gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(@NullableDecl Object obj) {
        V v2 = null;
        if (obj == null) {
            return null;
        }
        int iB = b(obj);
        n<K, V, E, S> nVarC = c(iB);
        nVarC.getClass();
        try {
            i iVarG = nVarC.g(obj, iB);
            if (iVarG != null && (v2 = (V) iVarG.getValue()) == null) {
                nVarC.N();
            }
            return v2;
        } finally {
            nVarC.j();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        n<K, V, E, S>[] nVarArr = this.c;
        long j2 = 0;
        for (int i2 = 0; i2 < nVarArr.length; i2++) {
            if (nVarArr[i2].b != 0) {
                return false;
            }
            j2 += (long) nVarArr[i2].c;
        }
        if (j2 == 0) {
            return true;
        }
        for (int i3 = 0; i3 < nVarArr.length; i3++) {
            if (nVarArr[i3].b != 0) {
                return false;
            }
            j2 -= (long) nVarArr[i3].c;
        }
        return j2 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.g;
        if (set != null) {
            return set;
        }
        l lVar = new l();
        this.g = lVar;
        return lVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public final V put(K k2, V v2) {
        k2.getClass();
        v2.getClass();
        int iB = b(k2);
        return c(iB).l(k2, iB, v2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public final V putIfAbsent(K k2, V v2) {
        k2.getClass();
        v2.getClass();
        int iB = b(k2);
        return c(iB).l(k2, iB, v2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        r11 = (V) r7.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (r11 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (r7.getValue() != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r1 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        r2.c++;
        r0 = r2.x(r6, r7);
        r1 = r2.b - 1;
        r3.set(r4, (E) r0);
        r2.b = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return r11;
     */
    @Override // java.util.AbstractMap, java.util.Map
    @com.google.errorprone.annotations.CanIgnoreReturnValue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            int r1 = r10.b(r11)
            wz1$n r2 = r10.c(r1)
            r2.lock()
            r2.y()     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.atomic.AtomicReferenceArray<E extends wz1$i<K, V, E>> r3 = r2.e     // Catch: java.lang.Throwable -> L6b
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L6b
            r5 = 1
            int r4 = r4 - r5
            r4 = r4 & r1
            java.lang.Object r6 = r3.get(r4)     // Catch: java.lang.Throwable -> L6b
            wz1$i r6 = (wz1.i) r6     // Catch: java.lang.Throwable -> L6b
            r7 = r6
        L22:
            if (r7 == 0) goto L67
            java.lang.Object r8 = r7.getKey()     // Catch: java.lang.Throwable -> L6b
            int r9 = r7.c()     // Catch: java.lang.Throwable -> L6b
            if (r9 != r1) goto L62
            if (r8 == 0) goto L62
            wz1<K, V, E extends wz1$i<K, V, E>, S extends wz1$n<K, V, E, S>> r9 = r2.a     // Catch: java.lang.Throwable -> L6b
            us0<java.lang.Object> r9 = r9.e     // Catch: java.lang.Throwable -> L6b
            boolean r8 = r9.c(r11, r8)     // Catch: java.lang.Throwable -> L6b
            if (r8 == 0) goto L62
            java.lang.Object r11 = r7.getValue()     // Catch: java.lang.Throwable -> L6b
            if (r11 == 0) goto L41
            goto L4c
        L41:
            java.lang.Object r1 = r7.getValue()     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L49
            r1 = 1
            goto L4a
        L49:
            r1 = 0
        L4a:
            if (r1 == 0) goto L67
        L4c:
            int r0 = r2.c     // Catch: java.lang.Throwable -> L6b
            int r0 = r0 + r5
            r2.c = r0     // Catch: java.lang.Throwable -> L6b
            wz1$i r0 = r2.x(r6, r7)     // Catch: java.lang.Throwable -> L6b
            int r1 = r2.b     // Catch: java.lang.Throwable -> L6b
            int r1 = r1 - r5
            r3.set(r4, r0)     // Catch: java.lang.Throwable -> L6b
            r2.b = r1     // Catch: java.lang.Throwable -> L6b
            r2.unlock()
            r0 = r11
            goto L6a
        L62:
            wz1$i r7 = r7.a()     // Catch: java.lang.Throwable -> L6b
            goto L22
        L67:
            r2.unlock()
        L6a:
            return r0
        L6b:
            r11 = move-exception
            r2.unlock()
            goto L71
        L70:
            throw r11
        L71:
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.remove(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return null;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @com.google.errorprone.annotations.CanIgnoreReturnValue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V replace(K r11, V r12) {
        /*
            r10 = this;
            r11.getClass()
            r12.getClass()
            int r0 = r10.b(r11)
            wz1$n r1 = r10.c(r0)
            r1.lock()
            r1.y()     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.atomic.AtomicReferenceArray<E extends wz1$i<K, V, E>> r2 = r1.e     // Catch: java.lang.Throwable -> L76
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L76
            r4 = 1
            int r3 = r3 - r4
            r3 = r3 & r0
            java.lang.Object r5 = r2.get(r3)     // Catch: java.lang.Throwable -> L76
            wz1$i r5 = (wz1.i) r5     // Catch: java.lang.Throwable -> L76
            r6 = r5
        L24:
            r7 = 0
            if (r6 == 0) goto L72
            java.lang.Object r8 = r6.getKey()     // Catch: java.lang.Throwable -> L76
            int r9 = r6.c()     // Catch: java.lang.Throwable -> L76
            if (r9 != r0) goto L6d
            if (r8 == 0) goto L6d
            wz1<K, V, E extends wz1$i<K, V, E>, S extends wz1$n<K, V, E, S>> r9 = r1.a     // Catch: java.lang.Throwable -> L76
            us0<java.lang.Object> r9 = r9.e     // Catch: java.lang.Throwable -> L76
            boolean r8 = r9.c(r11, r8)     // Catch: java.lang.Throwable -> L76
            if (r8 == 0) goto L6d
            java.lang.Object r11 = r6.getValue()     // Catch: java.lang.Throwable -> L76
            if (r11 != 0) goto L60
            java.lang.Object r11 = r6.getValue()     // Catch: java.lang.Throwable -> L76
            if (r11 != 0) goto L4b
            r11 = 1
            goto L4c
        L4b:
            r11 = 0
        L4c:
            if (r11 == 0) goto L72
            int r11 = r1.c     // Catch: java.lang.Throwable -> L76
            int r11 = r11 + r4
            r1.c = r11     // Catch: java.lang.Throwable -> L76
            wz1$i r11 = r1.x(r5, r6)     // Catch: java.lang.Throwable -> L76
            int r12 = r1.b     // Catch: java.lang.Throwable -> L76
            int r12 = r12 - r4
            r2.set(r3, r11)     // Catch: java.lang.Throwable -> L76
            r1.b = r12     // Catch: java.lang.Throwable -> L76
            goto L72
        L60:
            int r0 = r1.c     // Catch: java.lang.Throwable -> L76
            int r0 = r0 + r4
            r1.c = r0     // Catch: java.lang.Throwable -> L76
            r1.I(r6, r12)     // Catch: java.lang.Throwable -> L76
            r1.unlock()
            r7 = r11
            goto L75
        L6d:
            wz1$i r6 = r6.a()     // Catch: java.lang.Throwable -> L76
            goto L24
        L72:
            r1.unlock()
        L75:
            return r7
        L76:
            r11 = move-exception
            r1.unlock()
            goto L7c
        L7b:
            throw r11
        L7c:
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.replace(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j2 = 0;
        for (n<K, V, E, S> nVar : this.c) {
            j2 += (long) nVar.b;
        }
        return bk1.n(j2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.h;
        if (collection != null) {
            return collection;
        }
        v vVar = new v();
        this.h = vVar;
        return vVar;
    }

    public Object writeReplace() {
        return new o(this.f.b(), this.f.c(), this.e, this.f.c().a(), this.d, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (r2.a.d().c(r12, r7.getValue()) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r7.getValue() != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r11 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        r2.c++;
        r11 = r2.x(r6, r7);
        r12 = r2.b - 1;
        r3.set(r4, (E) r11);
        r2.b = r12;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @com.google.errorprone.annotations.CanIgnoreReturnValue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object r11, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L7a
            if (r12 != 0) goto L7
            goto L7a
        L7:
            int r1 = r10.b(r11)
            wz1$n r2 = r10.c(r1)
            r2.lock()
            r2.y()     // Catch: java.lang.Throwable -> L75
            java.util.concurrent.atomic.AtomicReferenceArray<E extends wz1$i<K, V, E>> r3 = r2.e     // Catch: java.lang.Throwable -> L75
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L75
            r5 = 1
            int r4 = r4 - r5
            r4 = r4 & r1
            java.lang.Object r6 = r3.get(r4)     // Catch: java.lang.Throwable -> L75
            wz1$i r6 = (wz1.i) r6     // Catch: java.lang.Throwable -> L75
            r7 = r6
        L25:
            if (r7 == 0) goto L71
            java.lang.Object r8 = r7.getKey()     // Catch: java.lang.Throwable -> L75
            int r9 = r7.c()     // Catch: java.lang.Throwable -> L75
            if (r9 != r1) goto L6c
            if (r8 == 0) goto L6c
            wz1<K, V, E extends wz1$i<K, V, E>, S extends wz1$n<K, V, E, S>> r9 = r2.a     // Catch: java.lang.Throwable -> L75
            us0<java.lang.Object> r9 = r9.e     // Catch: java.lang.Throwable -> L75
            boolean r8 = r9.c(r11, r8)     // Catch: java.lang.Throwable -> L75
            if (r8 == 0) goto L6c
            java.lang.Object r11 = r7.getValue()     // Catch: java.lang.Throwable -> L75
            wz1<K, V, E extends wz1$i<K, V, E>, S extends wz1$n<K, V, E, S>> r1 = r2.a     // Catch: java.lang.Throwable -> L75
            us0 r1 = r1.d()     // Catch: java.lang.Throwable -> L75
            boolean r11 = r1.c(r12, r11)     // Catch: java.lang.Throwable -> L75
            if (r11 == 0) goto L4f
            r0 = 1
            goto L5a
        L4f:
            java.lang.Object r11 = r7.getValue()     // Catch: java.lang.Throwable -> L75
            if (r11 != 0) goto L57
            r11 = 1
            goto L58
        L57:
            r11 = 0
        L58:
            if (r11 == 0) goto L71
        L5a:
            int r11 = r2.c     // Catch: java.lang.Throwable -> L75
            int r11 = r11 + r5
            r2.c = r11     // Catch: java.lang.Throwable -> L75
            wz1$i r11 = r2.x(r6, r7)     // Catch: java.lang.Throwable -> L75
            int r12 = r2.b     // Catch: java.lang.Throwable -> L75
            int r12 = r12 - r5
            r3.set(r4, r11)     // Catch: java.lang.Throwable -> L75
            r2.b = r12     // Catch: java.lang.Throwable -> L75
            goto L71
        L6c:
            wz1$i r7 = r7.a()     // Catch: java.lang.Throwable -> L75
            goto L25
        L71:
            r2.unlock()
            return r0
        L75:
            r11 = move-exception
            r2.unlock()
            throw r11
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.remove(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public final boolean replace(K k2, @NullableDecl V v2, V v3) {
        k2.getClass();
        v3.getClass();
        if (v2 == null) {
            return false;
        }
        int iB = b(k2);
        n<K, V, E, S> nVarC = c(iB);
        nVarC.lock();
        try {
            nVarC.y();
            AtomicReferenceArray<E> atomicReferenceArray = nVarC.e;
            int length = (atomicReferenceArray.length() - 1) & iB;
            E e2 = atomicReferenceArray.get(length);
            i iVarA = e2;
            while (true) {
                if (iVarA == null) {
                    break;
                }
                Object key = iVarA.getKey();
                if (iVarA.c() == iB && key != null && nVarC.a.e.c(k2, key)) {
                    Object value = iVarA.getValue();
                    if (value == null) {
                        if (iVarA.getValue() == null) {
                            nVarC.c++;
                            i iVarX = nVarC.x(e2, iVarA);
                            int i2 = nVarC.b - 1;
                            atomicReferenceArray.set(length, (E) iVarX);
                            nVarC.b = i2;
                        }
                    } else if (nVarC.a.d().c(v2, value)) {
                        nVarC.c++;
                        nVarC.I(iVarA, v3);
                        nVarC.unlock();
                        return true;
                    }
                } else {
                    iVarA = iVarA.a();
                }
            }
            return false;
        } finally {
            nVarC.unlock();
        }
    }
}
