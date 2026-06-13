package defpackage;

import androidx.paging.ActiveFlowTracker;
import androidx.paging.PageEvent;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.MulticastedPagingData$accumulated$1", f = "CachedPagingData.kt", l = {44}, m = "invokeSuspend")
public final class c52 extends xh3 implements m41<vz0<? super PageEvent<Object>>, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ e52<Object> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c52(e52<Object> e52Var, x90<? super c52> x90Var) {
        super(2, x90Var);
        this.b = e52Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new c52(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(vz0<? super PageEvent<Object>> vz0Var, x90<? super jq3> x90Var) {
        return ((c52) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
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
                if (activeFlowTracker.onStart(flowType, this) == ya0Var) {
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
