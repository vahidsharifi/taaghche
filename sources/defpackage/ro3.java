package defpackage;

import android.content.Context;
import defpackage.eh;
import defpackage.mo3;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ro3 implements qo3 {
    public static volatile xc0 e;
    public final m40 a;
    public final m40 b;
    public final w13 c;
    public final qr3 d;

    public ro3(m40 m40Var, m40 m40Var2, w13 w13Var, qr3 qr3Var, gx3 gx3Var) {
        this.a = m40Var;
        this.b = m40Var2;
        this.c = w13Var;
        this.d = qr3Var;
        gx3Var.a.execute(new ex3(gx3Var, 0));
    }

    public static ro3 a() {
        xc0 xc0Var = e;
        if (xc0Var != null) {
            return xc0Var.l.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (ro3.class) {
                if (e == null) {
                    context.getClass();
                    e = new xc0(context);
                }
            }
        }
    }

    public final no3 c(jq0 jq0Var) {
        Set setSingleton;
        if (jq0Var instanceof jq0) {
            ((mt) jq0Var).getClass();
            setSingleton = Collections.unmodifiableSet(mt.d);
        } else {
            setSingleton = Collections.singleton(new nq0("proto"));
        }
        mo3.a aVarA = mo3.a();
        jq0Var.getClass();
        aVarA.b("cct");
        eh.a aVar = (eh.a) aVarA;
        aVar.b = ((mt) jq0Var).b();
        return new oo3(setSingleton, aVar.a(), this);
    }
}
