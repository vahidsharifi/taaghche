package androidx.paging;

import defpackage.ie0;
import defpackage.jq3;
import defpackage.m41;
import defpackage.tz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", l = {257}, m = "invokeSuspend")
public final class CachedPageEventFlow$job$1 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ tz0<PageEvent<T>> b;
    public final /* synthetic */ CachedPageEventFlow<T> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CachedPageEventFlow$job$1(tz0<? extends PageEvent<T>> tz0Var, CachedPageEventFlow<T> cachedPageEventFlow, x90<? super CachedPageEventFlow$job$1> x90Var) {
        super(2, x90Var);
        this.b = tz0Var;
        this.c = cachedPageEventFlow;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new CachedPageEventFlow$job$1(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((CachedPageEventFlow$job$1) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to androidx.paging.CachedPageEventFlow$job$1 for r4v1 'this'  x90
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // defpackage.zi
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            int r1 = r4.a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.jk2.r(r5)
            goto L39
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            defpackage.jk2.r(r5)
            tz0<androidx.paging.PageEvent<T>> r5 = r4.b
            androidx.paging.CachedPageEventFlow<T> r1 = r4.c
            androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1 r3 = new androidx.paging.CachedPageEventFlow$job$1$invokeSuspend$$inlined$collect$1
            r3.<init>(r1)
            r4.a = r2
            ys2 r1 = new ys2
            r1.<init>()
            s01 r2 = new s01
            r2.<init>(r3, r1)
            java.lang.Object r5 = r5.collect(r2, r4)
            if (r5 != r0) goto L34
            goto L36
        L34:
            jq3 r5 = defpackage.jq3.a
        L36:
            if (r5 != r0) goto L39
            return r0
        L39:
            jq3 r5 = defpackage.jq3.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.CachedPageEventFlow$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
