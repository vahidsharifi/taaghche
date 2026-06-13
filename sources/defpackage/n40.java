package defpackage;

import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: loaded from: classes3.dex */
public final class n40<E> extends s63 implements ds2<E> {
    public final Throwable d;

    public n40(Throwable th) {
        this.d = th;
    }

    @Override // defpackage.ds2
    public final di3 a(Object obj) {
        return vs3.a;
    }

    @Override // defpackage.ds2
    public final Object b() {
        return this;
    }

    @Override // defpackage.ds2
    public final void e(E e) {
    }

    @Override // defpackage.s63
    public final void r() {
    }

    @Override // defpackage.s63
    public final Object s() {
        return this;
    }

    @Override // defpackage.s63
    public final void t(n40<?> n40Var) {
    }

    @Override // defpackage.av1
    public final String toString() {
        StringBuilder sbA = p12.a("Closed@");
        sbA.append(je0.s(this));
        sbA.append('[');
        sbA.append(this.d);
        sbA.append(']');
        return sbA.toString();
    }

    @Override // defpackage.s63
    public final di3 u() {
        return vs3.a;
    }

    public final Throwable w() {
        Throwable th = this.d;
        return th == null ? new ClosedReceiveChannelException() : th;
    }

    public final Throwable x() {
        Throwable th = this.d;
        return th == null ? new ClosedSendChannelException() : th;
    }
}
