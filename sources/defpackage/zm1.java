package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zm1 extends w60 implements ul0, rh1 {
    public an1 d;

    @Override // defpackage.rh1
    public final s92 d() {
        return null;
    }

    @Override // defpackage.ul0
    public final void dispose() {
        boolean z;
        an1 an1VarS = s();
        do {
            Object objC = an1VarS.C();
            if (!(objC instanceof zm1)) {
                if (!(objC instanceof rh1) || ((rh1) objC).d() == null) {
                    return;
                }
                o();
                return;
            }
            if (objC != this) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = an1.a;
            vp0 vp0Var = a90.j;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(an1VarS, objC, vp0Var)) {
                    z = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(an1VarS) != objC) {
                    z = false;
                    break;
                }
            }
        } while (!z);
    }

    @Override // defpackage.rh1
    public final boolean isActive() {
        return true;
    }

    public final an1 s() {
        an1 an1Var = this.d;
        if (an1Var != null) {
            return an1Var;
        }
        kb.m("job");
        throw null;
    }

    @Override // defpackage.av1
    public final String toString() {
        return getClass().getSimpleName() + '@' + je0.s(this) + "[job@" + je0.s(s()) + ']';
    }
}
