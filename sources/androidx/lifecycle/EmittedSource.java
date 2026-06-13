package androidx.lifecycle;

import androidx.annotation.MainThread;
import defpackage.fi0;
import defpackage.ic;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.ql0;
import defpackage.ul0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class EmittedSource implements ul0 {
    private boolean disposed;
    private final MediatorLiveData<?> mediator;
    private final LiveData<?> source;

    @ie0(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public a(x90<? super a> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return EmittedSource.this.new a(x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(xa0Var, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            EmittedSource.this.removeSource();
            return jq3.a;
        }
    }

    @ie0(c = "androidx.lifecycle.EmittedSource$disposeNow$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public b(x90<? super b> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return EmittedSource.this.new b(x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
            b bVar = (b) create(xa0Var, x90Var);
            jq3 jq3Var = jq3.a;
            bVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            EmittedSource.this.removeSource();
            return jq3.a;
        }
    }

    public EmittedSource(LiveData<?> liveData, MediatorLiveData<?> mediatorLiveData) {
        kb.f(liveData, "source");
        kb.f(mediatorLiveData, "mediator");
        this.source = liveData;
        this.mediator = mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void removeSource() {
        if (this.disposed) {
            return;
        }
        this.mediator.removeSource(this.source);
        this.disposed = true;
    }

    @Override // defpackage.ul0
    public void dispose() {
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a.N()), null, 0, new a(null), 3);
    }

    public final Object disposeNow(x90<? super jq3> x90Var) {
        fi0 fi0Var = ql0.a;
        Object objK = m80.k(lz1.a.N(), new b(null), x90Var);
        return objK == ya0.COROUTINE_SUSPENDED ? objK : jq3.a;
    }
}
