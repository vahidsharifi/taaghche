package defpackage;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.common.internal.zal;
import com.google.android.gms.signin.zae;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class yz3 extends d04 {
    public final Map<Api.Client, vz3> b;
    public final /* synthetic */ zaaw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz3(zaaw zaawVar, Map<Api.Client, vz3> map) {
        super(zaawVar);
        this.c = zaawVar;
        this.b = map;
    }

    @Override // defpackage.d04
    @WorkerThread
    public final void a() {
        zae zaeVar;
        zal zalVar = new zal(this.c.d);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Api.Client client : this.b.keySet()) {
            if (!client.requiresGooglePlayServices() || this.b.get(client).c) {
                arrayList2.add(client);
            } else {
                arrayList.add(client);
            }
        }
        int iZab = -1;
        int i = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i < size) {
                iZab = zalVar.zab(this.c.c, (Api.Client) arrayList.get(i));
                i++;
                if (iZab != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i < size2) {
                iZab = zalVar.zab(this.c.c, (Api.Client) arrayList2.get(i));
                i++;
                if (iZab == 0) {
                    break;
                }
            }
        }
        if (iZab != 0) {
            ConnectionResult connectionResult = new ConnectionResult(iZab, null);
            zaaw zaawVar = this.c;
            zaawVar.a.b(new wz3(this, zaawVar, connectionResult));
            return;
        }
        zaaw zaawVar2 = this.c;
        if (zaawVar2.m && (zaeVar = zaawVar2.k) != null) {
            zaeVar.zab();
        }
        for (Api.Client client2 : this.b.keySet()) {
            vz3 vz3Var = this.b.get(client2);
            if (!client2.requiresGooglePlayServices() || zalVar.zab(this.c.c, client2) == 0) {
                client2.connect(vz3Var);
            } else {
                zaaw zaawVar3 = this.c;
                zaawVar3.a.b(new xz3(zaawVar3, vz3Var));
            }
        }
    }
}
