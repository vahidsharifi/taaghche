package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$configSearchHistoryItems$1", f = "SearchFragment.kt", l = {257, 259, 264}, m = "invokeSuspend")
public final class n33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public ArrayList a;
    public int b;
    public final /* synthetic */ o33 c;

    @ie0(c = "ir.taaghche.features.search.main.SearchFragment$configSearchHistoryItems$1$1", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public final /* synthetic */ o33 a;
        public final /* synthetic */ List<jp> b;
        public final /* synthetic */ List<l32> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(o33 o33Var, List<? extends jp> list, List<l32> list2, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = o33Var;
            this.b = list;
            this.c = list2;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(xa0Var, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:86:0x016a  */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 555
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: n33.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n33(o33 o33Var, x90<? super n33> x90Var) {
        super(2, x90Var);
        this.c = o33Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new n33(this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((n33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8 A[RETURN] */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n33.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
