package defpackage;

import android.os.Handler;
import android.view.View;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import ir.taaghche.generics.base.d;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qj implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qj(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                NoConnectionLayoutBinding noConnectionLayoutBinding = (NoConnectionLayoutBinding) this.b;
                sj sjVar = (sj) this.c;
                int i = sj.z;
                kb.f(noConnectionLayoutBinding, "$this_with");
                kb.f(sjVar, "this$0");
                noConnectionLayoutBinding.retry.c();
                new Handler().postDelayed(new ru1(sjVar, noConnectionLayoutBinding, 2), 300L);
                return;
            case 1:
                ck0 ck0Var = (ck0) this.b;
                jp jpVar = (jp) this.c;
                int i2 = ck0.z;
                kb.f(ck0Var, "this$0");
                p62<nm> p62Var = ck0Var.m;
                if (p62Var == null) {
                    kb.m("bookController");
                    throw null;
                }
                p62Var.g(jpVar, false, false);
                p62<nm> p62Var2 = ck0Var.m;
                if (p62Var2 != null) {
                    p62Var2.e();
                    return;
                } else {
                    kb.m("bookController");
                    throw null;
                }
            case 2:
                NoConnectionLayoutBinding noConnectionLayoutBinding2 = (NoConnectionLayoutBinding) this.b;
                o33 o33Var = (o33) this.c;
                int i3 = o33.B;
                kb.f(noConnectionLayoutBinding2, "$this_apply");
                kb.f(o33Var, "this$0");
                fi0 fi0Var = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new w33(noConnectionLayoutBinding2, o33Var, null), 3);
                return;
            default:
                d dVar = (d) this.b;
                d.a aVar = (d.a) this.c;
                int i4 = d.j;
                dVar.getClass();
                d.e eVar = (d.e) aVar;
                if (eVar.c) {
                    dVar.dismiss();
                }
                View.OnClickListener onClickListener = eVar.b;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
