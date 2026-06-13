package androidx.paging;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.ie0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xh1;
import defpackage.z90;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1<T> implements vz0<xh1<? extends PageEvent<T>>> {
    public final /* synthetic */ CachedPageEventFlow this$0;

    /* JADX INFO: renamed from: androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    @ie0(c = "androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1", f = "CachedPageEventFlow.kt", l = {TsExtractor.TS_STREAM_TYPE_E_AC3, 136}, m = "emit")
    public static final class AnonymousClass1 extends z90 {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1(CachedPageEventFlow cachedPageEventFlow) {
        this.this$0 = cachedPageEventFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(defpackage.xh1<? extends androidx.paging.PageEvent<T>> r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1$1 r0 = (androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1$1 r0 = new androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r7)
            goto L6b
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$1
            xh1 r6 = (defpackage.xh1) r6
            java.lang.Object r2 = r0.L$0
            androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1 r2 = (androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1) r2
            defpackage.jk2.r(r7)
            goto L57
        L3e:
            defpackage.jk2.r(r7)
            xh1 r6 = (defpackage.xh1) r6
            androidx.paging.CachedPageEventFlow r7 = r5.this$0
            v52 r7 = androidx.paging.CachedPageEventFlow.access$getMutableSharedSrc$p(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r7.emit(r6, r0)
            if (r7 != r1) goto L56
            return r1
        L56:
            r2 = r5
        L57:
            androidx.paging.CachedPageEventFlow r7 = r2.this$0
            ez0 r7 = androidx.paging.CachedPageEventFlow.access$getPageController$p(r7)
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r7.b(r6, r0)
            if (r6 != r1) goto L6b
            return r1
        L6b:
            jq3 r6 = defpackage.jq3.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1.emit(java.lang.Object, x90):java.lang.Object");
    }
}
