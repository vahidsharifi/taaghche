package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class F7 implements InterfaceC0425ha<C0621p7, Of> {

    @NonNull
    private final E7 a;

    @NonNull
    private final C0670r7 b;

    @NonNull
    private final C0720t7 c;

    @NonNull
    private final B7 d;

    @NonNull
    private final C0845y7 e;

    @NonNull
    private final C0875z7 f;

    public F7() {
        this(new E7(), new C0670r7(new D7()), new C0720t7(), new B7(), new C0845y7(), new C0875z7());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0621p7 a(@NonNull Of of) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public F7(@NonNull E7 e7, @NonNull C0670r7 c0670r7, @NonNull C0720t7 c0720t7, @NonNull B7 b7, @NonNull C0845y7 c0845y7, @NonNull C0875z7 c0875z7) {
        this.b = c0670r7;
        this.a = e7;
        this.c = c0720t7;
        this.d = b7;
        this.e = c0845y7;
        this.f = c0875z7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Of b(@NonNull C0621p7 c0621p7) {
        Of of = new Of();
        C0571n7 c0571n7 = c0621p7.a;
        if (c0571n7 != null) {
            of.b = this.a.b(c0571n7);
        }
        C0347e7 c0347e7 = c0621p7.b;
        if (c0347e7 != null) {
            of.c = this.b.b(c0347e7);
        }
        List<C0521l7> list = c0621p7.c;
        if (list != null) {
            of.f = this.d.b(list);
        }
        String str = c0621p7.g;
        if (str != null) {
            of.d = str;
        }
        of.e = this.c.a(c0621p7.h);
        if (!TextUtils.isEmpty(c0621p7.d)) {
            of.i = this.e.b(c0621p7.d);
        }
        if (!TextUtils.isEmpty(c0621p7.e)) {
            of.j = c0621p7.e.getBytes();
        }
        if (!U2.b(c0621p7.f)) {
            of.k = this.f.a(c0621p7.f);
        }
        return of;
    }
}
