package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v31 {
    public int a;
    public String b;
    public String c;

    public v31(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v31)) {
            return false;
        }
        v31 v31Var = (v31) obj;
        return this.b.equals(v31Var.b) && this.c.equals(v31Var.c);
    }

    public v31(String str, String str2, int i) {
        this.b = str;
        this.c = str2;
        this.a = i;
    }
}
