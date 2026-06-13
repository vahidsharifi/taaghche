package androidx.paging;

import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.m41;
import defpackage.ta0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.z90;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncPagingDataDiffer$differBase$1<T> extends PagingDataDiffer<T> {
    public final /* synthetic */ AsyncPagingDataDiffer<T> this$0;

    @ie0(c = "androidx.paging.AsyncPagingDataDiffer$differBase$1", f = "AsyncPagingDataDiffer.kt", l = {98}, m = "presentNewList")
    public static final class a extends z90 {
        public AsyncPagingDataDiffer$differBase$1 a;
        public NullPaddedList b;
        public NullPaddedList c;
        public w31 d;
        public int e;
        public /* synthetic */ Object f;
        public int h;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= Integer.MIN_VALUE;
            return AsyncPagingDataDiffer$differBase$1.this.presentNewList(null, null, 0, null, this);
        }
    }

    @ie0(c = "androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1", f = "AsyncPagingDataDiffer.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super NullPaddedDiffResult>, Object> {
        public final /* synthetic */ NullPaddedList<T> a;
        public final /* synthetic */ NullPaddedList<T> b;
        public final /* synthetic */ AsyncPagingDataDiffer<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, AsyncPagingDataDiffer<T> asyncPagingDataDiffer, x90<? super b> x90Var) {
            super(2, x90Var);
            this.a = nullPaddedList;
            this.b = nullPaddedList2;
            this.c = asyncPagingDataDiffer;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.a, this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super NullPaddedDiffResult> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return NullPaddedListDiffHelperKt.computeDiff(this.a, this.b, ((AsyncPagingDataDiffer) this.c).diffCallback);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncPagingDataDiffer$differBase$1(AsyncPagingDataDiffer<T> asyncPagingDataDiffer, DifferCallback differCallback, ta0 ta0Var) {
        super(differCallback, ta0Var);
        this.this$0 = asyncPagingDataDiffer;
    }

    @Override // androidx.paging.PagingDataDiffer
    public boolean postEvents() {
        return this.this$0.getInGetItem$paging_runtime_release();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.PagingDataDiffer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object presentNewList(androidx.paging.NullPaddedList<T> r7, androidx.paging.NullPaddedList<T> r8, int r9, defpackage.w31<defpackage.jq3> r10, defpackage.x90<? super java.lang.Integer> r11) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r11 instanceof androidx.paging.AsyncPagingDataDiffer$differBase$1.a
            if (r0 == 0) goto L13
            r0 = r11
            androidx.paging.AsyncPagingDataDiffer$differBase$1$a r0 = (androidx.paging.AsyncPagingDataDiffer$differBase$1.a) r0
            int r1 = r0.h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.h = r1
            goto L18
        L13:
            androidx.paging.AsyncPagingDataDiffer$differBase$1$a r0 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r9 = r0.e
            w31 r10 = r0.d
            androidx.paging.NullPaddedList r8 = r0.c
            androidx.paging.NullPaddedList r7 = r0.b
            androidx.paging.AsyncPagingDataDiffer$differBase$1 r0 = r0.a
            defpackage.jk2.r(r11)
            goto L8d
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            defpackage.jk2.r(r11)
            int r11 = r7.getSize()
            r2 = 0
            if (r11 != 0) goto L55
            r10.invoke()
            androidx.paging.AsyncPagingDataDiffer<T> r7 = r6.this$0
            androidx.paging.DifferCallback r7 = r7.getDifferCallback$paging_runtime_release()
            int r8 = r8.getSize()
            r7.onInserted(r2, r8)
            goto La4
        L55:
            int r11 = r8.getSize()
            if (r11 != 0) goto L6c
            r10.invoke()
            androidx.paging.AsyncPagingDataDiffer<T> r8 = r6.this$0
            androidx.paging.DifferCallback r8 = r8.getDifferCallback$paging_runtime_release()
            int r7 = r7.getSize()
            r8.onRemoved(r2, r7)
            goto La4
        L6c:
            androidx.paging.AsyncPagingDataDiffer<T> r11 = r6.this$0
            ta0 r11 = androidx.paging.AsyncPagingDataDiffer.access$getWorkerDispatcher$p(r11)
            androidx.paging.AsyncPagingDataDiffer$differBase$1$b r2 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$b
            androidx.paging.AsyncPagingDataDiffer<T> r5 = r6.this$0
            r2.<init>(r7, r8, r5, r4)
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.d = r10
            r0.e = r9
            r0.h = r3
            java.lang.Object r11 = defpackage.m80.k(r11, r2, r0)
            if (r11 != r1) goto L8c
            return r1
        L8c:
            r0 = r6
        L8d:
            androidx.paging.NullPaddedDiffResult r11 = (androidx.paging.NullPaddedDiffResult) r11
            r10.invoke()
            androidx.paging.AsyncPagingDataDiffer<T> r10 = r0.this$0
            androidx.recyclerview.widget.ListUpdateCallback r10 = androidx.paging.AsyncPagingDataDiffer.access$getUpdateCallback$p(r10)
            androidx.paging.NullPaddedListDiffHelperKt.dispatchDiff(r7, r10, r8, r11)
            int r7 = androidx.paging.NullPaddedListDiffHelperKt.transformAnchorIndex(r7, r11, r8, r9)
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r7)
        La4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AsyncPagingDataDiffer$differBase$1.presentNewList(androidx.paging.NullPaddedList, androidx.paging.NullPaddedList, int, w31, x90):java.lang.Object");
    }
}
