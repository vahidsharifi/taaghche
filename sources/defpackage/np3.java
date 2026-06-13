package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class np3 implements ip3 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ hp3 c;

    public np3(Class cls, Class cls2, hp3 hp3Var) {
        this.a = cls;
        this.b = cls2;
        this.c = hp3Var;
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        Class<? super T> cls = rp3Var.a;
        if (cls == this.a || cls == this.b) {
            return this.c;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Factory[type=");
        sbA.append(this.b.getName());
        sbA.append("+");
        sbA.append(this.a.getName());
        sbA.append(",adapter=");
        sbA.append(this.c);
        sbA.append("]");
        return sbA.toString();
    }
}
