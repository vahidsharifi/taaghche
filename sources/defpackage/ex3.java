package defpackage;

import com.google.android.gms.measurement.internal.zzij;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ex3 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ex3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gx3 gx3Var = (gx3) this.b;
                gx3Var.d.a(new fx3(gx3Var));
                break;
            default:
                zzij zzijVar = (zzij) this.b;
                zzijVar.e = zzijVar.j;
                break;
        }
    }
}
