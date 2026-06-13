package ir.taaghche.core.session;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import defpackage.l2;
import defpackage.ua1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectivityMonitor extends ua1 {
    public Set<a> c = new HashSet();
    public Boolean d = null;

    public interface a {
        void E0();

        void s1();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<ir.taaghche.core.session.ConnectivityMonitor$a>] */
    public final void a(a aVar) {
        this.c.add(aVar);
        b(aVar);
    }

    public final void b(a aVar) {
        l2.c(this.d);
        aVar.getClass();
        aVar.toString();
        Boolean bool = this.d;
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            aVar.E0();
        } else {
            aVar.s1();
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.HashSet, java.util.Set<ir.taaghche.core.session.ConnectivityMonitor$a>] */
    @Override // defpackage.ua1, ir.taaghche.core.session.HiltBroadcastReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (intent.getExtras() == null) {
            return;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || activeNetworkInfo.getState() != NetworkInfo.State.CONNECTED) {
            Boolean bool = Boolean.FALSE;
            if (intent.getBooleanExtra("noConnectivity", false)) {
                this.d = bool;
            }
        } else {
            this.d = Boolean.TRUE;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b((a) it.next());
        }
    }
}
