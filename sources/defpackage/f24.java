package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.a;
import com.google.android.gms.common.api.internal.zabz;

/* JADX INFO: loaded from: classes.dex */
public final class f24 implements zabz {
    public final /* synthetic */ a a;

    public /* synthetic */ f24(a aVar) {
        this.a = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zaa(@NonNull ConnectionResult connectionResult) {
        this.a.m.lock();
        try {
            a aVar = this.a;
            aVar.j = connectionResult;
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
            Bundle bundle2 = aVar.i;
            if (bundle2 == null) {
                aVar.i = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            a aVar2 = this.a;
            aVar2.j = ConnectionResult.RESULT_SUCCESS;
            a.f(aVar2);
        } finally {
            this.a.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void zac(int i, boolean z) {
        ConnectionResult connectionResult;
        this.a.m.lock();
        try {
            a aVar = this.a;
            if (!aVar.l && (connectionResult = aVar.k) != null && connectionResult.isSuccess()) {
                a aVar2 = this.a;
                aVar2.l = true;
                aVar2.e.onConnectionSuspended(i);
                return;
            }
            a aVar3 = this.a;
            aVar3.l = false;
            aVar3.b.zac(i, z);
            aVar3.k = null;
            aVar3.j = null;
        } finally {
            this.a.m.unlock();
        }
    }
}
