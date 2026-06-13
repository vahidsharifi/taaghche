package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0310cl<T> {

    @NonNull
    private List<Object> a;

    @NonNull
    private final Zk b;

    public AbstractC0310cl(@Nullable T t, @NonNull Zk zk) {
        this.a = c(t);
        this.b = zk;
    }

    @NonNull
    private List<Object> c(@Nullable T t) {
        Pattern patternCompile;
        Pattern patternCompile2;
        ArrayList arrayList = new ArrayList();
        if (t == null) {
            return arrayList;
        }
        int iB = b(t);
        List<C0437hm> listA = a(t);
        arrayList.add(new Fl(iB));
        for (C0437hm c0437hm : listA) {
            int iOrdinal = c0437hm.a.ordinal();
            InterfaceC0511km xk = null;
            if (iOrdinal == 0) {
                xk = new Xk(c0437hm.b);
            } else if (iOrdinal == 1) {
                xk = new Nk(c0437hm.b);
            } else if (iOrdinal == 2) {
                try {
                    patternCompile = Pattern.compile(c0437hm.b);
                } catch (Throwable unused) {
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    xk = new C0709sl(patternCompile);
                }
            } else if (iOrdinal == 3) {
                try {
                    patternCompile2 = Pattern.compile(c0437hm.b);
                } catch (Throwable unused2) {
                    patternCompile2 = null;
                }
                if (patternCompile2 != null) {
                    xk = new Sk(patternCompile2);
                }
            }
            if (xk != null) {
                arrayList.add(xk);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @NonNull
    public Zk a() {
        return this.b;
    }

    public abstract List<C0437hm> a(@NonNull T t);

    public abstract int b(@NonNull T t);

    @NonNull
    public List<Object> b() {
        return this.a;
    }

    public void d(@Nullable T t) {
        this.b.a();
        this.a = c(t);
    }
}
