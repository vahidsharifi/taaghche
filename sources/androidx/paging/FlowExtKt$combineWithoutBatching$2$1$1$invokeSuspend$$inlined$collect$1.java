package androidx.paging;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.t81;
import defpackage.vz0;
import defpackage.x90;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1 implements vz0<Object> {
    public final /* synthetic */ int $index$inlined;
    public final /* synthetic */ UnbatchedFlowCombiner $unbatchedFlowCombiner$inlined;

    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    @ie0(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1", f = "FlowExt.kt", l = {TsExtractor.TS_STREAM_TYPE_E_AC3, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
    public static final class AnonymousClass1 extends z90 {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1(UnbatchedFlowCombiner unbatchedFlowCombiner, int i) {
        this.$unbatchedFlowCombiner$inlined = unbatchedFlowCombiner;
        this.$index$inlined = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1$1 r0 = (androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1$1 r0 = new androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r7)
            goto L4f
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            defpackage.jk2.r(r7)
            goto L46
        L36:
            defpackage.jk2.r(r7)
            androidx.paging.UnbatchedFlowCombiner r7 = r5.$unbatchedFlowCombiner$inlined
            int r2 = r5.$index$inlined
            r0.label = r4
            java.lang.Object r6 = r7.onNext(r2, r6, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            r0.label = r3
            java.lang.Object r6 = defpackage.t81.v(r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            jq3 r6 = defpackage.jq3.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1$invokeSuspend$$inlined$collect$1.emit(java.lang.Object, x90):java.lang.Object");
    }

    public Object emit$$forInline(Object obj, x90 x90Var) throws Throwable {
        new AnonymousClass1(x90Var);
        this.$unbatchedFlowCombiner$inlined.onNext(this.$index$inlined, obj, x90Var);
        t81.v(x90Var);
        return jq3.a;
    }
}
