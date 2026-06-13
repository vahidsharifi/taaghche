package androidx.paging;

import androidx.annotation.VisibleForTesting;
import defpackage.ah0;
import defpackage.j50;
import defpackage.jq3;
import defpackage.kb;
import defpackage.w31;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class InvalidateCallbackTracker<T> {
    private final y31<T, jq3> callbackInvoker;
    private final List<T> callbacks;
    private boolean invalid;
    private final w31<Boolean> invalidGetter;
    private final ReentrantLock lock;

    /* JADX WARN: Multi-variable type inference failed */
    public InvalidateCallbackTracker(y31<? super T, jq3> y31Var, w31<Boolean> w31Var) {
        kb.f(y31Var, "callbackInvoker");
        this.callbackInvoker = y31Var;
        this.invalidGetter = w31Var;
        this.lock = new ReentrantLock();
        this.callbacks = new ArrayList();
    }

    @VisibleForTesting
    public final int callbackCount$paging_common() {
        return this.callbacks.size();
    }

    public final boolean getInvalid$paging_common() {
        return this.invalid;
    }

    public final void invalidate$paging_common() {
        if (this.invalid) {
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (getInvalid$paging_common()) {
                return;
            }
            this.invalid = true;
            List listF = j50.F(this.callbacks);
            this.callbacks.clear();
            reentrantLock.unlock();
            y31<T, jq3> y31Var = this.callbackInvoker;
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                y31Var.invoke(it.next());
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void registerInvalidatedCallback$paging_common(T t) {
        w31<Boolean> w31Var = this.invalidGetter;
        boolean z = false;
        if (w31Var != null && w31Var.invoke().booleanValue()) {
            invalidate$paging_common();
        }
        if (this.invalid) {
            this.callbackInvoker.invoke(t);
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (getInvalid$paging_common()) {
                z = true;
            } else {
                this.callbacks.add(t);
            }
            if (z) {
                this.callbackInvoker.invoke(t);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void unregisterInvalidatedCallback$paging_common(T t) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.callbacks.remove(t);
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ InvalidateCallbackTracker(y31 y31Var, w31 w31Var, int i, ah0 ah0Var) {
        this(y31Var, (i & 2) != 0 ? null : w31Var);
    }
}
