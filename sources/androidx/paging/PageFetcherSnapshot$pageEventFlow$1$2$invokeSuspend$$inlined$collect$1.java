package androidx.paging;

import defpackage.ie0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.z90;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: loaded from: classes.dex */
public final class PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1<Value> implements vz0<PageEvent<Value>> {
    public final /* synthetic */ SimpleProducerScope $$this$cancelableChannelFlow$inlined;

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    @ie0(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1", f = "PageFetcherSnapshot.kt", l = {136}, m = "emit")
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
            return PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1(SimpleProducerScope simpleProducerScope) {
        this.$$this$cancelableChannelFlow$inlined = simpleProducerScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(androidx.paging.PageEvent<Value> r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1 r0 = (androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1 r0 = new androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            defpackage.jk2.r(r6)
            androidx.paging.PageEvent r5 = (androidx.paging.PageEvent) r5
            androidx.paging.SimpleProducerScope r6 = r4.$$this$cancelableChannelFlow$inlined     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
            r0.label = r3     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
            java.lang.Object r5 = r6.send(r5, r0)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
            if (r5 != r1) goto L3f
            return r1
        L3f:
            jq3 r5 = defpackage.jq3.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1.emit(java.lang.Object, x90):java.lang.Object");
    }
}
