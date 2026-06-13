package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mw2 {
    public static String a(tf1 tf1Var) {
        String strF = tf1Var.f();
        String strH = tf1Var.h();
        if (strH == null) {
            return strF;
        }
        return strF + '?' + strH;
    }
}
