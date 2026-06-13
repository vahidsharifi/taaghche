package androidx.paging;

import defpackage.fp1;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.tz0;
import defpackage.um1;
import defpackage.x90;
import defpackage.xh3;
import defpackage.y31;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class CancelableChannelFlowKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.CancelableChannelFlowKt$cancelableChannelFlow$1", f = "CancelableChannelFlow.kt", l = {30}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements m41<SimpleProducerScope<T>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ um1 c;
        public final /* synthetic */ m41<SimpleProducerScope<T>, x90<? super jq3>, Object> d;

        /* JADX INFO: renamed from: androidx.paging.CancelableChannelFlowKt$a$a, reason: collision with other inner class name */
        public static final class C0030a extends fp1 implements y31<Throwable, jq3> {
            public final /* synthetic */ SimpleProducerScope<T> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0030a(SimpleProducerScope<T> simpleProducerScope) {
                super(1);
                this.a = simpleProducerScope;
            }

            @Override // defpackage.y31
            public final jq3 invoke(Throwable th) {
                this.a.close(null);
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(um1 um1Var, m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = um1Var;
            this.d = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, this.d, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create((SimpleProducerScope) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                SimpleProducerScope<T> simpleProducerScope = (SimpleProducerScope) this.b;
                this.c.n0(new C0030a(simpleProducerScope));
                m41<SimpleProducerScope<T>, x90<? super jq3>, Object> m41Var = this.d;
                this.a = 1;
                if (m41Var.mo4invoke(simpleProducerScope, this) == ya0Var) {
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

    public static final <T> tz0<T> cancelableChannelFlow(um1 um1Var, m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(um1Var, "controller");
        kb.f(m41Var, "block");
        return SimpleChannelFlowKt.simpleChannelFlow(new a(um1Var, m41Var, null));
    }
}
