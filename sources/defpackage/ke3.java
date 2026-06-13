package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ke3 {
    public static final String a;

    static {
        Object objK;
        Object objK2;
        try {
            objK = Class.forName("zi").getCanonicalName();
        } catch (Throwable th) {
            objK = jk2.k(th);
        }
        if (ay2.a(objK) != null) {
            objK = "zi";
        }
        a = (String) objK;
        try {
            objK2 = ke3.class.getCanonicalName();
        } catch (Throwable th2) {
            objK2 = jk2.k(th2);
        }
        if (ay2.a(objK2) != null) {
            objK2 = "ke3";
        }
    }
}
