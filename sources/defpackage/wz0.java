package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wz0 implements tz0<Object> {
    public final /* synthetic */ Object[] a;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", f = "Builders.kt", l = {114}, m = "collect")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public int b;
        public wz0 d;
        public vz0 e;
        public int f;
        public int g;

        public a(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return wz0.this.collect(null, this);
        }
    }

    public wz0(Object[] objArr) {
        this.a = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0057 -> B:19:0x005a). Please report as a decompilation issue!!! */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super java.lang.Object> r8, defpackage.x90<? super defpackage.jq3> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof wz0.a
            if (r0 == 0) goto L13
            r0 = r9
            wz0$a r0 = (wz0.a) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            wz0$a r0 = new wz0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r8 = r0.g
            int r2 = r0.f
            vz0 r4 = r0.e
            wz0 r5 = r0.d
            defpackage.jk2.r(r9)
            r9 = r4
            goto L5a
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            defpackage.jk2.r(r9)
            java.lang.Object[] r9 = r7.a
            int r9 = r9.length
            r2 = 0
            r5 = r7
            r6 = r9
            r9 = r8
            r8 = r6
        L43:
            if (r2 >= r8) goto L5c
            java.lang.Object[] r4 = r5.a
            r4 = r4[r2]
            r0.d = r5
            r0.e = r9
            r0.f = r2
            r0.g = r8
            r0.b = r3
            java.lang.Object r4 = r9.emit(r4, r0)
            if (r4 != r1) goto L5a
            return r1
        L5a:
            int r2 = r2 + r3
            goto L43
        L5c:
            jq3 r8 = defpackage.jq3.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.collect(vz0, x90):java.lang.Object");
    }
}
