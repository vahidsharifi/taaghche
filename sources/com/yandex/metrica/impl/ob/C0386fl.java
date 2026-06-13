package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0386fl {

    @NonNull
    private final C0361el a;

    @NonNull
    private final C0361el b;

    @NonNull
    private final C0361el c;

    @NonNull
    private final C0361el d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fl$a */
    public static class a {
    }

    public C0386fl(@NonNull C0336dl c0336dl, @NonNull Ll ll) {
        this(new C0361el(c0336dl.c(), a(ll.e)), new C0361el(c0336dl.b(), a(ll.f)), new C0361el(c0336dl.d(), a(ll.h)), new C0361el(c0336dl.a(), a(ll.g)));
    }

    @NonNull
    public C0361el a() {
        return this.d;
    }

    @NonNull
    public C0361el b() {
        return this.b;
    }

    @NonNull
    public C0361el c() {
        return this.a;
    }

    @NonNull
    public C0361el d() {
        return this.c;
    }

    private static int a(@Nullable Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @VisibleForTesting
    public C0386fl(@NonNull C0361el c0361el, @NonNull C0361el c0361el2, @NonNull C0361el c0361el3, @NonNull C0361el c0361el4) {
        this.a = c0361el;
        this.b = c0361el2;
        this.c = c0361el3;
        this.d = c0361el4;
    }
}
