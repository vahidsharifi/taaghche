package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.a;
import com.google.android.gms.common.api.internal.zabz;

/* JADX INFO: loaded from: classes.dex */
public final class g24 implements zabz {
    public final /* synthetic */ a a;

    public /* synthetic */ g24(a aVar) {
        this.a = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zaa(@NonNull ConnectionResult connectionResult) {
        this.a.m.lock();
        try {
            a aVar = this.a;
            aVar.k = connectionResult;
            a.f(aVar);
        } finally {
            this.a.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zab(@Nullable Bundle bundle) {
        this.a.m.lock();
        try {
            a aVar = this.a;
            aVar.k = ConnectionResult.RESULT_SUCCESS;
            a.f(aVar);
        } finally {
            this.a.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zac(int i, boolean z) {
        this.a.m.lock();
        try {
            a aVar = this.a;
            if (!aVar.l) {
                aVar.l = true;
                aVar.d.onConnectionSuspended(i);
            } else {
                aVar.l = false;
                aVar.b.zac(i, z);
                aVar.k = null;
                aVar.j = null;
            }
        } finally {
            this.a.m.unlock();
        }
    }
}
