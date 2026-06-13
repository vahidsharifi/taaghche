package defpackage;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.location.zzba;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p44 implements RemoteCall {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public /* synthetic */ p44() {
    }

    public /* synthetic */ p44(FusedLocationProviderClient fusedLocationProviderClient, c64 c64Var, LocationCallback locationCallback, y54 y54Var, zzba zzbaVar, ListenerHolder listenerHolder) {
        this.a = fusedLocationProviderClient;
        this.b = c64Var;
        this.c = locationCallback;
        this.d = y54Var;
        this.e = zzbaVar;
        this.f = listenerHolder;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        final FusedLocationProviderClient fusedLocationProviderClient = (FusedLocationProviderClient) this.a;
        final c64 c64Var = (c64) this.b;
        final LocationCallback locationCallback = (LocationCallback) this.c;
        final y54 y54Var = (y54) this.d;
        zzba zzbaVar = (zzba) this.e;
        ListenerHolder<LocationCallback> listenerHolder = (ListenerHolder) this.f;
        fusedLocationProviderClient.getClass();
        t54 t54Var = new t54((TaskCompletionSource) obj2, new y54(fusedLocationProviderClient, c64Var, locationCallback, y54Var) { // from class: ot4
            public final FusedLocationProviderClient a;
            public final c64 b;
            public final LocationCallback c;
            public final y54 d;

            {
                this.a = fusedLocationProviderClient;
                this.b = c64Var;
                this.c = locationCallback;
                this.d = y54Var;
            }

            @Override // defpackage.y54
            public final void zza() {
                FusedLocationProviderClient fusedLocationProviderClient2 = this.a;
                c64 c64Var2 = this.b;
                LocationCallback locationCallback2 = this.c;
                y54 y54Var2 = this.d;
                c64Var2.a = false;
                fusedLocationProviderClient2.removeLocationUpdates(locationCallback2);
                if (y54Var2 != null) {
                    y54Var2.zza();
                }
            }
        });
        zzbaVar.zzc(fusedLocationProviderClient.b);
        ((zzaz) obj).zzB(zzbaVar, listenerHolder, t54Var);
    }
}
