package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Am extends Dm {
    private static final Am d = new Am("");

    public Am(@Nullable String str) {
        super(str);
    }

    public static Am g() {
        return d;
    }

    @Override // com.yandex.metrica.impl.ob.Co
    public String b() {
        return "AppMetricaInternal";
    }

    @Override // com.yandex.metrica.impl.ob.Co
    public boolean f() {
        super.f();
        return false;
    }

    private Am() {
        this("");
    }
}
