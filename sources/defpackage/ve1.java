package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ve1 extends h72 {
    public final /* synthetic */ int b;
    public final /* synthetic */ qe1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve1(qe1 qe1Var, Object[] objArr, int i, int i2) {
        super("OkHttp %s Push Reset[%s]", objArr);
        this.c = qe1Var;
        this.b = i;
    }

    @Override // defpackage.h72
    public final void a() {
        this.c.j.getClass();
        synchronized (this.c) {
            this.c.B.remove(Integer.valueOf(this.b));
        }
    }
}
