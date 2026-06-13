package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class id3 {
    public String a;
    public boolean b;

    public id3(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final String toString() {
        String str = this.b ? "Applink" : "Unclassified";
        return this.a != null ? h0.a(v1.e(str, "("), this.a, ")") : str;
    }
}
