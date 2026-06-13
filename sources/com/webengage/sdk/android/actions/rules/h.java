package com.webengage.sdk.android.actions.rules;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static RuleExecutor a;
    public static RuleExecutor b;

    public static RuleExecutor a() {
        if (b == null) {
            b = new j();
        }
        return b;
    }

    public static RuleExecutor b() {
        if (a == null) {
            synchronized (h.class) {
                if (a == null) {
                    a = new i();
                }
            }
        }
        return a;
    }
}
