package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageFetcherSnapshotState;
import defpackage.ad0;
import defpackage.h01;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.o41;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.wz0;
import defpackage.x52;
import defpackage.x90;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", f = "PageFetcherSnapshot.kt", l = {229, 244}, m = "invokeSuspend")
public final class PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1 extends xh3 implements o41<vz0<? super GenerationalViewportHint>, Integer, x90<? super jq3>, Object> {
    public final /* synthetic */ LoadType $loadType$inlined;
    public int I$0;
    private /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ PageFetcherSnapshot this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1(x90 x90Var, PageFetcherSnapshot pageFetcherSnapshot, LoadType loadType) {
        super(3, x90Var);
        this.this$0 = pageFetcherSnapshot;
        this.$loadType$inlined = loadType;
    }

    @Override // defpackage.o41
    public final Object invoke(vz0<? super GenerationalViewportHint> vz0Var, Integer num, x90<? super jq3> x90Var) {
        PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1 pageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1 = new PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1(x90Var, this.this$0, this.$loadType$inlined);
        pageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1.L$0 = vz0Var;
        pageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1.L$1 = num;
        return pageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1.invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        vz0 vz0Var;
        final int iIntValue;
        PageFetcherSnapshotState.Holder holder;
        x52 x52Var;
        tz0<GenerationalViewportHint> wz0Var;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                jk2.r(obj);
                vz0Var = (vz0) this.L$0;
                iIntValue = ((Number) this.L$1).intValue();
                holder = this.this$0.stateHolder;
                x52Var = holder.lock;
                this.L$0 = vz0Var;
                this.L$1 = holder;
                this.L$2 = x52Var;
                this.I$0 = iIntValue;
                this.label = 1;
                if (x52Var.a(this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jk2.r(obj);
                    return jq3.a;
                }
                iIntValue = this.I$0;
                x52Var = (x52) this.L$2;
                holder = (PageFetcherSnapshotState.Holder) this.L$1;
                vz0Var = (vz0) this.L$0;
                jk2.r(obj);
            }
            PageFetcherSnapshotState pageFetcherSnapshotState = holder.state;
            LoadState loadState = pageFetcherSnapshotState.getSourceLoadStates$paging_common().get(this.$loadType$inlined);
            LoadState.NotLoading.Companion companion = LoadState.NotLoading.Companion;
            if (kb.a(loadState, companion.getComplete$paging_common())) {
                wz0Var = new wz0(new GenerationalViewportHint[0]);
            } else {
                if (!(pageFetcherSnapshotState.getSourceLoadStates$paging_common().get(this.$loadType$inlined) instanceof LoadState.Error)) {
                    pageFetcherSnapshotState.getSourceLoadStates$paging_common().set(this.$loadType$inlined, companion.getIncomplete$paging_common());
                }
                x52Var.b(null);
                tz0<ViewportHint> tz0VarHintFor = this.this$0.hintHandler.hintFor(this.$loadType$inlined);
                int i2 = iIntValue == 0 ? 0 : 1;
                if (!(i2 >= 0)) {
                    throw new IllegalArgumentException(ad0.d("Drop count should be non-negative, but had ", i2).toString());
                }
                final h01 h01Var = new h01(tz0VarHintFor, i2);
                wz0Var = new tz0<GenerationalViewportHint>() { // from class: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1

                    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2 implements vz0<ViewportHint> {
                        public final /* synthetic */ int $generationId$inlined;
                        public final /* synthetic */ vz0 $this_unsafeFlow$inlined;

                        /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1$2$1, reason: invalid class name */
                        @ie0(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1$2", f = "PageFetcherSnapshot.kt", l = {137}, m = "emit")
                        public static final class AnonymousClass1 extends z90 {
                            public Object L$0;
                            public int label;
                            public /* synthetic */ Object result;

                            public AnonymousClass1(x90 x90Var) {
                                super(x90Var);
                            }

                            @Override // defpackage.zi
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(vz0 vz0Var, int i) {
                            this.$this_unsafeFlow$inlined = vz0Var;
                            this.$generationId$inlined = i;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // defpackage.vz0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public java.lang.Object emit(androidx.paging.ViewportHint r6, defpackage.x90 r7) throws java.lang.Throwable {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda6$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r7
                                androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1$2$1 r0 = (androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda6$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1$2$1 r0 = new androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda-6$$inlined$map$1$2$1
                                r0.<init>(r7)
                            L18:
                                java.lang.Object r7 = r0.result
                                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L2f
                                if (r2 != r3) goto L27
                                defpackage.jk2.r(r7)
                                goto L46
                            L27:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L2f:
                                defpackage.jk2.r(r7)
                                vz0 r7 = r5.$this_unsafeFlow$inlined
                                androidx.paging.ViewportHint r6 = (androidx.paging.ViewportHint) r6
                                androidx.paging.GenerationalViewportHint r2 = new androidx.paging.GenerationalViewportHint
                                int r4 = r5.$generationId$inlined
                                r2.<init>(r4, r6)
                                r0.label = r3
                                java.lang.Object r6 = r7.emit(r2, r0)
                                if (r6 != r1) goto L46
                                return r1
                            L46:
                                jq3 r6 = defpackage.jq3.a
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda6$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                        }
                    }

                    @Override // defpackage.tz0
                    public Object collect(vz0<? super GenerationalViewportHint> vz0Var2, x90 x90Var) {
                        Object objCollect = h01Var.collect(new AnonymousClass2(vz0Var2, iIntValue), x90Var);
                        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
                    }
                };
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            if (jk2.l(vz0Var, wz0Var, this) == ya0Var) {
                return ya0Var;
            }
            return jq3.a;
        } finally {
            x52Var.b(null);
        }
    }
}
