package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
public final class em<T> extends o<T> {
    public final Thread c;
    public final yt0 d;

    public em(qa0 qa0Var, Thread thread, yt0 yt0Var) {
        super(qa0Var, true, true);
        this.c = thread;
        this.d = yt0Var;
    }

    @Override // defpackage.an1
    public final void k(Object obj) {
        if (kb.a(Thread.currentThread(), this.c)) {
            return;
        }
        LockSupport.unpark(this.c);
    }
}
