package defpackage;

import defpackage.zx2;
import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getBookInfo$1", f = "SearchViewModel.kt", l = {96, 100, 104}, m = "invokeSuspend")
public final class l53 extends xh3 implements m41<vz0<? super zx2<? extends fo>>, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ SearchViewModel c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l53(SearchViewModel searchViewModel, int i, String str, x90<? super l53> x90Var) {
        super(2, x90Var);
        this.c = searchViewModel;
        this.d = i;
        this.e = str;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        l53 l53Var = new l53(this.c, this.d, this.e, x90Var);
        l53Var.b = obj;
        return l53Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(vz0<? super zx2<? extends fo>> vz0Var, x90<? super jq3> x90Var) {
        return ((l53) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        vz0 vz0Var;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            vz0Var = (vz0) this.b;
            SearchViewModel searchViewModel = this.c;
            o7 o7Var = searchViewModel.b;
            int i2 = this.d;
            String strJ = searchViewModel.c.j();
            kb.e(strJ, "commonServiceProxy.trackingData");
            String str = this.e;
            this.b = vz0Var;
            this.a = 1;
            sg0 sg0Var = (sg0) ((hp) o7Var.a);
            ((fm1) sg0Var.b).getClass();
            obj = m80.k(ql0.c, new qg0(sg0Var, i2, strJ, str, null), this);
            if (obj == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
                return jq3.a;
            }
            vz0Var = (vz0) this.b;
            jk2.r(obj);
        }
        zx2 zx2Var = (zx2) obj;
        if (zx2Var instanceof zx2.b) {
            zx2.b bVar = new zx2.b(((zx2.b) zx2Var).a);
            this.b = null;
            this.a = 2;
            if (vz0Var.emit(bVar, this) == ya0Var) {
                return ya0Var;
            }
        } else if (zx2Var instanceof zx2.c) {
            zx2.c cVar = new zx2.c(((zx2.c) zx2Var).a);
            this.b = null;
            this.a = 3;
            if (vz0Var.emit(cVar, this) == ya0Var) {
                return ya0Var;
            }
        }
        return jq3.a;
    }
}
