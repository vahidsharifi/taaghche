package com.webengage.sdk.android;

import com.webengage.sdk.android.c0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {
    public static final g0 a;
    public static final g0 b;
    public static final g0 c;
    public static final g0 d;
    public static final g0 e;
    public static final g0 f;
    public static final g0 g;
    public static final g0 h;
    public static final g0 i;
    public static final g0 j;
    public static final g0 k;
    public static final g0 l;
    public static final g0 m;
    public static final g0 n;
    public static final g0 o;
    private static final /* synthetic */ g0[] p;
    public c0.a[] q;

    static {
        c0.a aVar = com.webengage.sdk.android.actions.rules.b.b;
        c0.a aVar2 = com.webengage.sdk.android.w0.b.b.c;
        g0 g0Var = new g0("BOOT_UP", 0, new c0.a[]{com.webengage.sdk.android.actions.database.b.b, aVar, aVar2});
        a = g0Var;
        c0.a aVar3 = com.webengage.sdk.android.actions.render.n.b;
        c0.a aVar4 = com.webengage.sdk.android.actions.database.g.b;
        c0.a aVar5 = com.webengage.sdk.android.actions.rules.g.b;
        c0.a aVar6 = com.webengage.sdk.android.actions.database.q.c;
        g0 g0Var2 = new g0("EVENT", 1, new c0.a[]{aVar3, aVar4, aVar5, aVar2, aVar6});
        b = g0Var2;
        g0 g0Var3 = new g0("GCM_MESSAGE", 2, new c0.a[]{aVar4, aVar3});
        c = g0Var3;
        g0 g0Var4 = new g0("CONFIG_REFRESH", 3, new c0.a[]{aVar});
        d = g0Var4;
        g0 g0Var5 = new g0("SYNC_TO_SERVER", 4, new c0.a[]{com.webengage.sdk.android.actions.database.v.b});
        e = g0Var5;
        g0 g0Var6 = new g0("DEEPLINK", 5, new c0.a[]{com.webengage.sdk.android.w0.a.b.b});
        f = g0Var6;
        g0 g0Var7 = new g0("EXCEPTION", 6, new c0.a[]{com.webengage.sdk.android.actions.exception.b.b});
        g = g0Var7;
        g0 g0Var8 = new g0("INTERNAL_EVENT", 7, new c0.a[]{aVar3, aVar4, aVar5});
        h = g0Var8;
        g0 g0Var9 = new g0("DATA", 8, new c0.a[]{aVar4});
        i = g0Var9;
        g0 g0Var10 = new g0("RENDER", 9, new c0.a[]{aVar3});
        j = g0Var10;
        g0 g0Var11 = new g0("RULE_EXECUTION", 10, new c0.a[]{aVar5});
        k = g0Var11;
        g0 g0Var12 = new g0("FETCH_PROFILE", 11, new c0.a[]{com.webengage.sdk.android.actions.database.a0.b});
        l = g0Var12;
        g0 g0Var13 = new g0("JOURNEY_CONTEXT", 12, new c0.a[]{com.webengage.sdk.android.actions.database.l.b});
        m = g0Var13;
        g0 g0Var14 = new g0("REPORT", 13, new c0.a[]{aVar6});
        n = g0Var14;
        g0 g0Var15 = new g0("AMPLIFY", 14, new c0.a[]{b.b});
        o = g0Var15;
        p = new g0[]{g0Var, g0Var2, g0Var3, g0Var4, g0Var5, g0Var6, g0Var7, g0Var8, g0Var9, g0Var10, g0Var11, g0Var12, g0Var13, g0Var14, g0Var15};
    }

    private g0(String str, int i2, c0.a[] aVarArr) {
        this.q = aVarArr;
    }

    public static g0 valueOf(String str) {
        return (g0) Enum.valueOf(g0.class, str);
    }

    public static g0[] values() {
        return (g0[]) p.clone();
    }

    public c0.a[] a() {
        return this.q;
    }
}
