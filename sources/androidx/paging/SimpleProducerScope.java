package androidx.paging;

import defpackage.c63;
import defpackage.jq3;
import defpackage.kb;
import defpackage.qa0;
import defpackage.w31;
import defpackage.w63;
import defpackage.x90;
import defpackage.xa0;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public interface SimpleProducerScope<T> extends xa0, w63<T> {

    public static final class DefaultImpls {
        public static <T> boolean offer(SimpleProducerScope<T> simpleProducerScope, T t) {
            kb.f(simpleProducerScope, "this");
            return w63.a.b(simpleProducerScope, t);
        }
    }

    Object awaitClose(w31<jq3> w31Var, x90<? super jq3> x90Var);

    @Override // defpackage.w63
    /* synthetic */ boolean close(Throwable th);

    w63<T> getChannel();

    @Override // defpackage.xa0
    /* synthetic */ qa0 getCoroutineContext();

    @Override // defpackage.w63
    /* synthetic */ c63 getOnSend();

    @Override // defpackage.w63
    /* synthetic */ void invokeOnClose(y31<? super Throwable, jq3> y31Var);

    @Override // defpackage.w63
    /* synthetic */ boolean isClosedForSend();

    @Override // defpackage.w63
    /* synthetic */ boolean offer(Object obj);

    @Override // defpackage.w63
    /* synthetic */ Object send(Object obj, x90 x90Var);

    @Override // defpackage.w63
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name */
    /* synthetic */ Object mo20trySendJP2dKIU(Object obj);
}
