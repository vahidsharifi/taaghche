package defpackage;

import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final class bj0 extends cj {

    @ie0(c = "ir.taaghche.repository.dao.wishlist.DefaultWishListDao", f = "DefaultWishListDao.kt", l = {118}, m = "updateWishList")
    public static final class a extends z90 {
        public bj0 a;
        public l b;
        public cx3 c;
        public /* synthetic */ Object d;
        public int f;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return bj0.this.j(null, null, this);
        }
    }

    public bj0() {
        super(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(io.realm.l r7, defpackage.cx3 r8, defpackage.x90<? super defpackage.jq3> r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof bj0.a
            if (r0 == 0) goto L13
            r0 = r9
            bj0$a r0 = (bj0.a) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            bj0$a r0 = new bj0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.d
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            cx3 r8 = r0.c
            io.realm.l r7 = r0.b
            bj0 r0 = r0.a
            defpackage.jk2.r(r9)
            goto L61
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            defpackage.jk2.r(r9)
            if (r8 == 0) goto L8f
            int[] r9 = r8.toAdd
            if (r9 == 0) goto L60
            r0.a = r6
            r0.b = r7
            r0.c = r8
            r0.f = r4
            int r0 = r9.length
            r2 = 0
        L49:
            if (r2 >= r0) goto L5b
            r4 = r9[r2]
            bx3 r5 = new bx3
            r5.<init>()
            r5.setBookId(r4)
            r7.k0(r5)
            int r2 = r2 + 1
            goto L49
        L5b:
            jq3 r9 = defpackage.jq3.a
            if (r9 != r1) goto L60
            return r1
        L60:
            r0 = r6
        L61:
            int[] r8 = r8.toRemove
            if (r8 == 0) goto L8f
            int r9 = r8.length
        L66:
            if (r3 >= r9) goto L8f
            r1 = r8[r3]
            r0.getClass()
            java.lang.String r2 = "realm"
            defpackage.kb.f(r7, r2)
            java.lang.Class<bx3> r2 = defpackage.bx3.class
            vr2 r2 = r7.m0(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "bookId"
            r2.h(r4, r1)
            java.lang.Object r1 = r2.p()
            bx3 r1 = (defpackage.bx3) r1
            if (r1 == 0) goto L8c
            r1.deleteFromRealm()
        L8c:
            int r3 = r3 + 1
            goto L66
        L8f:
            jq3 r7 = defpackage.jq3.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj0.j(io.realm.l, cx3, x90):java.lang.Object");
    }
}
