package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0336dl {

    @NonNull
    private final C0864yl a;

    @NonNull
    private final Ol b;

    @NonNull
    private final Ol c;

    @NonNull
    private final Ol d;

    public C0336dl(@Nullable Ll ll) {
        this(new C0864yl(ll == null ? null : ll.e), new Ol(ll == null ? null : ll.f), new Ol(ll == null ? null : ll.h), new Ol(ll != null ? ll.g : null));
    }

    public void a(@NonNull Ll ll) {
        this.a.d(ll.e);
        this.b.d(ll.f);
        this.c.d(ll.h);
        this.d.d(ll.g);
    }

    @NonNull
    public AbstractC0310cl<?> b() {
        return this.b;
    }

    @NonNull
    public AbstractC0310cl<?> c() {
        return this.a;
    }

    @NonNull
    public AbstractC0310cl<?> d() {
        return this.c;
    }

    @NonNull
    public synchronized AbstractC0310cl<?> a() {
        return this.d;
    }

    @VisibleForTesting
    public C0336dl(@NonNull C0864yl c0864yl, @NonNull Ol ol, @NonNull Ol ol2, @NonNull Ol ol3) {
        this.a = c0864yl;
        this.b = ol;
        this.c = ol2;
        this.d = ol3;
    }
}
