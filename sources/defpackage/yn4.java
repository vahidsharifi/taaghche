package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.auth.zzap;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class yn4<T> extends TaskApiCall<zzap, T> {
    public TaskCompletionSource<T> d;

    public /* synthetic */ yn4(int i) {
        super(null, false, i);
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource) {
        this.d = taskCompletionSource;
        b((zzau) ((zzap) anyClient).getService());
    }

    public abstract void b(zzau zzauVar);
}
