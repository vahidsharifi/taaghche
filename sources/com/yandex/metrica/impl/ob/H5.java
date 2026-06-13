package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class H5 extends AbstractC0693s5 {
    public H5(C0369f4 c0369f4) {
        super(c0369f4);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        if (!TextUtils.isEmpty(c0489k0.o()) && TextUtils.isEmpty(a().h())) {
            a().a(c0489k0.o());
        }
        return false;
    }
}
