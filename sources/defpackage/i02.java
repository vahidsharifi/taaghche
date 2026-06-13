package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.location.zzba;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i02 implements RemoteCall {
    public final Object a;
    public final Object b;
    public final Object c;

    public /* synthetic */ i02(FusedLocationProviderClient fusedLocationProviderClient, zzba zzbaVar, PendingIntent pendingIntent) {
        this.a = fusedLocationProviderClient;
        this.b = zzbaVar;
        this.c = pendingIntent;
    }

    public i02(List list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((List) this.a).add(((h02) list.get(i)).b.a());
            ((List) this.b).add(((h02) list.get(i)).c.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        FusedLocationProviderClient fusedLocationProviderClient = (FusedLocationProviderClient) this.a;
        zzba zzbaVar = (zzba) this.b;
        PendingIntent pendingIntent = (PendingIntent) this.c;
        fusedLocationProviderClient.getClass();
        z54 z54Var = new z54((TaskCompletionSource) obj2);
        zzbaVar.zzc(fusedLocationProviderClient.b);
        ((zzaz) obj).zzD(zzbaVar, pendingIntent, z54Var);
    }
}
