package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class h83 extends AtomicReference<sl0> implements sl0 {
    public h83() {
    }

    public final boolean a() {
        return vl0.b(get());
    }

    @Override // defpackage.sl0
    public final void dispose() {
        vl0.a(this);
    }

    public h83(sl0 sl0Var) {
        lazySet(sl0Var);
    }
}
