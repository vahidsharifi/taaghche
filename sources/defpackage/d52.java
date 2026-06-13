package defpackage;

import androidx.paging.ActiveFlowTracker;
import androidx.paging.PageEvent;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.MulticastedPagingData$accumulated$2", f = "CachedPagingData.kt", l = {46}, m = "invokeSuspend")
public final class d52 extends xh3 implements o41<vz0<? super PageEvent<Object>>, Throwable, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ e52<Object> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d52(e52<Object> e52Var, x90<? super d52> x90Var) {
        super(3, x90Var);
        this.b = e52Var;
    }

    @Override // defpackage.o41
    public final Object invoke(vz0<? super PageEvent<Object>> vz0Var, Throwable th, x90<? super jq3> x90Var) {
        return new d52(this.b, x90Var).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            ActiveFlowTracker activeFlowTracker = this.b.c;
            if (activeFlowTracker != null) {
                ActiveFlowTracker.FlowType flowType = ActiveFlowTracker.FlowType.PAGE_EVENT_FLOW;
                this.a = 1;
                if (activeFlowTracker.onComplete(flowType, this) == ya0Var) {
                    return ya0Var;
                }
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
