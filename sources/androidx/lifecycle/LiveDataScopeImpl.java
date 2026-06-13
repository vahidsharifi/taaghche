package androidx.lifecycle;

import android.annotation.SuppressLint;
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
import defpackage.ul0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class LiveDataScopeImpl<T> implements LiveDataScope<T> {
    private final qa0 coroutineContext;
    private CoroutineLiveData<T> target;

    @ie0(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", l = {100}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ LiveDataScopeImpl<T> b;
        public final /* synthetic */ T c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LiveDataScopeImpl<T> liveDataScopeImpl, T t, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = liveDataScopeImpl;
            this.c = t;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.b, this.c, x90Var);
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
                CoroutineLiveData<T> target$lifecycle_livedata_ktx_release = this.b.getTarget$lifecycle_livedata_ktx_release();
                this.a = 1;
                if (target$lifecycle_livedata_ktx_release.clearSource$lifecycle_livedata_ktx_release(this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            this.b.getTarget$lifecycle_livedata_ktx_release().setValue(this.c);
            return jq3.a;
        }
    }

    @ie0(c = "androidx.lifecycle.LiveDataScopeImpl$emitSource$2", f = "CoroutineLiveData.kt", l = {95}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super ul0>, Object> {
        public int a;
        public final /* synthetic */ LiveDataScopeImpl<T> b;
        public final /* synthetic */ LiveData<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LiveDataScopeImpl<T> liveDataScopeImpl, LiveData<T> liveData, x90<? super b> x90Var) {
            super(2, x90Var);
            this.b = liveDataScopeImpl;
            this.c = liveData;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super ul0> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                CoroutineLiveData<T> target$lifecycle_livedata_ktx_release = this.b.getTarget$lifecycle_livedata_ktx_release();
                LiveData<T> liveData = this.c;
                this.a = 1;
                obj = target$lifecycle_livedata_ktx_release.emitSource$lifecycle_livedata_ktx_release(liveData, this);
                if (obj == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return obj;
        }
    }

    public LiveDataScopeImpl(CoroutineLiveData<T> coroutineLiveData, qa0 qa0Var) {
        kb.f(coroutineLiveData, "target");
        kb.f(qa0Var, "context");
        this.target = coroutineLiveData;
        fi0 fi0Var = ql0.a;
        this.coroutineContext = qa0Var.plus(lz1.a.N());
    }

    @Override // androidx.lifecycle.LiveDataScope
    @SuppressLint({"NullSafeMutableLiveData"})
    public Object emit(T t, x90<? super jq3> x90Var) {
        Object objK = m80.k(this.coroutineContext, new a(this, t, null), x90Var);
        return objK == ya0.COROUTINE_SUSPENDED ? objK : jq3.a;
    }

    @Override // androidx.lifecycle.LiveDataScope
    public Object emitSource(LiveData<T> liveData, x90<? super ul0> x90Var) {
        return m80.k(this.coroutineContext, new b(this, liveData, null), x90Var);
    }

    @Override // androidx.lifecycle.LiveDataScope
    public T getLatestValue() {
        return this.target.getValue();
    }

    public final CoroutineLiveData<T> getTarget$lifecycle_livedata_ktx_release() {
        return this.target;
    }

    public final void setTarget$lifecycle_livedata_ktx_release(CoroutineLiveData<T> coroutineLiveData) {
        kb.f(coroutineLiveData, "<set-?>");
        this.target = coroutineLiveData;
    }
}
