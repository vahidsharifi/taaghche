package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$startSearch$1$1$1", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
public final class x33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public final /* synthetic */ o33 a;
    public final /* synthetic */ zx2<x43> b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x33(o33 o33Var, zx2<x43> zx2Var, String str, x90<? super x33> x90Var) {
        super(2, x90Var);
        this.a = o33Var;
        this.b = zx2Var;
        this.c = str;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new x33(this.a, this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((x33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x33.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
