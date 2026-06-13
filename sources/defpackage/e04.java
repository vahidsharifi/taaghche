package defpackage;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.common.internal.zaj;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e04 implements zaj, RemoteCall {
    public Object a;

    public /* synthetic */ e04(Object obj) {
        this.a = obj;
    }

    public final v31 a() {
        return (v31) ((List) this.a).get(0);
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((TaskCompletionSource) obj2).setResult(((zzaz) obj).zzz(((FusedLocationProviderClient) this.a).b));
    }

    public final int b(String str, String str2) {
        for (v31 v31Var : (List) this.a) {
            if (str.equals(v31Var.b) && str2.equals(v31Var.c)) {
                return v31Var.a;
            }
        }
        return -1;
    }

    public final void c(String str, String str2) {
        ((List) this.a).remove(new v31(str, str2));
    }

    public final int d() {
        return ((List) this.a).size();
    }

    @Override // com.google.android.gms.common.internal.zaj
    public final boolean isConnected() {
        return ((zabe) this.a).isConnected();
    }

    public /* synthetic */ e04() {
        this.a = new ArrayList();
    }
}
