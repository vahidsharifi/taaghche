package com.yandex.metrica.profile;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Kf;

/* JADX INFO: loaded from: classes.dex */
public class UserProfileUpdate<T extends Kf> {

    @NonNull
    public final T a;

    public UserProfileUpdate(@NonNull T t) {
        this.a = t;
    }

    @NonNull
    public T getUserProfileUpdatePatcher() {
        return this.a;
    }
}
