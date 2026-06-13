package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Y {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Y i;

    @NonNull
    private final Gm a;

    @NonNull
    private final C0738u0 b;

    @NonNull
    private final C0736tn c;

    @NonNull
    private final L1 d;

    @NonNull
    private final C0837y e;

    @NonNull
    private final I2 f;

    @NonNull
    private final C0440i0 g;

    @NonNull
    private final C0812x h;

    private Y() {
        this(new Gm(), new C0837y(), new C0736tn());
    }

    public static Y g() {
        if (i == null) {
            synchronized (Y.class) {
                if (i == null) {
                    i = new Y(new Gm(), new C0837y(), new C0736tn());
                }
            }
        }
        return i;
    }

    @NonNull
    public C0812x a() {
        return this.h;
    }

    @NonNull
    public C0837y b() {
        return this.e;
    }

    @NonNull
    public InterfaceExecutorC0786vn c() {
        return this.c.a();
    }

    @NonNull
    public C0736tn d() {
        return this.c;
    }

    @NonNull
    public C0440i0 e() {
        return this.g;
    }

    @NonNull
    public C0738u0 f() {
        return this.b;
    }

    @NonNull
    public Gm h() {
        return this.a;
    }

    @NonNull
    public L1 i() {
        return this.d;
    }

    @NonNull
    public Km j() {
        return this.a;
    }

    @NonNull
    public I2 k() {
        return this.f;
    }

    private Y(@NonNull Gm gm, @NonNull C0837y c0837y, @NonNull C0736tn c0736tn) {
        this(gm, c0837y, c0736tn, new C0812x(c0837y, c0736tn.a()));
    }

    private Y(@NonNull Gm gm, @NonNull C0837y c0837y, @NonNull C0736tn c0736tn, @NonNull C0812x c0812x) {
        this(gm, new C0738u0(), c0736tn, c0812x, new L1(gm), c0837y, new I2(c0837y, c0736tn.a(), c0812x), new C0440i0(c0837y));
    }

    @VisibleForTesting
    public Y(@NonNull Gm gm, @NonNull C0738u0 c0738u0, @NonNull C0736tn c0736tn, @NonNull C0812x c0812x, @NonNull L1 l1, @NonNull C0837y c0837y, @NonNull I2 i2, @NonNull C0440i0 c0440i0) {
        this.a = gm;
        this.b = c0738u0;
        this.c = c0736tn;
        this.h = c0812x;
        this.d = l1;
        this.e = c0837y;
        this.f = i2;
        this.g = c0440i0;
    }
}
