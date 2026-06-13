package defpackage;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class vz3 implements BaseGmsClient.ConnectionProgressReportCallbacks {
    public final WeakReference<zaaw> a;
    public final Api<?> b;
    public final boolean c;

    public vz3(zaaw zaawVar, Api<?> api, boolean z) {
        this.a = new WeakReference<>(zaawVar);
        this.b = api;
        this.c = z;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void onReportServiceBinding(@NonNull ConnectionResult connectionResult) {
        zaaw zaawVar = this.a.get();
        if (zaawVar == null) {
            return;
        }
        Preconditions.checkState(Looper.myLooper() == zaawVar.a.n.getLooper(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        zaawVar.b.lock();
        try {
            if (!zaawVar.g(0)) {
                zaawVar.b.unlock();
                return;
            }
            if (!connectionResult.isSuccess()) {
                zaawVar.e(connectionResult, this.b, this.c);
            }
            if (zaawVar.h()) {
                zaawVar.f();
            }
            zaawVar.b.unlock();
        } catch (Throwable th) {
            zaawVar.b.unlock();
            throw th;
        }
    }
}
