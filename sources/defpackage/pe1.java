package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class pe1 extends h72 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qe1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe1(qe1 qe1Var, Object[] objArr, int i, int i2) {
        super("OkHttp %s stream %d", objArr);
        this.d = qe1Var;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.h72
    public final void a() {
        try {
            qe1 qe1Var = this.d;
            qe1Var.z.y(this.b, this.c);
        } catch (IOException unused) {
            qe1.a(this.d);
        }
    }
}
