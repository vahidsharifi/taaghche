package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import defpackage.ba0;
import defpackage.kb;
import defpackage.x90;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(31)
public final class OutcomeReceiverKt {
    @RequiresApi(31)
    public static final <R, E extends Throwable> OutcomeReceiver<R, E> asOutcomeReceiver(x90<? super R> x90Var) {
        kb.f(x90Var, "<this>");
        return new ba0(x90Var);
    }
}
