package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Af;
import com.yandex.metrica.impl.ob.C0778vf;
import com.yandex.metrica.impl.ob.C0853yf;
import com.yandex.metrica.impl.ob.C0883zf;
import com.yandex.metrica.impl.ob.Cf;
import com.yandex.metrica.impl.ob.Ef;
import com.yandex.metrica.impl.ob.Ff;
import com.yandex.metrica.impl.ob.InterfaceC0703sf;
import com.yandex.metrica.impl.ob.Jn;
import com.yandex.metrica.impl.ob.Kf;
import com.yandex.metrica.impl.ob.xo;

/* JADX INFO: loaded from: classes.dex */
public final class NumberAttribute {
    public final C0853yf a;

    public NumberAttribute(@NonNull String str, @NonNull xo<String> xoVar, @NonNull InterfaceC0703sf interfaceC0703sf) {
        this.a = new C0853yf(str, xoVar, interfaceC0703sf);
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValue(double d) {
        return new UserProfileUpdate<>(new Cf(this.a.a(), d, new C0883zf(), new C0778vf(new Af(new Jn(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueIfUndefined(double d) {
        return new UserProfileUpdate<>(new Cf(this.a.a(), d, new C0883zf(), new Ff(new Af(new Jn(100)))));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueReset() {
        return new UserProfileUpdate<>(new Ef(1, this.a.a(), new C0883zf(), new Af(new Jn(100))));
    }
}
