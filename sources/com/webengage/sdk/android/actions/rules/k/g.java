package com.webengage.sdk.android.actions.rules.k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    private String a;
    public int b;
    public boolean c;

    public g(String str, int i) {
        this(str, i, true);
    }

    public g(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public abstract Object a(Object obj, Object obj2);

    public String a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }
}
