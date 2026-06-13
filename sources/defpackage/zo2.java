package defpackage;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.b00;

/* JADX INFO: loaded from: classes3.dex */
public final class zo2<T> implements sg3<T> {
    public final long a;
    public yg3 b;
    public final pz<T> c;

    @ie0(c = "kotlinx.coroutines.reactive.ReactiveSubscriber", f = "ReactiveFlow.kt", l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "takeNextOrNull")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ zo2<T> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zo2<T> zo2Var, x90<? super a> x90Var) {
            super(x90Var);
            this.b = zo2Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.c(this);
        }
    }

    public zo2(int i, gs gsVar, long j) {
        this.a = j;
        this.c = (k) ic.a(i == 0 ? 1 : i, gsVar, 4);
    }

    @Override // defpackage.sg3
    public final void a(yg3 yg3Var) {
        this.b = yg3Var;
        if (yg3Var != null) {
            yg3Var.c(this.a);
        } else {
            kb.m("subscription");
            throw null;
        }
    }

    @Override // defpackage.sg3
    public final void b(T t) {
        if (!(this.c.mo20trySendJP2dKIU(t) instanceof b00.b)) {
            return;
        }
        throw new IllegalArgumentException(("Element " + t + " was not added to channel because it was full, " + this.c).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.x90<? super T> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof zo2.a
            if (r0 == 0) goto L13
            r0 = r5
            zo2$a r0 = (zo2.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            zo2$a r0 = new zo2$a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            defpackage.jk2.r(r5)
            b00 r5 = (defpackage.b00) r5
            java.lang.Object r5 = r5.a
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            defpackage.jk2.r(r5)
            pz<T> r5 = r4.c
            r0.c = r3
            java.lang.Object r5 = r5.e(r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            java.lang.Throwable r0 = defpackage.b00.a(r5)
            if (r0 != 0) goto L50
            boolean r0 = r5 instanceof b00.b
            if (r0 == 0) goto L4f
            defpackage.b00.a(r5)
            r5 = 0
        L4f:
            return r5
        L50:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo2.c(x90):java.lang.Object");
    }

    @Override // defpackage.sg3
    public final void onComplete() {
        this.c.close(null);
    }

    @Override // defpackage.sg3
    public final void onError(Throwable th) {
        this.c.close(th);
    }
}
