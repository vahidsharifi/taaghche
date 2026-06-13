package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import defpackage.fo1;
import defpackage.jk2;
import defpackage.xw2;

/* JADX INFO: loaded from: classes.dex */
public final class i<Z> implements xw2<Z> {
    public final boolean a;
    public final boolean b;
    public final xw2<Z> c;
    public final a d;
    public final fo1 e;
    public int f;
    public boolean g;

    public interface a {
        void a(fo1 fo1Var, i<?> iVar);
    }

    public i(xw2<Z> xw2Var, boolean z, boolean z2, fo1 fo1Var, a aVar) {
        jk2.f(xw2Var);
        this.c = xw2Var;
        this.a = z;
        this.b = z2;
        this.e = fo1Var;
        jk2.f(aVar);
        this.d = aVar;
    }

    public final synchronized void a() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    public final void b() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.a(this.e, this);
        }
    }

    @Override // defpackage.xw2
    @NonNull
    public final Class<Z> c() {
        return this.c.c();
    }

    @Override // defpackage.xw2
    @NonNull
    public final Z get() {
        return this.c.get();
    }

    @Override // defpackage.xw2
    public final int getSize() {
        return this.c.getSize();
    }

    @Override // defpackage.xw2
    public final synchronized void recycle() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
