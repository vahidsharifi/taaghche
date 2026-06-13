package defpackage;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class b14 implements Runnable {
    public final /* synthetic */ Result a;
    public final /* synthetic */ zada b;

    public b14(zada zadaVar, Result result) {
        this.b = zadaVar;
        this.a = result;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        GoogleApiClient googleApiClient;
        try {
            try {
                ThreadLocal<Boolean> threadLocal = BasePendingResult.zaa;
                threadLocal.set(Boolean.TRUE);
                PendingResult pendingResultOnSuccess = ((ResultTransform) Preconditions.checkNotNull(this.b.a)).onSuccess(this.a);
                c14 c14Var = this.b.h;
                c14Var.sendMessage(c14Var.obtainMessage(0, pendingResultOnSuccess));
                threadLocal.set(Boolean.FALSE);
                zada.d(this.a);
                googleApiClient = this.b.g.get();
                if (googleApiClient == null) {
                    return;
                }
            } catch (RuntimeException e) {
                c14 c14Var2 = this.b.h;
                c14Var2.sendMessage(c14Var2.obtainMessage(1, e));
                BasePendingResult.zaa.set(Boolean.FALSE);
                zada.d(this.a);
                googleApiClient = this.b.g.get();
                if (googleApiClient == null) {
                    return;
                }
            }
            googleApiClient.zap(this.b);
        } catch (Throwable th) {
            BasePendingResult.zaa.set(Boolean.FALSE);
            zada.d(this.a);
            GoogleApiClient googleApiClient2 = this.b.g.get();
            if (googleApiClient2 != null) {
                googleApiClient2.zap(this.b);
            }
            throw th;
        }
    }
}
