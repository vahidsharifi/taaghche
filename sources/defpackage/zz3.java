package defpackage;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.zab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zz3 extends d04 {
    public final ArrayList<Api.Client> b;
    public final /* synthetic */ zaaw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(zaaw zaawVar, ArrayList<Api.Client> arrayList) {
        super(zaawVar);
        this.c = zaawVar;
        this.b = arrayList;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.api.Api$AnyClientKey<?>, com.google.android.gms.common.ConnectionResult>] */
    @Override // defpackage.d04
    @WorkerThread
    public final void a() {
        Set<Scope> setEmptySet;
        zaaw zaawVar = this.c;
        zabe zabeVar = zaawVar.a.n;
        ClientSettings clientSettings = zaawVar.r;
        if (clientSettings == null) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet(clientSettings.getRequiredScopes());
            Map<Api<?>, zab> mapZad = zaawVar.r.zad();
            for (Api<?> api : mapZad.keySet()) {
                if (!zaawVar.a.g.containsKey(api.zab())) {
                    hashSet.addAll(mapZad.get(api).zaa);
                }
            }
            setEmptySet = hashSet;
        }
        zabeVar.p = setEmptySet;
        ArrayList<Api.Client> arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Api.Client client = arrayList.get(i);
            zaaw zaawVar2 = this.c;
            client.getRemoteService(zaawVar2.o, zaawVar2.a.n.p);
        }
    }
}
