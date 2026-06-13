package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.fi0;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.l;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.qa0;
import defpackage.ql0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {
    private final qa0 coroutineContext;
    private final Lifecycle lifecycle;

    @ie0(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public /* synthetic */ Object a;

        public a(x90<? super a> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = LifecycleCoroutineScopeImpl.this.new a(x90Var);
            aVar.a = obj;
            return aVar;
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
            xa0 xa0Var = (xa0) this.a;
            if (LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_runtime_ktx_release().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_runtime_ktx_release().addObserver(LifecycleCoroutineScopeImpl.this);
            } else {
                l.c(xa0Var.getCoroutineContext(), null);
            }
            return jq3.a;
        }
    }

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, qa0 qa0Var) {
        kb.f(lifecycle, "lifecycle");
        kb.f(qa0Var, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = qa0Var;
        if (getLifecycle$lifecycle_runtime_ktx_release().getCurrentState() == Lifecycle.State.DESTROYED) {
            l.c(getCoroutineContext(), null);
        }
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope, defpackage.xa0
    public qa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope
    public Lifecycle getLifecycle$lifecycle_runtime_ktx_release() {
        return this.lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        kb.f(lifecycleOwner, "source");
        kb.f(event, "event");
        if (getLifecycle$lifecycle_runtime_ktx_release().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle$lifecycle_runtime_ktx_release().removeObserver(this);
            l.c(getCoroutineContext(), null);
        }
    }

    public final void register() {
        fi0 fi0Var = ql0.a;
        m80.f(this, lz1.a.N(), 0, new a(null), 2);
    }
}
