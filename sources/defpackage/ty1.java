package defpackage;

import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ty1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ty1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MainActivity.k0((MainActivity) this.b, (t10) this.c);
                break;
            default:
                uv2 uv2Var = (uv2) this.b;
                b60 b60Var = (b60) this.c;
                int i = uv2.U;
                uv2Var.k3(b60Var);
                uv2Var.g3();
                break;
        }
    }
}
