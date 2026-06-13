package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$configSearchBookHistoryView$1$1", f = "SearchFragment.kt", l = {455, 458, 463}, m = "invokeSuspend")
public final class l33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ o33 b;
    public final /* synthetic */ jp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l33(o33 o33Var, jp jpVar, x90<? super l33> x90Var) {
        super(2, x90Var);
        this.b = o33Var;
        this.c = jpVar;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new l33(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((l33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[RETURN] */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            int r1 = r9.a
            r2 = 800(0x320, double:3.953E-321)
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L26
            if (r1 == r7) goto L22
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            defpackage.jk2.r(r10)
            goto L82
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            defpackage.jk2.r(r10)
            goto L57
        L22:
            defpackage.jk2.r(r10)
            goto L44
        L26:
            defpackage.jk2.r(r10)
            o33 r10 = r9.b
            b33 r10 = r10.s
            if (r10 == 0) goto L3b
            jp r1 = r9.c
            int r1 = r1.getId()
            r8 = 0
            ir.mservices.mybook.core.MainActivity r10 = (ir.mservices.mybook.core.MainActivity) r10
            r10.J0(r1, r8, r4)
        L3b:
            r9.a = r7
            java.lang.Object r10 = defpackage.fp0.p(r2, r9)
            if (r10 != r0) goto L44
            return r0
        L44:
            o33 r10 = r9.b
            int r1 = defpackage.o33.B
            ir.taaghche.features.search.main.SearchViewModel r10 = r10.U2()
            jp r1 = r9.c
            r9.a = r6
            java.lang.Object r10 = r10.a(r1, r9)
            if (r10 != r0) goto L57
            return r0
        L57:
            o33 r10 = r9.b
            jp r1 = r9.c
            int r6 = defpackage.o33.B
            r10.getClass()
            boolean r1 = r1.isAudioBook()
            if (r1 == 0) goto L70
            ir.taaghche.features.search.main.SearchViewModel r10 = r10.U2()
            java.lang.String r1 = "Audio"
            r10.e(r1)
            goto L79
        L70:
            ir.taaghche.features.search.main.SearchViewModel r10 = r10.U2()
            java.lang.String r1 = "Text"
            r10.e(r1)
        L79:
            r9.a = r5
            java.lang.Object r10 = defpackage.fp0.p(r2, r9)
            if (r10 != r0) goto L82
            return r0
        L82:
            o33 r10 = r9.b
            int r0 = defpackage.o33.B
            r10.T2(r7, r4)
            jq3 r10 = defpackage.jq3.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l33.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
