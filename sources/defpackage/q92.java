package defpackage;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.tasks.OnTokenCanceledListener;

/* JADX INFO: loaded from: classes3.dex */
public final class q92 implements OnTokenCanceledListener {
    public final Object a;
    public final Object b;

    public /* synthetic */ q92(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // com.google.android.gms.tasks.OnTokenCanceledListener
    public final void onCanceled() {
        ((FusedLocationProviderClient) this.a).removeLocationUpdates((LocationCallback) this.b);
    }
}
