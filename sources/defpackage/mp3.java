package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mp3 implements ip3 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ hp3 b;

    public mp3(Class cls, hp3 hp3Var) {
        this.a = cls;
        this.b = hp3Var;
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        if (rp3Var.a == this.a) {
            return this.b;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Factory[type=");
        sbA.append(this.a.getName());
        sbA.append(",adapter=");
        sbA.append(this.b);
        sbA.append("]");
        return sbA.toString();
    }
}
