package com.webengage.sdk.android;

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
public final class n0 {
    public static final n0 A;
    public static final n0 B;
    public static final n0 C;
    public static final n0 D;
    public static final n0 E;
    public static final n0 F;
    public static final n0 G;
    public static final n0 H;
    private static final /* synthetic */ n0[] I;
    public static final n0 a;
    public static final n0 b;
    public static final n0 c;
    public static final n0 d;
    public static final n0 e;
    public static final n0 f;
    public static final n0 g;
    public static final n0 h;
    public static final n0 i;
    public static final n0 j;
    public static final n0 k;
    public static final n0 l;
    public static final n0 m;
    public static final n0 n;
    public static final n0 o;
    public static final n0 p;
    public static final n0 q;
    public static final n0 r;
    public static final n0 s;
    public static final n0 t;
    public static final n0 u;
    public static final n0 v;
    public static final n0 w;
    public static final n0 x;
    public static final n0 y;
    public static final n0 z;
    private com.webengage.sdk.android.actions.database.o J;

    static {
        com.webengage.sdk.android.actions.database.o oVar = com.webengage.sdk.android.actions.database.o.FORCE_UPDATE;
        n0 n0Var = new n0("FIRST_NAME", 0, oVar);
        a = n0Var;
        n0 n0Var2 = new n0("LAST_NAME", 1, oVar);
        b = n0Var2;
        n0 n0Var3 = new n0("EMAIL", 2, oVar);
        c = n0Var3;
        n0 n0Var4 = new n0("HASHED_EMAIL", 3, oVar);
        d = n0Var4;
        n0 n0Var5 = new n0("BIRTH_DATE", 4, oVar);
        e = n0Var5;
        n0 n0Var6 = new n0("GENDER", 5, oVar);
        f = n0Var6;
        n0 n0Var7 = new n0("PHONE", 6, oVar);
        g = n0Var7;
        n0 n0Var8 = new n0("HASHED_PHONE", 7, oVar);
        h = n0Var8;
        n0 n0Var9 = new n0("COMPANY", 8, oVar);
        i = n0Var9;
        n0 n0Var10 = new n0("TIME_SPENT", 9, oVar);
        j = n0Var10;
        n0 n0Var11 = new n0("PUSH_OPT_IN", 10, oVar);
        k = n0Var11;
        n0 n0Var12 = new n0("SMS_OPT_IN", 11, oVar);
        l = n0Var12;
        n0 n0Var13 = new n0("EMAIL_OPT_IN", 12, oVar);
        m = n0Var13;
        n0 n0Var14 = new n0("WHATSAPP_OPT_IN", 13, oVar);
        n = n0Var14;
        n0 n0Var15 = new n0("LATITUDE", 14, oVar);
        o = n0Var15;
        n0 n0Var16 = new n0("LONGITUDE", 15, oVar);
        p = n0Var16;
        n0 n0Var17 = new n0("CITY", 16, oVar);
        q = n0Var17;
        n0 n0Var18 = new n0("COUNTRY", 17, oVar);
        r = n0Var18;
        n0 n0Var19 = new n0("REGION", 18, oVar);
        s = n0Var19;
        n0 n0Var20 = new n0("POSTAL_CODE", 19, oVar);
        t = n0Var20;
        n0 n0Var21 = new n0("LOCALITY", 20, oVar);
        u = n0Var21;
        n0 n0Var22 = new n0("LAST_LOGGED_IN", 21, oVar);
        v = n0Var22;
        n0 n0Var23 = new n0("FIRST_LOGGED_IN", 22, oVar);
        w = n0Var23;
        n0 n0Var24 = new n0("LAST_SEEN", 23, oVar);
        x = n0Var24;
        n0 n0Var25 = new n0("CREATED_AT", 24, oVar);
        y = n0Var25;
        n0 n0Var26 = new n0("REFERRER_TYPE", 25, oVar);
        z = n0Var26;
        n0 n0Var27 = new n0("SESSION_COUNT", 26, oVar);
        A = n0Var27;
        n0 n0Var28 = new n0("CAMPAIGN_ID", 27, oVar);
        B = n0Var28;
        n0 n0Var29 = new n0("CAMPAIGN_SOURCE", 28, oVar);
        C = n0Var29;
        n0 n0Var30 = new n0("CAMPAIGN_MEDIUM", 29, oVar);
        D = n0Var30;
        n0 n0Var31 = new n0("CAMPAIGN_TERM", 30, oVar);
        E = n0Var31;
        n0 n0Var32 = new n0("CAMPAIGN_CONTENT", 31, oVar);
        F = n0Var32;
        n0 n0Var33 = new n0("CAMPAIGN_GCLID", 32, oVar);
        G = n0Var33;
        n0 n0Var34 = new n0("REFERRER", 33, oVar);
        H = n0Var34;
        I = new n0[]{n0Var, n0Var2, n0Var3, n0Var4, n0Var5, n0Var6, n0Var7, n0Var8, n0Var9, n0Var10, n0Var11, n0Var12, n0Var13, n0Var14, n0Var15, n0Var16, n0Var17, n0Var18, n0Var19, n0Var20, n0Var21, n0Var22, n0Var23, n0Var24, n0Var25, n0Var26, n0Var27, n0Var28, n0Var29, n0Var30, n0Var31, n0Var32, n0Var33, n0Var34};
    }

    private n0(String str, int i2, com.webengage.sdk.android.actions.database.o oVar) {
        this.J = oVar;
    }

    public static n0 a(String str) {
        try {
            return valueOf(str.toUpperCase());
        } catch (Exception unused) {
            return null;
        }
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) I.clone();
    }

    public com.webengage.sdk.android.actions.database.o a() {
        return this.J;
    }

    @Override // java.lang.Enum
    public String toString() {
        return name().toLowerCase();
    }
}
