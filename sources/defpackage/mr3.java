package defpackage;

import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzg;
import defpackage.ei3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mr3 implements ei3.a, a84 {
    public final Object a;
    public final Object b;

    public /* synthetic */ mr3(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.a84
    public final zzg a(zzap zzapVar) {
        ((zzg) this.a).zze((String) this.b, zzapVar);
        return (zzg) this.a;
    }

    @Override // ei3.a
    public final Object execute() {
        qr3 qr3Var = (qr3) this.a;
        return qr3Var.c.l((mo3) this.b);
    }
}
