package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dj3 implements kg1 {
    public String a;

    public dj3(String str) {
        this.a = str;
    }

    @Override // defpackage.kg1
    public final boolean a(aj3 aj3Var) {
        if (aj3Var == null) {
            return false;
        }
        return aj3Var.c().equalsIgnoreCase(this.a);
    }
}
