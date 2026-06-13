package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0828xf;
import com.yandex.metrica.impl.ob.C0853yf;
import com.yandex.metrica.impl.ob.InterfaceC0703sf;
import com.yandex.metrica.impl.ob.Kf;
import com.yandex.metrica.impl.ob.xo;

/* JADX INFO: loaded from: classes2.dex */
public final class CounterAttribute {
    public final C0853yf a;

    public CounterAttribute(@NonNull String str, @NonNull xo<String> xoVar, @NonNull InterfaceC0703sf interfaceC0703sf) {
        this.a = new C0853yf(str, xoVar, interfaceC0703sf);
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withDelta(double d) {
        return new UserProfileUpdate<>(new C0828xf(this.a.a(), d));
    }
}
