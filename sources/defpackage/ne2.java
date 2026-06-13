package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.rxjava2.PagingRx__RxPagingDataKt$flatMapAsync$1", f = "RxPagingData.kt", l = {51}, m = "invokeSuspend")
public final class ne2 extends xh3 implements m41<Object, x90<? super Iterable<Object>>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ y31<Object, ob3<Iterable<Object>>> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ne2(y31<Object, ? extends ob3<Iterable<Object>>> y31Var, x90<? super ne2> x90Var) {
        super(2, x90Var);
        this.c = y31Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        ne2 ne2Var = new ne2(this.c, x90Var);
        ne2Var.b = obj;
        return ne2Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(Object obj, x90<? super Iterable<Object>> x90Var) {
        return ((ne2) create(obj, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            ob3<Iterable<Object>> ob3VarInvoke = this.c.invoke(this.b);
            this.a = 1;
            obj = c03.a(ob3VarInvoke, this);
            if (obj == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        kb.e(obj, "transform(it).await()");
        return obj;
    }
}
