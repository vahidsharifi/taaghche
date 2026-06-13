package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.ju;
import defpackage.kb;
import defpackage.m41;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.zk2;

/* JADX INFO: loaded from: classes.dex */
public final class FlowExtKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements m41<zk2<? super T>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Lifecycle c;
        public final /* synthetic */ Lifecycle.State d;
        public final /* synthetic */ tz0<T> e;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend")
        public static final class C0024a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public int a;
            public final /* synthetic */ tz0<T> b;
            public final /* synthetic */ zk2<T> c;

            /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$a$a$a, reason: collision with other inner class name */
            public static final class C0025a<T> implements vz0 {
                public final /* synthetic */ zk2<T> a;

                /* JADX WARN: Multi-variable type inference failed */
                public C0025a(zk2<? super T> zk2Var) {
                    this.a = zk2Var;
                }

                @Override // defpackage.vz0
                public final Object emit(T t, x90<? super jq3> x90Var) {
                    Object objSend = this.a.send(t, x90Var);
                    return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0024a(tz0<? extends T> tz0Var, zk2<? super T> zk2Var, x90<? super C0024a> x90Var) {
                super(2, x90Var);
                this.b = tz0Var;
                this.c = zk2Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new C0024a(this.b, this.c, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                return ((C0024a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    jk2.r(obj);
                    tz0<T> tz0Var = this.b;
                    C0025a c0025a = new C0025a(this.c);
                    this.a = 1;
                    if (tz0Var.collect(c0025a, this) == ya0Var) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Lifecycle lifecycle, Lifecycle.State state, tz0<? extends T> tz0Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = lifecycle;
            this.d = state;
            this.e = tz0Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, this.d, this.e, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create((zk2) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            zk2 zk2Var;
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                zk2 zk2Var2 = (zk2) this.b;
                Lifecycle lifecycle = this.c;
                Lifecycle.State state = this.d;
                C0024a c0024a = new C0024a(this.e, zk2Var2, null);
                this.b = zk2Var2;
                this.a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c0024a, this) == ya0Var) {
                    return ya0Var;
                }
                zk2Var = zk2Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zk2Var = (zk2) this.b;
                jk2.r(obj);
            }
            zk2Var.close(null);
            return jq3.a;
        }
    }

    public static final <T> tz0<T> flowWithLifecycle(tz0<? extends T> tz0Var, Lifecycle lifecycle, Lifecycle.State state) {
        kb.f(tz0Var, "<this>");
        kb.f(lifecycle, "lifecycle");
        kb.f(state, "minActiveState");
        return new ju(new a(lifecycle, state, tz0Var, null));
    }

    public static /* synthetic */ tz0 flowWithLifecycle$default(tz0 tz0Var, Lifecycle lifecycle, Lifecycle.State state, int i, Object obj) {
        if ((i & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(tz0Var, lifecycle, state);
    }
}
