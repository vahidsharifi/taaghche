package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v81 {
    public static final kt d = kt.i(":");
    public static final kt e = kt.i(":status");
    public static final kt f = kt.i(":method");
    public static final kt g = kt.i(":path");
    public static final kt h = kt.i(":scheme");
    public static final kt i = kt.i(":authority");
    public final kt a;
    public final kt b;
    public final int c;

    public v81(String str, String str2) {
        this(kt.i(str), kt.i(str2));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v81)) {
            return false;
        }
        v81 v81Var = (v81) obj;
        return this.a.equals(v81Var.a) && this.b.equals(v81Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return ps3.n("%s: %s", this.a.o0(), this.b.o0());
    }

    public v81(kt ktVar, String str) {
        this(ktVar, kt.i(str));
    }

    public v81(kt ktVar, kt ktVar2) {
        this.a = ktVar;
        this.b = ktVar2;
        this.c = ktVar2.V() + ktVar.V() + 32;
    }
}
