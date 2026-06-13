package defpackage;

import defpackage.qe1;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class we1 extends h72 {
    public final /* synthetic */ af1 b;
    public final /* synthetic */ qe1.f c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we1(qe1.f fVar, Object[] objArr, af1 af1Var) {
        super("OkHttp %s stream %d", objArr);
        this.c = fVar;
        this.b = af1Var;
    }

    @Override // defpackage.h72
    public final void a() {
        try {
            qe1.this.b.b(this.b);
        } catch (IOException e) {
            kg2 kg2Var = kg2.a;
            StringBuilder sbA = p12.a("Http2Connection.Listener failure for ");
            sbA.append(qe1.this.d);
            kg2Var.m(4, sbA.toString(), e);
            try {
                this.b.c(2);
            } catch (IOException unused) {
            }
        }
    }
}
