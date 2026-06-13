package androidx.paging;

import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.m41;
import defpackage.tz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", l = {222}, m = "invokeSuspend")
public final class FlowExtKt$combineWithoutBatching$2$1$1 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public final /* synthetic */ SimpleProducerScope<R> $$this$simpleChannelFlow;
    public final /* synthetic */ tz0<Object> $flow;
    public final /* synthetic */ AtomicInteger $incompleteFlows;
    public final /* synthetic */ int $index;
    public final /* synthetic */ UnbatchedFlowCombiner<T1, T2> $unbatchedFlowCombiner;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtKt$combineWithoutBatching$2$1$1(tz0<? extends Object> tz0Var, AtomicInteger atomicInteger, SimpleProducerScope<R> simpleProducerScope, UnbatchedFlowCombiner<T1, T2> unbatchedFlowCombiner, int i, x90<? super FlowExtKt$combineWithoutBatching$2$1$1> x90Var) {
        super(2, x90Var);
        this.$flow = tz0Var;
        this.$incompleteFlows = atomicInteger;
        this.$$this$simpleChannelFlow = simpleProducerScope;
        this.$unbatchedFlowCombiner = unbatchedFlowCombiner;
        this.$index = i;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new FlowExtKt$combineWithoutBatching$2$1$1(this.$flow, this.$incompleteFlows, this.$$this$simpleChannelFlow, this.$unbatchedFlowCombiner, this.$index, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((FlowExtKt$combineWithoutBatching$2$1$1) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        AtomicInteger atomicInteger;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                jk2.r(obj);
                tz0<Object> tz0Var = this.$flow;
                FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1 flowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1 = new FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1(this.$unbatchedFlowCombiner, this.$index);
                this.label = 1;
                if (tz0Var.collect(flowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.$$this$simpleChannelFlow.close(null);
            }
            return jq3.a;
        } finally {
            if (this.$incompleteFlows.decrementAndGet() == 0) {
                this.$$this$simpleChannelFlow.close(null);
            }
        }
    }
}
