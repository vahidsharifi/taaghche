package defpackage;

import android.app.Dialog;
import android.app.PendingIntent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zap;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class b24 implements Runnable {
    public final y14 a;
    public final /* synthetic */ zap b;

    public b24(zap zapVar, y14 y14Var) {
        this.b = zapVar;
        this.a = y14Var;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.b.b) {
            ConnectionResult connectionResult = this.a.b;
            if (connectionResult.hasResolution()) {
                zap zapVar = this.b;
                zapVar.a.startActivityForResult(GoogleApiActivity.zaa(zapVar.getActivity(), (PendingIntent) Preconditions.checkNotNull(connectionResult.getResolution()), this.a.a, false), 1);
                return;
            }
            zap zapVar2 = this.b;
            if (zapVar2.e.getErrorResolutionIntent(zapVar2.getActivity(), connectionResult.getErrorCode(), null) != null) {
                zap zapVar3 = this.b;
                zapVar3.e.zag(zapVar3.getActivity(), this.b.a, connectionResult.getErrorCode(), 2, this.b);
            } else {
                if (connectionResult.getErrorCode() != 18) {
                    this.b.b(connectionResult, this.a.a);
                    return;
                }
                zap zapVar4 = this.b;
                Dialog dialogZab = zapVar4.e.zab(zapVar4.getActivity(), this.b);
                zap zapVar5 = this.b;
                zapVar5.e.zac(zapVar5.getActivity().getApplicationContext(), new a24(this, dialogZab));
            }
        }
    }
}
