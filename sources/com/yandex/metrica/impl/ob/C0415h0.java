package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0415h0<T> {
    private final InterfaceC0340e0<T> a;
    private final InterfaceC0365f0<T> b;
    private final O0 c;
    private final String d;

    @VisibleForTesting
    public C0415h0(InterfaceC0340e0<T> interfaceC0340e0, InterfaceC0365f0<T> interfaceC0365f0, O0 o0, String str) {
        this.a = interfaceC0340e0;
        this.b = interfaceC0365f0;
        this.c = o0;
        this.d = str;
    }

    public final void a(Context context, ContentValues contentValues) {
        try {
            T tInvoke = this.a.invoke(contentValues);
            if (tInvoke != null) {
                this.c.a(context);
                if (this.b.invoke(tInvoke).booleanValue()) {
                    B2.a("Successfully saved " + this.d, new Object[0]);
                } else {
                    B2.b("Did not save " + this.d + " because data is already present", new Object[0]);
                }
            }
        } catch (Throwable th) {
            B2.a(th, "Unexpected error occurred", new Object[0]);
        }
    }
}
