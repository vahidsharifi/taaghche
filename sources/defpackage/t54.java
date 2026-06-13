package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final class t54 extends z54 {
    public final y54 b;

    public t54(TaskCompletionSource<Void> taskCompletionSource, y54 y54Var) {
        super(taskCompletionSource);
        this.b = y54Var;
    }

    @Override // defpackage.z54, com.google.android.gms.internal.location.zzai
    public final void zzc() {
        this.b.zza();
    }
}
