package defpackage;

import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getSuggestion$1", f = "SearchViewModel.kt", l = {43, 45, 47, 48, 55, 56}, m = "invokeSuspend")
public final class n53 extends xh3 implements m41<vz0<? super zx2<? extends x43>>, x90<? super jq3>, Object> {
    public zx2 a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ SearchViewModel d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n53(SearchViewModel searchViewModel, String str, x90<? super n53> x90Var) {
        super(2, x90Var);
        this.d = searchViewModel;
        this.e = str;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        n53 n53Var = new n53(this.d, this.e, x90Var);
        n53Var.c = obj;
        return n53Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(vz0<? super zx2<? extends x43>> vz0Var, x90<? super jq3> x90Var) {
        return ((n53) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8 A[RETURN] */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n53.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
