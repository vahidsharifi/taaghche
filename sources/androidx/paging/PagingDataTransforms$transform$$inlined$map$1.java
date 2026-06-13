package androidx.paging;

import defpackage.ie0;
import defpackage.jq3;
import defpackage.m41;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.ya0;
import defpackage.z90;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes.dex */
public final class PagingDataTransforms$transform$$inlined$map$1<R> implements tz0<PageEvent<R>> {
    public final /* synthetic */ tz0 $this_unsafeTransform$inlined;
    public final /* synthetic */ m41 $transform$inlined;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements vz0<PageEvent<T>> {
        public final /* synthetic */ vz0 $this_unsafeFlow$inlined;
        public final /* synthetic */ m41 $transform$inlined;

        /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1, reason: invalid class name */
        @ie0(c = "androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2", f = "PagingDataTransforms.kt", l = {137, 137}, m = "emit")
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

        public AnonymousClass2(vz0 vz0Var, m41 m41Var) {
            this.$this_unsafeFlow$inlined = vz0Var;
            this.$transform$inlined = m41Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.vz0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object emit(java.lang.Object r7, defpackage.x90 r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof androidx.paging.PagingDataTransforms$transform$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1 r0 = (androidx.paging.PagingDataTransforms$transform$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1 r0 = new androidx.paging.PagingDataTransforms$transform$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                defpackage.jk2.r(r8)
                goto L5d
            L2a:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L32:
                java.lang.Object r7 = r0.L$0
                vz0 r7 = (defpackage.vz0) r7
                defpackage.jk2.r(r8)
                goto L51
            L3a:
                defpackage.jk2.r(r8)
                vz0 r8 = r6.$this_unsafeFlow$inlined
                androidx.paging.PageEvent r7 = (androidx.paging.PageEvent) r7
                m41 r2 = r6.$transform$inlined
                r0.L$0 = r8
                r0.label = r4
                java.lang.Object r7 = r2.mo4invoke(r7, r0)
                if (r7 != r1) goto L4e
                return r1
            L4e:
                r5 = r8
                r8 = r7
                r7 = r5
            L51:
                r2 = 0
                r0.L$0 = r2
                r0.label = r3
                java.lang.Object r7 = r7.emit(r8, r0)
                if (r7 != r1) goto L5d
                return r1
            L5d:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$transform$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Object emit$$forInline(Object obj, x90 x90Var) {
            new AnonymousClass1(x90Var);
            this.$this_unsafeFlow$inlined.emit(this.$transform$inlined.mo4invoke((PageEvent) obj, x90Var), x90Var);
            return jq3.a;
        }
    }

    public PagingDataTransforms$transform$$inlined$map$1(tz0 tz0Var, m41 m41Var) {
        this.$this_unsafeTransform$inlined = tz0Var;
        this.$transform$inlined = m41Var;
    }

    @Override // defpackage.tz0
    public Object collect(vz0 vz0Var, x90 x90Var) {
        Object objCollect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(vz0Var, this.$transform$inlined), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }

    public Object collect$$forInline(vz0 vz0Var, x90 x90Var) {
        new z90(x90Var) { // from class: androidx.paging.PagingDataTransforms$transform$$inlined$map$1.1
            public int label;
            public /* synthetic */ Object result;

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return PagingDataTransforms$transform$$inlined$map$1.this.collect(null, this);
            }
        };
        this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(vz0Var, this.$transform$inlined), x90Var);
        return jq3.a;
    }
}
