package defpackage;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: loaded from: classes3.dex */
public class rz<E> extends o<jq3> implements pz<E> {
    public final pz<E> c;

    public rz(qa0 qa0Var, pz pzVar) {
        super(qa0Var, true, true);
        this.c = pzVar;
    }

    @Override // defpackage.an1, defpackage.um1
    public final void a(CancellationException cancellationException) throws Throwable {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(q(), null, this);
        }
        CancellationException cancellationExceptionU = U(cancellationException, null);
        this.c.a(cancellationExceptionU);
        n(cancellationExceptionU);
    }

    @Override // defpackage.w63
    public final boolean close(Throwable th) {
        return this.c.close(th);
    }

    @Override // defpackage.cs2
    public final Object e(x90<? super b00<? extends E>> x90Var) {
        return this.c.e(x90Var);
    }

    @Override // defpackage.w63
    public final c63<E, w63<E>> getOnSend() {
        return this.c.getOnSend();
    }

    @Override // defpackage.w63
    public final void invokeOnClose(y31<? super Throwable, jq3> y31Var) {
        this.c.invokeOnClose(y31Var);
    }

    @Override // defpackage.w63
    public final boolean isClosedForSend() {
        return this.c.isClosedForSend();
    }

    @Override // defpackage.cs2
    public final a00<E> iterator() {
        return this.c.iterator();
    }

    @Override // defpackage.an1
    public final void o(Throwable th) throws Throwable {
        CancellationException cancellationExceptionU = U(th, null);
        this.c.a(cancellationExceptionU);
        n(cancellationExceptionU);
    }

    @Override // defpackage.w63
    public final boolean offer(E e) {
        return this.c.offer(e);
    }

    @Override // defpackage.w63
    public final Object send(E e, x90<? super jq3> x90Var) {
        return this.c.send(e, x90Var);
    }

    @Override // defpackage.w63
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo20trySendJP2dKIU(E e) {
        return this.c.mo20trySendJP2dKIU(e);
    }
}
