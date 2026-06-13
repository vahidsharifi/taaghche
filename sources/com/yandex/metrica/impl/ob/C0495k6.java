package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0495k6 {

    @NonNull
    private final C0446i6 a;

    @NonNull
    private final C0470j6 b;

    @NonNull
    private final InterfaceC0876z8 c;

    public C0495k6(@NonNull Context context, @NonNull C0293c4 c0293c4) {
        this(new C0470j6(), new C0446i6(), Ta.a(context).a(c0293c4), "event_hashes");
    }

    @NonNull
    public C0421h6 a() {
        try {
            byte[] bArrA = this.c.a("event_hashes");
            if (U2.a(bArrA)) {
                C0446i6 c0446i6 = this.a;
                this.b.getClass();
                return c0446i6.a(new C0431hg());
            }
            C0446i6 c0446i62 = this.a;
            this.b.getClass();
            return c0446i62.a((C0431hg) AbstractC0339e.a(new C0431hg(), bArrA));
        } catch (Throwable unused) {
            C0446i6 c0446i63 = this.a;
            this.b.getClass();
            return c0446i63.a(new C0431hg());
        }
    }

    @VisibleForTesting
    public C0495k6(@NonNull C0470j6 c0470j6, @NonNull C0446i6 c0446i6, @NonNull InterfaceC0876z8 interfaceC0876z8, @NonNull String str) {
        this.b = c0470j6;
        this.a = c0446i6;
        this.c = interfaceC0876z8;
    }

    public void a(@NonNull C0421h6 c0421h6) {
        InterfaceC0876z8 interfaceC0876z8 = this.c;
        C0470j6 c0470j6 = this.b;
        C0431hg c0431hgB = this.a.b(c0421h6);
        c0470j6.getClass();
        interfaceC0876z8.a("event_hashes", AbstractC0339e.a(c0431hgB));
    }
}
