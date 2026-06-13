package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.player.service.linkretreiver.CoroutineTask$execute$1", f = "CoroutineTask.kt", l = {27}, m = "invokeSuspend")
public final class ab0 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ bb0<Object, Object> c;
    public final /* synthetic */ Object[] d;

    @ie0(c = "ir.taaghche.player.service.linkretreiver.CoroutineTask$execute$1$result$1", f = "CoroutineTask.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<Object>, Object> {
        public final /* synthetic */ bb0<Object, Object> a;
        public final /* synthetic */ Object[] b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bb0<Object, Object> bb0Var, Object[] objArr, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = bb0Var;
            this.b = objArr;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, this.b, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<Object> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            bb0<Object, Object> bb0Var = this.a;
            Object[] objArr = this.b;
            return bb0Var.a(Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab0(bb0<Object, Object> bb0Var, Object[] objArr, x90<? super ab0> x90Var) {
        super(2, x90Var);
        this.c = bb0Var;
        this.d = objArr;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        ab0 ab0Var = new ab0(this.c, this.d, x90Var);
        ab0Var.b = obj;
        return ab0Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((ab0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        bb0<Object, Object> bb0Var;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            xa0 xa0Var = (xa0) this.b;
            this.c.getClass();
            dj0 dj0VarA = m80.a(xa0Var, ql0.c, new a(this.c, this.d, null), 2);
            bb0<Object, Object> bb0Var2 = this.c;
            this.b = bb0Var2;
            this.a = 1;
            obj = ((ej0) dj0VarA).m(this);
            if (obj == ya0Var) {
                return ya0Var;
            }
            bb0Var = bb0Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bb0Var = (bb0) this.b;
            jk2.r(obj);
        }
        bb0Var.c(obj);
        return jq3.a;
    }
}
