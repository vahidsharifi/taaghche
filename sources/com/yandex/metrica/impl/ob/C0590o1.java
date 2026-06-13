package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0590o1 {

    @NonNull
    private final W6 a;

    @NonNull
    private final C0318d3 b;

    @NonNull
    private final K c;

    @NonNull
    private final E d;

    @NonNull
    private final List<F2> e;

    public C0590o1(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(U2.a(21) ? new X6(context) : new Y6(), new C0318d3(context, interfaceExecutorC0786vn), new K(context, interfaceExecutorC0786vn), new E());
    }

    public synchronized void a(@NonNull F2 f2) {
        this.e.add(f2);
    }

    @NonNull
    public K b() {
        return this.c;
    }

    @NonNull
    public W6 c() {
        return this.a;
    }

    @NonNull
    public C0318d3 d() {
        return this.b;
    }

    public synchronized void e() {
        Iterator<F2> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized void f() {
        Iterator<F2> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @NonNull
    public E a() {
        return this.d;
    }

    @VisibleForTesting
    public C0590o1(@NonNull W6 w6, @NonNull C0318d3 c0318d3, @NonNull K k, @NonNull E e) {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.a = w6;
        arrayList.add(w6);
        this.b = c0318d3;
        arrayList.add(c0318d3);
        this.c = k;
        arrayList.add(k);
        this.d = e;
        arrayList.add(e);
    }
}
