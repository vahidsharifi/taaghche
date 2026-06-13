package androidx.paging;

import androidx.renderscript.ScriptIntrinsicBLAS;
import defpackage.ie0;
import defpackage.o41;
import defpackage.vz0;
import defpackage.x90;
import defpackage.z90;
import defpackage.zs2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1<T> implements vz0<T> {
    public final /* synthetic */ vz0 $$this$flow$inlined;
    public final /* synthetic */ zs2 $accumulator$inlined;
    public final /* synthetic */ o41 $operation$inlined;

    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1$1, reason: invalid class name */
    @ie0(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1", f = "FlowExt.kt", l = {139, ScriptIntrinsicBLAS.RIGHT}, m = "emit")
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
            return FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.this.emit(null, this);
        }
    }

    public FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1(zs2 zs2Var, o41 o41Var, vz0 vz0Var) {
        this.$accumulator$inlined = zs2Var;
        this.$operation$inlined = o41Var;
        this.$$this$flow$inlined = vz0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(T r8, defpackage.x90<? super defpackage.jq3> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1$1 r0 = (androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1$1 r0 = new androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r9)
            goto L79
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            java.lang.Object r8 = r0.L$1
            zs2 r8 = (defpackage.zs2) r8
            java.lang.Object r2 = r0.L$0
            androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1 r2 = (androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1) r2
            defpackage.jk2.r(r9)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L63
        L41:
            defpackage.jk2.r(r9)
            zs2 r9 = r7.$accumulator$inlined
            T r2 = r9.a
            java.lang.Object r5 = androidx.paging.FlowExtKt.access$getNULL$p()
            if (r2 != r5) goto L50
        L4e:
            r2 = r7
            goto L63
        L50:
            o41 r2 = r7.$operation$inlined
            zs2 r5 = r7.$accumulator$inlined
            T r5 = r5.a
            r0.L$0 = r7
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r8 = r2.invoke(r5, r8, r0)
            if (r8 != r1) goto L4e
            return r1
        L63:
            r9.a = r8
            vz0 r8 = r2.$$this$flow$inlined
            zs2 r9 = r2.$accumulator$inlined
            T r9 = r9.a
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto L79
            return r1
        L79:
            jq3 r8 = defpackage.jq3.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1.emit(java.lang.Object, x90):java.lang.Object");
    }
}
