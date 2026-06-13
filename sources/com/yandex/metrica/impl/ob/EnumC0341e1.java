package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC0341e1 {
    OK("OK"),
    IDENTIFIER_PROVIDER_UNAVAILABLE("IDENTIFIER_PROVIDER_UNAVAILABLE"),
    INVALID_ADV_ID("INVALID_ADV_ID"),
    NO_STARTUP("NO_STARTUP"),
    FEATURE_DISABLED("FEATURE_DISABLED"),
    UNKNOWN("UNKNOWN");

    private final String a;

    EnumC0341e1(String str) {
        this.a = str;
    }

    public String a() {
        return this.a;
    }

    @NonNull
    public static EnumC0341e1 a(@Nullable String str) {
        EnumC0341e1[] enumC0341e1ArrValues = values();
        for (int i = 0; i < 6; i++) {
            EnumC0341e1 enumC0341e1 = enumC0341e1ArrValues[i];
            if (enumC0341e1.a.equals(str)) {
                return enumC0341e1;
            }
        }
        return UNKNOWN;
    }
}
