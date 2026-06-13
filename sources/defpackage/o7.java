package defpackage;

import android.app.PendingIntent;
import android.util.SparseArray;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o7 implements z7, RemoteCall {
    public Object a;

    public /* synthetic */ o7(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.z7
    public final ej a() {
        return ((oo1) ((List) this.a).get(0)).c() ? new vj2((List) this.a) : new sf2((List) this.a);
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzx((PendingIntent) this.a, new s64((TaskCompletionSource) obj2));
    }

    @Override // defpackage.z7
    public final List b() {
        return (List) this.a;
    }

    @Override // defpackage.z7
    public final boolean c() {
        return ((List) this.a).size() == 1 && ((oo1) ((List) this.a).get(0)).c();
    }

    public final void d(xm0 xm0Var, boolean z) {
        hn0 hn0Var = (hn0) ((SparseArray) this.a).get(xm0Var.a);
        if (hn0Var == null) {
            throw new IllegalArgumentException("downloadItem does not exist in container, " + xm0Var);
        }
        ((SparseArray) this.a).remove(xm0Var.a);
        if (z) {
            hn0Var.k = 300;
            hn0Var.b();
        }
    }

    public final int e() {
        return ((SparseArray) this.a).size();
    }

    public /* synthetic */ o7(hp hpVar) {
        this.a = hpVar;
    }

    public /* synthetic */ o7() {
        this.a = new SparseArray(1);
    }
}
