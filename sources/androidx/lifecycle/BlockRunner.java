package androidx.lifecycle;

import androidx.annotation.MainThread;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import defpackage.fi0;
import defpackage.fp0;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.ql0;
import defpackage.um1;
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class BlockRunner<T> {
    private final m41<LiveDataScope<T>, x90<? super jq3>, Object> block;
    private um1 cancellationJob;
    private final CoroutineLiveData<T> liveData;
    private final w31<jq3> onDone;
    private um1 runningJob;
    private final xa0 scope;
    private final long timeoutInMs;

    @ie0(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ BlockRunner<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BlockRunner<T> blockRunner, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = blockRunner;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.b, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                long j = ((BlockRunner) this.b).timeoutInMs;
                this.a = 1;
                if (fp0.p(j, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            if (!((BlockRunner) this.b).liveData.hasActiveObservers()) {
                um1 um1Var = ((BlockRunner) this.b).runningJob;
                if (um1Var != null) {
                    um1Var.a(null);
                }
                ((BlockRunner) this.b).runningJob = null;
            }
            return jq3.a;
        }
    }

    @ie0(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", l = {178}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ BlockRunner<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BlockRunner<T> blockRunner, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = blockRunner;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            b bVar = new b(this.c, x90Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                LiveDataScopeImpl liveDataScopeImpl = new LiveDataScopeImpl(((BlockRunner) this.c).liveData, ((xa0) this.b).getCoroutineContext());
                m41 m41Var = ((BlockRunner) this.c).block;
                this.a = 1;
                if (m41Var.mo4invoke(liveDataScopeImpl, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            ((BlockRunner) this.c).onDone.invoke();
            return jq3.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BlockRunner(CoroutineLiveData<T> coroutineLiveData, m41<? super LiveDataScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var, long j, xa0 xa0Var, w31<jq3> w31Var) {
        kb.f(coroutineLiveData, "liveData");
        kb.f(m41Var, "block");
        kb.f(xa0Var, "scope");
        kb.f(w31Var, "onDone");
        this.liveData = coroutineLiveData;
        this.block = m41Var;
        this.timeoutInMs = j;
        this.scope = xa0Var;
        this.onDone = w31Var;
    }

    @MainThread
    public final void cancel() {
        if (this.cancellationJob != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun".toString());
        }
        xa0 xa0Var = this.scope;
        fi0 fi0Var = ql0.a;
        this.cancellationJob = m80.f(xa0Var, lz1.a.N(), 0, new a(this, null), 2);
    }

    @MainThread
    public final void maybeRun() {
        um1 um1Var = this.cancellationJob;
        if (um1Var != null) {
            um1Var.a(null);
        }
        this.cancellationJob = null;
        if (this.runningJob != null) {
            return;
        }
        this.runningJob = m80.f(this.scope, null, 0, new b(this, null), 3);
    }
}
