package androidx.lifecycle;

import defpackage.fi0;
import defpackage.kb;
import defpackage.lz1;
import defpackage.qa0;
import defpackage.ql0;
import defpackage.ta0;

/* JADX INFO: loaded from: classes.dex */
public final class PausingDispatcher extends ta0 {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // defpackage.ta0
    public void dispatch(qa0 qa0Var, Runnable runnable) {
        kb.f(qa0Var, "context");
        kb.f(runnable, "block");
        this.dispatchQueue.dispatchAndEnqueue(qa0Var, runnable);
    }

    @Override // defpackage.ta0
    public boolean isDispatchNeeded(qa0 qa0Var) {
        kb.f(qa0Var, "context");
        fi0 fi0Var = ql0.a;
        if (lz1.a.N().isDispatchNeeded(qa0Var)) {
            return true;
        }
        return !this.dispatchQueue.canRun();
    }
}
