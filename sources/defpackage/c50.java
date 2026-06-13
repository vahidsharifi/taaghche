package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c50 implements ol {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public c50(String str, String str2, int i, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    @Override // defpackage.ol
    public final String getDescription() {
        return h0.a(p12.a("field '"), this.a, "'");
    }
}
