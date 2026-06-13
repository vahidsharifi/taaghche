package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0300cb<T> {

    @NonNull
    private final Context a;

    @NonNull
    private final String b;

    @NonNull
    private final InterfaceC0274bb<T> c;

    @NonNull
    private final Ym<C0248ab, Za> d;

    @NonNull
    private final InterfaceC0376fb e;

    @NonNull
    private final C0351eb f;

    @NonNull
    private final W0 g;

    @NonNull
    private final Rm h;

    public C0300cb(@NonNull Context context, @NonNull InterfaceC0238a1 interfaceC0238a1, @NonNull String str, @NonNull InterfaceC0274bb<T> interfaceC0274bb, @NonNull Ym<C0248ab, Za> ym, @NonNull InterfaceC0376fb interfaceC0376fb) {
        this(context, str, interfaceC0274bb, ym, interfaceC0376fb, new C0351eb(context, str, interfaceC0376fb, interfaceC0238a1), Rh.a(), new Qm());
    }

    public synchronized void a(@Nullable T t, @NonNull C0248ab c0248ab) {
        if (this.f.a(this.d.a(c0248ab))) {
            this.g.a(this.b, this.c.a(t));
            this.e.a(new G9(Ta.a(this.a).g()), this.h.b());
        }
    }

    public C0300cb(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0274bb<T> interfaceC0274bb, @NonNull Ym<C0248ab, Za> ym, @NonNull InterfaceC0376fb interfaceC0376fb, @NonNull C0351eb c0351eb, @NonNull W0 w0, @NonNull Rm rm) {
        this.a = context;
        this.b = str;
        this.c = interfaceC0274bb;
        this.d = ym;
        this.e = interfaceC0376fb;
        this.f = c0351eb;
        this.g = w0;
        this.h = rm;
    }
}
