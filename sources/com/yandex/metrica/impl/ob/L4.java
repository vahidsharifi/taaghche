package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class L4 extends A4 {
    public L4(@NonNull Context context, @NonNull C0667r4 c0667r4) {
        super(context, c0667r4);
    }

    @Override // com.yandex.metrica.impl.ob.A4
    public void b(@NonNull C0489k0 c0489k0, @NonNull X3 x3) {
        Boolean bool = x3.b.e;
        Boolean bool2 = Boolean.FALSE;
        if (bool == null) {
            bool = bool2;
        }
        c().a(bool.booleanValue());
        b().a(c0489k0, x3);
    }
}
