package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nj3 implements xs1 {
    public final Set<mj3<?>> a = Collections.newSetFromMap(new WeakHashMap());

    @Override // defpackage.xs1
    public final void onDestroy() {
        Iterator it = ((ArrayList) ns3.e(this.a)).iterator();
        while (it.hasNext()) {
            ((mj3) it.next()).onDestroy();
        }
    }

    @Override // defpackage.xs1
    public final void onStart() {
        Iterator it = ((ArrayList) ns3.e(this.a)).iterator();
        while (it.hasNext()) {
            ((mj3) it.next()).onStart();
        }
    }

    @Override // defpackage.xs1
    public final void onStop() {
        Iterator it = ((ArrayList) ns3.e(this.a)).iterator();
        while (it.hasNext()) {
            ((mj3) it.next()).onStop();
        }
    }
}
