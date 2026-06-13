package com.yandex.metrica.impl.ob;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.g91;

/* JADX INFO: loaded from: classes2.dex */
public enum Tm {
    LOGIN(FirebaseAnalytics.Event.LOGIN),
    LOGOUT("logout"),
    SWITCH("switch"),
    UPDATE(g91.TYPE_UPDATE);

    private String a;

    Tm(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
