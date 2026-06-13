package androidx.lifecycle;

import androidx.annotation.RequiresApi;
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
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.yp0;
import java.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class CoroutineLiveDataKt {
    public static final long DEFAULT_TIMEOUT = 5000;

    @ie0(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super EmittedSource>, Object> {
        public final /* synthetic */ MediatorLiveData<T> a;
        public final /* synthetic */ LiveData<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediatorLiveData<T> mediatorLiveData, LiveData<T> liveData, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = mediatorLiveData;
            this.b = liveData;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, this.b, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super EmittedSource> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            final MediatorLiveData<T> mediatorLiveData = this.a;
            mediatorLiveData.addSource(this.b, new Observer() { // from class: va0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    mediatorLiveData.setValue(obj2);
                }
            });
            return new EmittedSource(this.b, this.a);
        }
    }

    public static final <T> Object addDisposableSource(MediatorLiveData<T> mediatorLiveData, LiveData<T> liveData, x90<? super EmittedSource> x90Var) {
        fi0 fi0Var = ql0.a;
        return m80.k(lz1.a.N(), new a(mediatorLiveData, liveData, null), x90Var);
    }

    public static final <T> LiveData<T> liveData(qa0 qa0Var, long j, m41<? super LiveDataScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(qa0Var, "context");
        kb.f(m41Var, "block");
        return new CoroutineLiveData(qa0Var, j, m41Var);
    }

    public static /* synthetic */ LiveData liveData$default(qa0 qa0Var, long j, m41 m41Var, int i, Object obj) {
        if ((i & 1) != 0) {
            qa0Var = yp0.a;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return liveData(qa0Var, j, m41Var);
    }

    @RequiresApi(26)
    public static final <T> LiveData<T> liveData(qa0 qa0Var, Duration duration, m41<? super LiveDataScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(qa0Var, "context");
        kb.f(duration, "timeout");
        kb.f(m41Var, "block");
        return new CoroutineLiveData(qa0Var, Api26Impl.INSTANCE.toMillis(duration), m41Var);
    }

    public static /* synthetic */ LiveData liveData$default(qa0 qa0Var, Duration duration, m41 m41Var, int i, Object obj) {
        if ((i & 1) != 0) {
            qa0Var = yp0.a;
        }
        return liveData(qa0Var, duration, m41Var);
    }
}
