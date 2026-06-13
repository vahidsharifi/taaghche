package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0778vf;
import com.yandex.metrica.impl.ob.C0853yf;
import com.yandex.metrica.impl.ob.Ef;
import com.yandex.metrica.impl.ob.Ff;
import com.yandex.metrica.impl.ob.Hf;
import com.yandex.metrica.impl.ob.InterfaceC0703sf;
import com.yandex.metrica.impl.ob.Kf;
import com.yandex.metrica.impl.ob.Sn;
import com.yandex.metrica.impl.ob.xo;

/* JADX INFO: loaded from: classes.dex */
public class StringAttribute {
    public final Sn<String> a;
    public final C0853yf b;

    public StringAttribute(@NonNull String str, @NonNull Sn<String> sn, @NonNull xo<String> xoVar, @NonNull InterfaceC0703sf interfaceC0703sf) {
        this.b = new C0853yf(str, xoVar, interfaceC0703sf);
        this.a = sn;
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValue(@NonNull String str) {
        return new UserProfileUpdate<>(new Hf(this.b.a(), str, this.a, this.b.b(), new C0778vf(this.b.c())));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueIfUndefined(@NonNull String str) {
        return new UserProfileUpdate<>(new Hf(this.b.a(), str, this.a, this.b.b(), new Ff(this.b.c())));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueReset() {
        return new UserProfileUpdate<>(new Ef(0, this.b.a(), this.b.b(), this.b.c()));
    }
}
