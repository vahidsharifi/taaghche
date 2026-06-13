package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class te1 extends h72 {
    public final /* synthetic */ int b;
    public final /* synthetic */ List c;
    public final /* synthetic */ qe1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te1(qe1 qe1Var, Object[] objArr, int i, List list, boolean z) {
        super("OkHttp %s Push Headers[%s]", objArr);
        this.d = qe1Var;
        this.b = i;
        this.c = list;
    }

    @Override // defpackage.h72
    public final void a() {
        this.d.j.getClass();
        try {
            this.d.z.y(this.b, 6);
            synchronized (this.d) {
                this.d.B.remove(Integer.valueOf(this.b));
            }
        } catch (IOException unused) {
        }
    }
}
