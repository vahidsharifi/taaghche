package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class lz1 {
    public static final jz1 a;

    static {
        Object next;
        je0.H("kotlinx.coroutines.fast.service.loader", true);
        Iterator it = g83.y(c83.u(s31.a())).iterator();
        jz1 jz1VarA = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                ((kz1) next).c();
                do {
                    ((kz1) it.next()).c();
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        kz1 kz1Var = (kz1) next;
        if (kz1Var == null) {
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        }
        try {
            jz1VarA = kz1Var.a();
        } catch (Throwable unused) {
            kz1Var.b();
        }
        if (jz1VarA != null) {
            a = jz1VarA;
            return;
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
