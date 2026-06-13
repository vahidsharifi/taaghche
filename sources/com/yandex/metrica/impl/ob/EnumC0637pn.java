package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC0637pn {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);

    private final int a;

    EnumC0637pn(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    @NonNull
    public static EnumC0637pn a(@Nullable Integer num) {
        if (num != null) {
            EnumC0637pn[] enumC0637pnArrValues = values();
            for (int i = 0; i < 3; i++) {
                EnumC0637pn enumC0637pn = enumC0637pnArrValues[i];
                if (enumC0637pn.a == num.intValue()) {
                    return enumC0637pn;
                }
            }
        }
        return NONE;
    }
}
