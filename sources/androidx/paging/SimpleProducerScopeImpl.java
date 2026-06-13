package androidx.paging;

import defpackage.c63;
import defpackage.fp1;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.qa0;
import defpackage.tu;
import defpackage.um1;
import defpackage.w31;
import defpackage.w63;
import defpackage.x90;
import defpackage.xa0;
import defpackage.y31;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleProducerScopeImpl<T> implements SimpleProducerScope<T>, xa0, w63<T> {
    private final /* synthetic */ xa0 $$delegate_0;
    private final w63<T> channel;

    @ie0(c = "androidx.paging.SimpleProducerScopeImpl", f = "SimpleChannelFlow.kt", l = {97}, m = "awaitClose")
    public static final class a extends z90 {
        public w31 a;
        public um1 b;
        public /* synthetic */ Object c;
        public final /* synthetic */ SimpleProducerScopeImpl<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SimpleProducerScopeImpl<T> simpleProducerScopeImpl, x90<? super a> x90Var) {
            super(x90Var);
            this.d = simpleProducerScopeImpl;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.awaitClose(null, this);
        }
    }

    public static final class b extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ tu<jq3> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(tu<? super jq3> tuVar) {
            super(1);
            this.a = tuVar;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            tu<jq3> tuVar = this.a;
            jq3 jq3Var = jq3.a;
            tuVar.resumeWith(jq3Var);
            return jq3Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleProducerScopeImpl(xa0 xa0Var, w63<? super T> w63Var) {
        kb.f(xa0Var, "scope");
        kb.f(w63Var, "channel");
        this.channel = w63Var;
        this.$$delegate_0 = xa0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.SimpleProducerScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object awaitClose(defpackage.w31<defpackage.jq3> r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.SimpleProducerScopeImpl.a
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.SimpleProducerScopeImpl$a r0 = (androidx.paging.SimpleProducerScopeImpl.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            androidx.paging.SimpleProducerScopeImpl$a r0 = new androidx.paging.SimpleProducerScopeImpl$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            w31 r5 = r0.a
            defpackage.jk2.r(r6)     // Catch: java.lang.Throwable -> L75
            goto L63
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            defpackage.jk2.r(r6)
            qa0 r6 = r4.getCoroutineContext()     // Catch: java.lang.Throwable -> L75
            um1$b r2 = um1.b.a     // Catch: java.lang.Throwable -> L75
            qa0$a r6 = r6.get(r2)     // Catch: java.lang.Throwable -> L75
            if (r6 == 0) goto L69
            um1 r6 = (defpackage.um1) r6     // Catch: java.lang.Throwable -> L75
            r0.a = r5     // Catch: java.lang.Throwable -> L75
            r0.b = r6     // Catch: java.lang.Throwable -> L75
            r0.e = r3     // Catch: java.lang.Throwable -> L75
            uu r2 = new uu     // Catch: java.lang.Throwable -> L75
            x90 r0 = defpackage.je0.t(r0)     // Catch: java.lang.Throwable -> L75
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L75
            r2.u()     // Catch: java.lang.Throwable -> L75
            androidx.paging.SimpleProducerScopeImpl$b r0 = new androidx.paging.SimpleProducerScopeImpl$b     // Catch: java.lang.Throwable -> L75
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L75
            r6.n0(r0)     // Catch: java.lang.Throwable -> L75
            java.lang.Object r6 = r2.t()     // Catch: java.lang.Throwable -> L75
            if (r6 != r1) goto L63
            return r1
        L63:
            r5.invoke()
            jq3 r5 = defpackage.jq3.a
            return r5
        L69:
            java.lang.String r6 = "Internal error, context should have a job."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L75
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L75
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L75
            throw r0     // Catch: java.lang.Throwable -> L75
        L75:
            r6 = move-exception
            r5.invoke()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SimpleProducerScopeImpl.awaitClose(w31, x90):java.lang.Object");
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    public boolean close(Throwable th) {
        return this.channel.close(th);
    }

    @Override // androidx.paging.SimpleProducerScope
    public w63<T> getChannel() {
        return this.channel;
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.xa0
    public qa0 getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    public c63<T, w63<T>> getOnSend() {
        return this.channel.getOnSend();
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    public void invokeOnClose(y31<? super Throwable, jq3> y31Var) {
        kb.f(y31Var, "handler");
        this.channel.invokeOnClose(y31Var);
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    public boolean isClosedForSend() {
        return this.channel.isClosedForSend();
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    public boolean offer(T t) {
        return this.channel.offer(t);
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    public Object send(T t, x90<? super jq3> x90Var) {
        return this.channel.send(t, x90Var);
    }

    @Override // androidx.paging.SimpleProducerScope, defpackage.w63
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo20trySendJP2dKIU(T t) {
        return this.channel.mo20trySendJP2dKIU(t);
    }
}
