package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0695s7 implements InterfaceC0425ha<C0372f7, Mf> {

    @NonNull
    private final C0670r7 a;

    @NonNull
    private final C0720t7 b;

    public C0695s7() {
        this(new C0670r7(new D7()), new C0720t7());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0372f7 a(@NonNull Mf mf) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public C0695s7(@NonNull C0670r7 c0670r7, @NonNull C0720t7 c0720t7) {
        this.a = c0670r7;
        this.b = c0720t7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Mf b(@NonNull C0372f7 c0372f7) {
        Mf mf = new Mf();
        mf.b = this.a.b(c0372f7.a);
        String str = c0372f7.b;
        if (str != null) {
            mf.c = str;
        }
        mf.d = this.b.a(c0372f7.c);
        return mf;
    }
}
