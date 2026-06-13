package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.fi0;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.qa0;
import defpackage.ql0;
import defpackage.um1;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class PausingDispatcherKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {162}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements m41<xa0, x90<? super T>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Lifecycle c;
        public final /* synthetic */ Lifecycle.State d;
        public final /* synthetic */ m41<xa0, x90<? super T>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Lifecycle lifecycle, Lifecycle.State state, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = lifecycle;
            this.d = state;
            this.e = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, this.d, this.e, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, Object obj) {
            return ((a) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            LifecycleController lifecycleController;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifecycleController = (LifecycleController) this.b;
                try {
                    jk2.r(obj);
                    lifecycleController.finish();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    lifecycleController.finish();
                    throw th;
                }
            }
            jk2.r(obj);
            qa0 coroutineContext = ((xa0) this.b).getCoroutineContext();
            int i2 = um1.w;
            um1 um1Var = (um1) coroutineContext.get(um1.b.a);
            if (um1Var == null) {
                throw new IllegalStateException("when[State] methods should have a parent job".toString());
            }
            PausingDispatcher pausingDispatcher = new PausingDispatcher();
            LifecycleController lifecycleController2 = new LifecycleController(this.c, this.d, pausingDispatcher.dispatchQueue, um1Var);
            try {
                m41<xa0, x90<? super T>, Object> m41Var = this.e;
                this.b = lifecycleController2;
                this.a = 1;
                obj = m80.k(pausingDispatcher, m41Var, this);
                if (obj == ya0Var) {
                    return ya0Var;
                }
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                throw th;
            }
        }
    }

    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        return whenCreated(lifecycle, m41Var, x90Var);
    }

    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        return whenResumed(lifecycle, m41Var, x90Var);
    }

    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        return whenStarted(lifecycle, m41Var, x90Var);
    }

    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        fi0 fi0Var = ql0.a;
        return m80.k(lz1.a.N(), new a(lifecycle, state, m41Var, null), x90Var);
    }

    public static final <T> Object whenCreated(Lifecycle lifecycle, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, m41Var, x90Var);
    }

    public static final <T> Object whenResumed(Lifecycle lifecycle, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, m41Var, x90Var);
    }

    public static final <T> Object whenStarted(Lifecycle lifecycle, m41<? super xa0, ? super x90<? super T>, ? extends Object> m41Var, x90<? super T> x90Var) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, m41Var, x90Var);
    }
}
