package androidx.lifecycle;

import defpackage.ah0;
import defpackage.fi0;
import defpackage.fp1;
import defpackage.ic;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.qa0;
import defpackage.ql0;
import defpackage.rh3;
import defpackage.um1;
import defpackage.w31;
import defpackage.x90;
import defpackage.yp0;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
    private BlockRunner<T> blockRunner;
    private EmittedSource emittedSource;

    public static final class a extends fp1 implements w31<jq3> {
        public final /* synthetic */ CoroutineLiveData<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineLiveData<T> coroutineLiveData) {
            super(0);
            this.a = coroutineLiveData;
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            ((CoroutineLiveData) this.a).blockRunner = null;
            return jq3.a;
        }
    }

    @ie0(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {236}, m = "clearSource$lifecycle_livedata_ktx_release")
    public static final class b extends z90 {
        public CoroutineLiveData a;
        public /* synthetic */ Object b;
        public final /* synthetic */ CoroutineLiveData<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineLiveData<T> coroutineLiveData, x90<? super b> x90Var) {
            super(x90Var);
            this.c = coroutineLiveData;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.clearSource$lifecycle_livedata_ktx_release(this);
        }
    }

    @ie0(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {229, 230}, m = "emitSource$lifecycle_livedata_ktx_release")
    public static final class c extends z90 {
        public CoroutineLiveData a;
        public LiveData b;
        public /* synthetic */ Object c;
        public final /* synthetic */ CoroutineLiveData<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CoroutineLiveData<T> coroutineLiveData, x90<? super c> x90Var) {
            super(x90Var);
            this.d = coroutineLiveData;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.emitSource$lifecycle_livedata_ktx_release(null, this);
        }
    }

    public /* synthetic */ CoroutineLiveData(qa0 qa0Var, long j, m41 m41Var, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? yp0.a : qa0Var, (i & 2) != 0 ? 5000L : j, m41Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object clearSource$lifecycle_livedata_ktx_release(defpackage.x90<? super defpackage.jq3> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.lifecycle.CoroutineLiveData.b
            if (r0 == 0) goto L13
            r0 = r5
            androidx.lifecycle.CoroutineLiveData$b r0 = (androidx.lifecycle.CoroutineLiveData.b) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$b r0 = new androidx.lifecycle.CoroutineLiveData$b
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            androidx.lifecycle.CoroutineLiveData r0 = r0.a
            defpackage.jk2.r(r5)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            defpackage.jk2.r(r5)
            androidx.lifecycle.EmittedSource r5 = r4.emittedSource
            if (r5 == 0) goto L43
            r0.a = r4
            r0.d = r3
            java.lang.Object r5 = r5.disposeNow(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            r0 = r4
        L44:
            r5 = 0
            r0.emittedSource = r5
            jq3 r5 = defpackage.jq3.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.CoroutineLiveData.clearSource$lifecycle_livedata_ktx_release(x90):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emitSource$lifecycle_livedata_ktx_release(androidx.lifecycle.LiveData<T> r6, defpackage.x90<? super defpackage.ul0> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.lifecycle.CoroutineLiveData.c
            if (r0 == 0) goto L13
            r0 = r7
            androidx.lifecycle.CoroutineLiveData$c r0 = (androidx.lifecycle.CoroutineLiveData.c) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$c r0 = new androidx.lifecycle.CoroutineLiveData$c
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            androidx.lifecycle.CoroutineLiveData r6 = r0.a
            defpackage.jk2.r(r7)
            goto L5e
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            androidx.lifecycle.LiveData r6 = r0.b
            androidx.lifecycle.CoroutineLiveData r2 = r0.a
            defpackage.jk2.r(r7)
            r7 = r6
            r6 = r2
            goto L50
        L3e:
            defpackage.jk2.r(r7)
            r0.a = r5
            r0.b = r6
            r0.e = r4
            java.lang.Object r7 = r5.clearSource$lifecycle_livedata_ktx_release(r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r7 = r6
            r6 = r5
        L50:
            r0.a = r6
            r2 = 0
            r0.b = r2
            r0.e = r3
            java.lang.Object r7 = androidx.lifecycle.CoroutineLiveDataKt.addDisposableSource(r6, r7, r0)
            if (r7 != r1) goto L5e
            return r1
        L5e:
            androidx.lifecycle.EmittedSource r7 = (androidx.lifecycle.EmittedSource) r7
            r6.emittedSource = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.CoroutineLiveData.emitSource$lifecycle_livedata_ktx_release(androidx.lifecycle.LiveData, x90):java.lang.Object");
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        BlockRunner<T> blockRunner = this.blockRunner;
        if (blockRunner != null) {
            blockRunner.maybeRun();
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        BlockRunner<T> blockRunner = this.blockRunner;
        if (blockRunner != null) {
            blockRunner.cancel();
        }
    }

    public CoroutineLiveData(qa0 qa0Var, long j, m41<? super LiveDataScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(qa0Var, "context");
        kb.f(m41Var, "block");
        int i = um1.w;
        rh3 rh3Var = new rh3((um1) qa0Var.get(um1.b.a));
        fi0 fi0Var = ql0.a;
        this.blockRunner = new BlockRunner<>(this, m41Var, j, ic.b(lz1.a.N().plus(qa0Var).plus(rh3Var)), new a(this));
    }
}
