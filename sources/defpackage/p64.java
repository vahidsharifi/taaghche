package defpackage;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p64 implements RemoteCall {
    public final Object a;

    public /* synthetic */ p64(il2 il2Var) {
        this.a = il2Var;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzy((List) this.a, new s64((TaskCompletionSource) obj2));
    }
}
