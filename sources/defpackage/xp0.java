package defpackage;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class xp0 extends AtomicReference<sl0> implements r60, sl0 {
    @Override // defpackage.r60
    public final void a(sl0 sl0Var) {
        vl0.h(this, sl0Var);
    }

    @Override // defpackage.sl0
    public final void dispose() {
        vl0.a(this);
    }

    @Override // defpackage.r60
    public final void onComplete() {
        lazySet(vl0.a);
    }

    @Override // defpackage.r60
    public final void onError(Throwable th) {
        lazySet(vl0.a);
        j03.b(new OnErrorNotImplementedException(th));
    }
}
