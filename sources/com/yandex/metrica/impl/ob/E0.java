package com.yandex.metrica.impl.ob;

import defpackage.ah0;

/* JADX INFO: loaded from: classes2.dex */
public enum E0 {
    UNDEFINED("UNDEFINED"),
    APP("APP"),
    SATELLITE("SATELLITE"),
    RETAIL("RETAIL");

    public static final a g = new a(null);
    private final String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ah0 ah0Var) {
            this();
        }
    }

    E0(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }
}
