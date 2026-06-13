package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class I5 extends AbstractC0693s5 {
    public I5(@NonNull C0369f4 c0369f4) {
        super(c0369f4);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        String strL = c0489k0.l();
        if (TextUtils.isEmpty(strL)) {
            return false;
        }
        a().b(strL);
        return false;
    }
}
