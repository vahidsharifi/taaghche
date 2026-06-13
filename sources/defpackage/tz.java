package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {60}, m = "invokeSuspend")
public final class tz extends xh3 implements m41<zk2<Object>, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ uz<Object> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(uz<Object> uzVar, x90<? super tz> x90Var) {
        super(2, x90Var);
        this.c = uzVar;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        tz tzVar = new tz(this.c, x90Var);
        tzVar.b = obj;
        return tzVar;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(zk2<Object> zk2Var, x90<? super jq3> x90Var) {
        return ((tz) create(zk2Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            zk2<? super Object> zk2Var = (zk2) this.b;
            uz<Object> uzVar = this.c;
            this.a = 1;
            if (uzVar.e(zk2Var, this) == ya0Var) {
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
