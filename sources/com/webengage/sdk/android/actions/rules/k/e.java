package com.webengage.sdk.android.actions.rules.k;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    private String a;
    private int b = Integer.MAX_VALUE;

    public e(String str) {
        this.a = str;
    }

    public abstract Object a(List<Object> list);

    public String a() {
        return this.a;
    }
}
