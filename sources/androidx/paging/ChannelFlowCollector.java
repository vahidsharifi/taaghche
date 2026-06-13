package androidx.paging;

import defpackage.jq3;
import defpackage.kb;
import defpackage.vz0;
import defpackage.w63;
import defpackage.x90;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class ChannelFlowCollector<T> implements vz0<T> {
    private final w63<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowCollector(w63<? super T> w63Var) {
        kb.f(w63Var, "channel");
        this.channel = w63Var;
    }

    @Override // defpackage.vz0
    public Object emit(T t, x90<? super jq3> x90Var) {
        Object objSend = getChannel().send(t, x90Var);
        return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
    }

    public final w63<T> getChannel() {
        return this.channel;
    }
}
