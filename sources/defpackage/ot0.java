package defpackage;

import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ot0<T extends kb> {
    public final rt0 a;
    public final ut0<T> b;

    /* JADX INFO: loaded from: classes3.dex */
    @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribe$1", f = "EventFlowBuilderImpel.kt", l = {36, 38}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super um1>, Object> {
        public int a;
        public final /* synthetic */ ot0<T> b;
        public final /* synthetic */ y31<T, jq3> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ot0<T> ot0Var, y31<? super T, jq3> y31Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = ot0Var;
            this.c = y31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super um1> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    jk2.r(obj);
                    return (um1) obj;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
                return (um1) obj;
            }
            jk2.r(obj);
            ot0<T> ot0Var = this.b;
            ut0<T> ut0Var = ot0Var.b;
            if (ut0Var.e) {
                y31<T, jq3> y31Var = this.c;
                this.a = 1;
                obj = m80.f(ic.b(ut0Var.b.plus(ky0.a())), null, 0, new qt0(ot0Var, y31Var, null), 3);
                if (obj == ya0Var) {
                    return ya0Var;
                }
                return (um1) obj;
            }
            y31<T, jq3> y31Var2 = this.c;
            this.a = 2;
            obj = m80.f(ic.b(ut0Var.b.plus(ky0.a())), null, 0, new pt0(ot0Var, y31Var2, null), 3);
            if (obj == ya0Var) {
                return ya0Var;
            }
            return (um1) obj;
        }
    }

    public ot0(rt0 rt0Var, ut0<T> ut0Var) {
        kb.f(rt0Var, "eventFlowBus");
        this.a = rt0Var;
        this.b = ut0Var;
    }

    public final um1 a(y31<? super T, jq3> y31Var) {
        kb.f(y31Var, "eventAction");
        return (um1) m80.i(new a(this, y31Var, null));
    }
}
