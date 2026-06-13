package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Lj implements Fj {

    @NonNull
    private final I9 a;

    public Lj(@NonNull I9 i9) {
        this.a = i9;
    }

    @Override // com.yandex.metrica.impl.ob.Fj
    @Nullable
    public String a() {
        C0391g1 c0391g1U = this.a.u();
        String str = !TextUtils.isEmpty(c0391g1U.a) ? c0391g1U.a : null;
        if (str != null) {
            return str;
        }
        String strN = this.a.n(null);
        return !TextUtils.isEmpty(strN) ? strN : str;
    }
}
