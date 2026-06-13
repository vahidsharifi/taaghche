package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class A7 implements InterfaceC0425ha<C0471j7, Pf> {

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

    public A7() {
        this(new E7(), new C0670r7(new D7()), new C0720t7(), new B7(), new C0845y7(), new C0875z7());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0471j7 a(@NonNull Pf pf) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public A7(@NonNull E7 e7, @NonNull C0670r7 c0670r7, @NonNull C0720t7 c0720t7, @NonNull B7 b7, @NonNull C0845y7 c0845y7, @NonNull C0875z7 c0875z7) {
        this.a = e7;
        this.b = c0670r7;
        this.c = c0720t7;
        this.d = b7;
        this.e = c0845y7;
        this.f = c0875z7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Pf b(@NonNull C0471j7 c0471j7) {
        Pf pf = new Pf();
        String str = c0471j7.a;
        String str2 = pf.g;
        if (str == null) {
            str = str2;
        }
        pf.g = str;
        C0621p7 c0621p7 = c0471j7.b;
        if (c0621p7 != null) {
            C0571n7 c0571n7 = c0621p7.a;
            if (c0571n7 != null) {
                pf.b = this.a.b(c0571n7);
            }
            C0347e7 c0347e7 = c0621p7.b;
            if (c0347e7 != null) {
                pf.c = this.b.b(c0347e7);
            }
            List<C0521l7> list = c0621p7.c;
            if (list != null) {
                pf.f = this.d.b(list);
            }
            String str3 = c0621p7.g;
            String str4 = pf.d;
            if (str3 == null) {
                str3 = str4;
            }
            pf.d = str3;
            pf.e = this.c.a(c0621p7.h);
            if (!TextUtils.isEmpty(c0621p7.d)) {
                pf.j = this.e.b(c0621p7.d);
            }
            if (!TextUtils.isEmpty(c0621p7.e)) {
                pf.k = c0621p7.e.getBytes();
            }
            if (!U2.b(c0621p7.f)) {
                pf.l = this.f.a(c0621p7.f);
            }
        }
        return pf;
    }
}
