package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0351eb {

    @NonNull
    private final Context a;

    @NonNull
    private final String b;

    @NonNull
    private final InterfaceC0376fb c;

    @NonNull
    private final InterfaceC0238a1 d;

    @NonNull
    private final Rm e;

    @NonNull
    private final R2 f;

    public C0351eb(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0376fb interfaceC0376fb, @NonNull InterfaceC0238a1 interfaceC0238a1) {
        this(context, str, interfaceC0376fb, interfaceC0238a1, new Qm(), new R2());
    }

    public boolean a(@Nullable Za za) {
        long jB = this.e.b();
        if (za == null) {
            return false;
        }
        boolean z = true;
        boolean z2 = jB <= za.a;
        if (!z2) {
            z = z2;
        } else if (this.d.a() + jB > za.a) {
            z = false;
        }
        if (z) {
            return this.f.b(this.c.a(new G9(Ta.a(this.a).g())), za.b, defpackage.h0.a(new StringBuilder(), this.b, " diagnostics event"));
        }
        return false;
    }

    @VisibleForTesting
    public C0351eb(@NonNull Context context, @NonNull String str, @NonNull InterfaceC0376fb interfaceC0376fb, @NonNull InterfaceC0238a1 interfaceC0238a1, @NonNull Rm rm, @NonNull R2 r2) {
        this.a = context;
        this.b = str;
        this.c = interfaceC0376fb;
        this.d = interfaceC0238a1;
        this.e = rm;
        this.f = r2;
    }
}
