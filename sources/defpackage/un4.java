package defpackage;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
public final class un4 extends v54 {
    public final /* synthetic */ vn4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un4(vn4 vn4Var, hj4 hj4Var) {
        super(hj4Var);
        this.e = vn4Var;
    }

    @Override // defpackage.v54
    @WorkerThread
    public final void b() {
        vn4 vn4Var = this.e;
        vn4Var.d.zzg();
        vn4Var.a(false, false, vn4Var.d.a.zzav().elapsedRealtime());
        vn4Var.d.a.zzd().zzf(vn4Var.d.a.zzav().elapsedRealtime());
    }
}
