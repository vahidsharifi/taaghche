package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class vu extends AtomicReference<su> implements sl0 {
    public vu(su suVar) {
        super(suVar);
    }

    @Override // defpackage.sl0
    public final void dispose() {
        su andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Exception e) {
            ic.m(e);
            j03.b(e);
        }
    }
}
