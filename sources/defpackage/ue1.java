package defpackage;

import defpackage.sm2;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class ue1 extends h72 {
    public final /* synthetic */ int b;
    public final /* synthetic */ fs c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qe1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue1(qe1 qe1Var, Object[] objArr, int i, fs fsVar, int i2, boolean z) {
        super("OkHttp %s Push Data[%s]", objArr);
        this.e = qe1Var;
        this.b = i;
        this.c = fsVar;
        this.d = i2;
    }

    @Override // defpackage.h72
    public final void a() {
        try {
            sm2.a aVar = this.e.j;
            fs fsVar = this.c;
            int i = this.d;
            aVar.getClass();
            fsVar.skip(i);
            this.e.z.y(this.b, 6);
            synchronized (this.e) {
                this.e.B.remove(Integer.valueOf(this.b));
            }
        } catch (IOException unused) {
        }
    }
}
