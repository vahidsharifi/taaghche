package androidx.lifecycle;

import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.qa0;
import defpackage.um1;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements xa0 {

    @ie0(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {79}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ m41<xa0, x90<? super jq3>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return LifecycleCoroutineScope.this.new a(this.c, x90Var);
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
                Lifecycle lifecycle$lifecycle_runtime_ktx_release = LifecycleCoroutineScope.this.getLifecycle$lifecycle_runtime_ktx_release();
                m41<xa0, x90<? super jq3>, Object> m41Var = this.c;
                this.a = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_runtime_ktx_release, m41Var, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
        }
    }

    @ie0(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {114}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ m41<xa0, x90<? super jq3>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return LifecycleCoroutineScope.this.new b(this.c, x90Var);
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
                Lifecycle lifecycle$lifecycle_runtime_ktx_release = LifecycleCoroutineScope.this.getLifecycle$lifecycle_runtime_ktx_release();
                m41<xa0, x90<? super jq3>, Object> m41Var = this.c;
                this.a = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_runtime_ktx_release, m41Var, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
        }
    }

    @ie0(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {97}, m = "invokeSuspend")
    public static final class c extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ m41<xa0, x90<? super jq3>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super c> x90Var) {
            super(2, x90Var);
            this.c = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return LifecycleCoroutineScope.this.new c(this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((c) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                Lifecycle lifecycle$lifecycle_runtime_ktx_release = LifecycleCoroutineScope.this.getLifecycle$lifecycle_runtime_ktx_release();
                m41<xa0, x90<? super jq3>, Object> m41Var = this.c;
                this.a = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_runtime_ktx_release, m41Var, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
        }
    }

    @Override // defpackage.xa0
    public abstract /* synthetic */ qa0 getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_runtime_ktx_release();

    public final um1 launchWhenCreated(m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(m41Var, "block");
        return m80.f(this, null, 0, new a(m41Var, null), 3);
    }

    public final um1 launchWhenResumed(m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(m41Var, "block");
        return m80.f(this, null, 0, new b(m41Var, null), 3);
    }

    public final um1 launchWhenStarted(m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(m41Var, "block");
        return m80.f(this, null, 0, new c(m41Var, null), 3);
    }
}
