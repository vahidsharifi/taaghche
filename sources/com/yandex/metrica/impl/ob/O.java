package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0580ng;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class O<T> {
    public static final C0580ng.c e = new C0580ng.c();
    private volatile long a;
    private volatile long b;
    private long c = 0;

    @Nullable
    private T d = null;

    public O(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Nullable
    public T a() {
        return this.d;
    }

    public final boolean b() {
        return this.d == null;
    }

    public final boolean c() {
        if (this.c == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        return jCurrentTimeMillis > this.b || jCurrentTimeMillis < 0;
    }

    public final boolean d() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        return jCurrentTimeMillis > this.a || jCurrentTimeMillis < 0;
    }

    public String toString() {
        StringBuilder sbA = p12.a("CachedData{refreshTime=");
        sbA.append(this.a);
        sbA.append(", mCachedTime=");
        sbA.append(this.c);
        sbA.append(", expiryTime=");
        sbA.append(this.b);
        sbA.append(", mCachedData=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }

    public void a(@Nullable T t) {
        this.d = t;
        this.c = System.currentTimeMillis();
    }

    public void a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
