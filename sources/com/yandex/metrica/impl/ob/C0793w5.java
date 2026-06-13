package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0793w5 extends AbstractC0693s5 {

    @NonNull
    private final C0396g6 b;

    public C0793w5(@NonNull C0369f4 c0369f4) {
        this(c0369f4, c0369f4.j());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        if (TextUtils.isEmpty(c0489k0.g())) {
            return false;
        }
        c0489k0.a(this.b.a(c0489k0.g()));
        return false;
    }

    @VisibleForTesting
    public C0793w5(@NonNull C0369f4 c0369f4, @NonNull C0396g6 c0396g6) {
        super(c0369f4);
        this.b = c0396g6;
    }
}
