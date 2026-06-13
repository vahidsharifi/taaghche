package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bw2 extends dw2 {
    public final /* synthetic */ g22 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int d = 0;

    public bw2(g22 g22Var, int i, byte[] bArr) {
        this.a = g22Var;
        this.b = i;
        this.c = bArr;
    }

    @Override // defpackage.dw2
    public final long a() {
        return this.b;
    }

    @Override // defpackage.dw2
    public final g22 b() {
        return this.a;
    }

    @Override // defpackage.dw2
    public final void d(is isVar) {
        isVar.write(this.c, this.d, this.b);
    }
}
