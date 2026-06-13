package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yz0 {

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {51, 62}, m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends z90 {
        public vz0 a;
        public cs2 b;
        public boolean c;
        public /* synthetic */ Object d;
        public int e;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return yz0.a(null, null, false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #0 {all -> 0x0088, blocks: (B:13:0x002c, B:27:0x0063, B:29:0x0067, B:35:0x0075, B:36:0x0076, B:18:0x0041), top: B:51:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #0 {all -> 0x0088, blocks: (B:13:0x002c, B:27:0x0063, B:29:0x0067, B:35:0x0075, B:36:0x0076, B:18:0x0041), top: B:51:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [vz0<? super T>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7, types: [vz0] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v3, types: [vz0] */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0085 -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object a(defpackage.vz0<? super T> r7, defpackage.cs2<? extends T> r8, boolean r9, defpackage.x90<? super defpackage.jq3> r10) {
        /*
            boolean r0 = r10 instanceof yz0.a
            if (r0 == 0) goto L13
            r0 = r10
            yz0$a r0 = (yz0.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            yz0$a r0 = new yz0$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.d
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L49
            if (r2 == r3) goto L3b
            if (r2 != r4) goto L33
            boolean r7 = r0.c
            cs2 r8 = r0.b
            vz0 r9 = r0.a
            defpackage.jk2.r(r10)     // Catch: java.lang.Throwable -> L88
        L2f:
            r6 = r9
            r9 = r7
            r7 = r6
            goto L50
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            boolean r7 = r0.c
            cs2 r8 = r0.b
            vz0 r9 = r0.a
            defpackage.jk2.r(r10)     // Catch: java.lang.Throwable -> L88
            b00 r10 = (defpackage.b00) r10     // Catch: java.lang.Throwable -> L88
            java.lang.Object r10 = r10.a     // Catch: java.lang.Throwable -> L88
            goto L62
        L49:
            defpackage.jk2.r(r10)
            boolean r10 = r7 instanceof defpackage.al3
            if (r10 != 0) goto L96
        L50:
            r0.a = r7     // Catch: java.lang.Throwable -> L8a
            r0.b = r8     // Catch: java.lang.Throwable -> L8a
            r0.c = r9     // Catch: java.lang.Throwable -> L8a
            r0.e = r3     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = r8.e(r0)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r1) goto L5f
            return r1
        L5f:
            r6 = r9
            r9 = r7
            r7 = r6
        L62:
            r2 = 0
            boolean r5 = r10 instanceof b00.a     // Catch: java.lang.Throwable -> L88
            if (r5 == 0) goto L76
            java.lang.Throwable r9 = defpackage.b00.a(r10)     // Catch: java.lang.Throwable -> L88
            if (r9 != 0) goto L75
            if (r7 == 0) goto L72
            defpackage.je0.g(r8, r2)
        L72:
            jq3 r7 = defpackage.jq3.a
            return r7
        L75:
            throw r9     // Catch: java.lang.Throwable -> L88
        L76:
            defpackage.b00.b(r10)     // Catch: java.lang.Throwable -> L88
            r0.a = r9     // Catch: java.lang.Throwable -> L88
            r0.b = r8     // Catch: java.lang.Throwable -> L88
            r0.c = r7     // Catch: java.lang.Throwable -> L88
            r0.e = r4     // Catch: java.lang.Throwable -> L88
            java.lang.Object r10 = r9.emit(r10, r0)     // Catch: java.lang.Throwable -> L88
            if (r10 != r1) goto L2f
            return r1
        L88:
            r9 = move-exception
            goto L8e
        L8a:
            r7 = move-exception
            r6 = r9
            r9 = r7
            r7 = r6
        L8e:
            throw r9     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r7 == 0) goto L95
            defpackage.je0.g(r8, r9)
        L95:
            throw r10
        L96:
            al3 r7 = (defpackage.al3) r7
            java.lang.Throwable r7 = r7.a
            goto L9c
        L9b:
            throw r7
        L9c:
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz0.a(vz0, cs2, boolean, x90):java.lang.Object");
    }
}
