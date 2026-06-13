package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sk2 {
    public static final sk2 c = new sk2(a.None, 0);
    public static final sk2 d = new sk2(a.XMidYMid, 1);
    public a a;
    public int b;

    public enum a {
        None,
        XMinYMin,
        XMidYMin,
        XMaxYMin,
        XMinYMid,
        XMidYMid,
        XMaxYMid,
        XMinYMax,
        XMidYMax,
        XMaxYMax
    }

    public sk2(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sk2.class != obj.getClass()) {
            return false;
        }
        sk2 sk2Var = (sk2) obj;
        return this.a == sk2Var.a && this.b == sk2Var.b;
    }
}
