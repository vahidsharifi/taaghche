package defpackage;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import com.google.firebase.messaging.Constants;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
public final class ba0<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver<R, E> {
    public final x90<R> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ba0(x90<? super R> x90Var) {
        super(false);
        kb.f(x90Var, "continuation");
        this.a = x90Var;
    }

    @Override // android.os.OutcomeReceiver
    public final void onError(E e) {
        kb.f(e, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        if (compareAndSet(false, true)) {
            this.a.resumeWith(jk2.k(e));
        }
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(R r) {
        if (compareAndSet(false, true)) {
            this.a.resumeWith(r);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        StringBuilder sbA = p12.a("ContinuationOutcomeReceiver(outcomeReceived = ");
        sbA.append(get());
        sbA.append(')');
        return sbA.toString();
    }
}
