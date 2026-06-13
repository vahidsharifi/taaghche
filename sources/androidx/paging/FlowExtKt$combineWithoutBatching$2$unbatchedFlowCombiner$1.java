package androidx.paging;

import defpackage.ie0;
import defpackage.jq3;
import defpackage.p41;
import defpackage.x90;
import defpackage.xh3;

/* JADX INFO: Add missing generic type declarations: [T1, T2] */
/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1", f = "FlowExt.kt", l = {139, 139}, m = "invokeSuspend")
public final class FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1<T1, T2> extends xh3 implements p41<T1, T2, CombineSource, x90<? super jq3>, Object> {
    public final /* synthetic */ SimpleProducerScope<R> $$this$simpleChannelFlow;
    public final /* synthetic */ p41<T1, T2, CombineSource, x90<? super R>, Object> $transform;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1(SimpleProducerScope<R> simpleProducerScope, p41<? super T1, ? super T2, ? super CombineSource, ? super x90<? super R>, ? extends Object> p41Var, x90<? super FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1> x90Var) {
        super(4, x90Var);
        this.$$this$simpleChannelFlow = simpleProducerScope;
        this.$transform = p41Var;
    }

    @Override // defpackage.p41
    public final Object invoke(T1 t1, T2 t2, CombineSource combineSource, x90<? super jq3> x90Var) {
        FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1 flowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1 = new FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1(this.$$this$simpleChannelFlow, this.$transform, x90Var);
        flowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1.L$0 = t1;
        flowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1.L$1 = t2;
        flowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1.L$2 = combineSource;
        return flowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1.invokeSuspend(jq3.a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1<T1, T2> for r8v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.zi
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            defpackage.jk2.r(r9)
            goto L49
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            java.lang.Object r1 = r8.L$0
            androidx.paging.SimpleProducerScope r1 = (androidx.paging.SimpleProducerScope) r1
            defpackage.jk2.r(r9)
            goto L3e
        L21:
            defpackage.jk2.r(r9)
            java.lang.Object r9 = r8.L$0
            java.lang.Object r1 = r8.L$1
            java.lang.Object r5 = r8.L$2
            androidx.paging.CombineSource r5 = (androidx.paging.CombineSource) r5
            androidx.paging.SimpleProducerScope<R> r6 = r8.$$this$simpleChannelFlow
            p41<T1, T2, androidx.paging.CombineSource, x90<? super R>, java.lang.Object> r7 = r8.$transform
            r8.L$0 = r6
            r8.L$1 = r2
            r8.label = r4
            java.lang.Object r9 = r7.invoke(r9, r1, r5, r8)
            if (r9 != r0) goto L3d
            return r0
        L3d:
            r1 = r6
        L3e:
            r8.L$0 = r2
            r8.label = r3
            java.lang.Object r9 = r1.send(r9, r8)
            if (r9 != r0) goto L49
            return r0
        L49:
            jq3 r9 = defpackage.jq3.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1<T1, T2> for r4v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r5 = r4.L$0
            java.lang.Object r0 = r4.L$1
            java.lang.Object r1 = r4.L$2
            androidx.paging.CombineSource r1 = (androidx.paging.CombineSource) r1
            androidx.paging.SimpleProducerScope<R> r2 = r4.$$this$simpleChannelFlow
            p41<T1, T2, androidx.paging.CombineSource, x90<? super R>, java.lang.Object> r3 = r4.$transform
            java.lang.Object r5 = r3.invoke(r5, r0, r1, r4)
            r2.send(r5, r4)
            jq3 r5 = defpackage.jq3.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
    }
}
