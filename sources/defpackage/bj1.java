package defpackage;

import com.facebook.c;
import defpackage.mx0;

/* JADX INFO: loaded from: classes.dex */
public final class bj1 implements mx0.a {
    @Override // mx0.a
    public final void a(boolean z) {
        if (z) {
            ib0 ib0Var = ib0.b;
            synchronized (ib0.class) {
                if (c.a()) {
                    ib0.a();
                }
                if (ib0.b != null) {
                    return;
                }
                ib0 ib0Var2 = new ib0(Thread.getDefaultUncaughtExceptionHandler());
                ib0.b = ib0Var2;
                Thread.setDefaultUncaughtExceptionHandler(ib0Var2);
            }
        }
    }
}
