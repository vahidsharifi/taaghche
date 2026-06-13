package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0753uf;
import com.yandex.metrica.impl.ob.C0778vf;
import com.yandex.metrica.impl.ob.C0853yf;
import com.yandex.metrica.impl.ob.Ef;
import com.yandex.metrica.impl.ob.Ff;
import com.yandex.metrica.impl.ob.InterfaceC0703sf;
import com.yandex.metrica.impl.ob.Kf;
import com.yandex.metrica.impl.ob.xo;

/* JADX INFO: loaded from: classes.dex */
public class BooleanAttribute {
    public final C0853yf a;

    public BooleanAttribute(@NonNull String str, @NonNull xo<String> xoVar, @NonNull InterfaceC0703sf interfaceC0703sf) {
        this.a = new C0853yf(str, xoVar, interfaceC0703sf);
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValue(boolean z) {
        return new UserProfileUpdate<>(new C0753uf(this.a.a(), z, this.a.b(), new C0778vf(this.a.c())));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueIfUndefined(boolean z) {
        return new UserProfileUpdate<>(new C0753uf(this.a.a(), z, this.a.b(), new Ff(this.a.c())));
    }

    @NonNull
    public UserProfileUpdate<? extends Kf> withValueReset() {
        return new UserProfileUpdate<>(new Ef(3, this.a.a(), this.a.b(), this.a.c()));
    }
}
