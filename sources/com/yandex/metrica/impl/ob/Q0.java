package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.R0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q0<T> implements R0.d {

    @NonNull
    public final O<T> a;

    @Nullable
    private R0 b;

    public Q0(long j, long j2) {
        this.a = new O<>(j, j2);
    }

    public abstract long a(@NonNull C0706si c0706si);

    @Nullable
    public T a() {
        R0 r0;
        if (b() && (r0 = this.b) != null) {
            r0.b();
        }
        if (this.a.c()) {
            this.a.a(null);
        }
        return this.a.a();
    }

    public abstract boolean a(@NonNull T t);

    public abstract long b(@NonNull C0706si c0706si);

    public void b(@NonNull T t) {
        if (a(t)) {
            this.a.a(t);
            R0 r0 = this.b;
            if (r0 != null) {
                r0.a();
            }
        }
    }

    public abstract boolean b();

    public void c(@NonNull C0706si c0706si) {
        this.a.a(b(c0706si), a(c0706si));
    }

    public void a(@NonNull R0 r0) {
        this.b = r0;
    }
}
