package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zh3 {
    public static final Character e = 'c';
    public static final Character f = 'M';
    public final StringBuilder a;
    public final Integer b;
    public final ai3 c;
    public ai3 d;

    public zh3(ai3 ai3Var, Integer num) {
        this.b = num;
        this.c = ai3Var;
        this.d = ai3Var;
        StringBuilder sb = new StringBuilder();
        this.a = sb;
        sb.append(e);
    }

    public final String toString() {
        StringBuilder sbE = v1.e("<path ", "stroke-width=\"");
        sbE.append(this.b);
        sbE.append("\" ");
        sbE.append("d=\"");
        sbE.append(f);
        sbE.append(this.c);
        sbE.append((CharSequence) this.a);
        sbE.append("\"/>");
        return sbE.toString();
    }
}
