package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a2 implements us1 {
    public final Set<xs1> a = Collections.newSetFromMap(new WeakHashMap());
    public boolean b;
    public boolean c;

    public final void a() {
        this.c = true;
        Iterator it = ((ArrayList) ns3.e(this.a)).iterator();
        while (it.hasNext()) {
            ((xs1) it.next()).onDestroy();
        }
    }

    @Override // defpackage.us1
    public final void b(@NonNull xs1 xs1Var) {
        this.a.remove(xs1Var);
    }

    @Override // defpackage.us1
    public final void c(@NonNull xs1 xs1Var) {
        this.a.add(xs1Var);
        if (this.c) {
            xs1Var.onDestroy();
        } else if (this.b) {
            xs1Var.onStart();
        } else {
            xs1Var.onStop();
        }
    }

    public final void d() {
        this.b = true;
        Iterator it = ((ArrayList) ns3.e(this.a)).iterator();
        while (it.hasNext()) {
            ((xs1) it.next()).onStart();
        }
    }

    public final void e() {
        this.b = false;
        Iterator it = ((ArrayList) ns3.e(this.a)).iterator();
        while (it.hasNext()) {
            ((xs1) it.next()).onStop();
        }
    }
}
