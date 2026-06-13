package defpackage;

import defpackage.qa0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public interface um1 extends qa0.a {
    public static final /* synthetic */ int w = 0;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {
        public static /* synthetic */ ul0 b(um1 um1Var, boolean z, boolean z2, y31 y31Var, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return um1Var.g(z, (i & 2) != 0, y31Var);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class b implements qa0.b<um1> {
        public static final /* synthetic */ b a = new b();
    }

    boolean X();

    void a(CancellationException cancellationException);

    e20 a0(g20 g20Var);

    ul0 g(boolean z, boolean z2, y31<? super Throwable, jq3> y31Var);

    boolean isActive();

    boolean isCancelled();

    ul0 n0(y31<? super Throwable, jq3> y31Var);

    Object q0(x90<? super jq3> x90Var);

    boolean start();

    CancellationException x();
}
