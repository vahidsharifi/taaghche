package defpackage;

import android.util.SparseArray;
import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getQuickLinks$1", f = "SearchViewModel.kt", l = {77, 80, 82, 83, 87, 89}, m = "invokeSuspend")
public final class m53 extends xh3 implements m41<vz0<? super zx2<? extends SparseArray<hy>>>, x90<? super jq3>, Object> {
    public zx2 a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ SearchViewModel d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m53(SearchViewModel searchViewModel, x90<? super m53> x90Var) {
        super(2, x90Var);
        this.d = searchViewModel;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        m53 m53Var = new m53(this.d, x90Var);
        m53Var.c = obj;
        return m53Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(vz0<? super zx2<? extends SparseArray<hy>>> vz0Var, x90<? super jq3> x90Var) {
        return ((m53) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015e A[RETURN] */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m53.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
