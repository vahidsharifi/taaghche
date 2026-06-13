package defpackage;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class uw2 {
    public final Set<zv2> a = Collections.newSetFromMap(new WeakHashMap());
    public final List<zv2> b = new ArrayList();
    public boolean c;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<zv2>] */
    public final boolean a(@Nullable zv2 zv2Var) {
        boolean z = true;
        if (zv2Var == null) {
            return true;
        }
        boolean zRemove = this.a.remove(zv2Var);
        if (!this.b.remove(zv2Var) && !zRemove) {
            z = false;
        }
        if (z) {
            zv2Var.clear();
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<zv2>] */
    public final void b() {
        for (zv2 zv2Var : (ArrayList) ns3.e(this.a)) {
            if (!zv2Var.d() && !zv2Var.b()) {
                zv2Var.clear();
                if (this.c) {
                    this.b.add(zv2Var);
                } else {
                    zv2Var.c();
                }
            }
        }
    }

    public final String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
