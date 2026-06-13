package defpackage;

import android.view.View;
import android.widget.Toast;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import defpackage.cw3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.taaghche.repository.model.api.IApiRepository;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sy implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sy(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 3;
        switch (this.a) {
            case 0:
                uy uyVar = (uy) this.b;
                int i2 = uy.k;
                kb.f(uyVar, "this$0");
                w31<jq3> w31Var = uyVar.i;
                if (w31Var == null) {
                    kb.m("onDismiss");
                    throw null;
                }
                w31Var.invoke();
                uyVar.dismiss();
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i3 = xq1.K;
                xq1Var.getClass();
                ic.l(ProductAction.ACTION_REMOVE);
                xq1Var.J.Q(xq1Var.getResources().getString(R.string.remove_sample_confirmation), xq1Var.getResources().getString(R.string.remove_sample), xq1Var.getResources().getString(R.string.cancel), new xy(xq1Var, 1));
                return;
            case 2:
                ds3 ds3Var = (ds3) this.b;
                int i4 = ds3.C;
                ds3Var.h.W();
                IApiRepository iApiRepository = ds3Var.p.b;
                int id = ds3Var.q.getId();
                ArrayList arrayList = new ArrayList();
                for (qs1 qs1Var : ds3Var.r) {
                    if (qs1Var.isChecked()) {
                        arrayList.add(Integer.valueOf(qs1Var.getId()));
                    }
                }
                iApiRepository.F(new er3(id, arrayList), new bs3(ds3Var));
                return;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                if (sendCommentNewFragment.C == 3) {
                    sendCommentNewFragment.C = 0;
                } else {
                    sendCommentNewFragment.C = 3;
                }
                sendCommentNewFragment.V2();
                return;
            case 4:
                ((sm) this.b).k.j();
                return;
            case 5:
                ((dk3) this.b).m.c();
                return;
            case 6:
                g10 g10Var = (g10) this.b;
                int i5 = g10.y;
                g10Var.h.onBackPressed();
                return;
            case 7:
                es1 es1Var = (es1) this.b;
                int i6 = es1.x0;
                es1Var.h.Q(es1Var.getResources().getString(R.string.remove_all_sample), es1Var.getResources().getString(R.string.remove), es1Var.getResources().getString(R.string.close), new sq1(es1Var, i));
                return;
            case 8:
                cw3 cw3Var = (cw3) this.b;
                cw3.a aVar = cw3.E;
                kb.f(cw3Var, "this$0");
                cw3Var.h.onBackPressed();
                return;
            case 9:
                g63 g63Var = (g63) this.b;
                int i7 = g63.y;
                kb.f(g63Var, "this$0");
                g63Var.dismissAllowingStateLoss();
                return;
            case 10:
                QuoteViewHolder quoteViewHolder = (QuoteViewHolder) this.b;
                if (ma0.l(quoteViewHolder.c)) {
                    Toast.makeText(quoteViewHolder.c, R.string.success, 0).show();
                    return;
                } else {
                    Toast.makeText(quoteViewHolder.c, R.string.network_connection_error, 0).show();
                    return;
                }
            case 11:
                gf gfVar = (gf) this.b;
                int i8 = gf.o;
                kb.f(gfVar, "this$0");
                gfVar.A2(false);
                return;
            default:
                eh2 eh2Var = (eh2) this.b;
                int i9 = eh2.e;
                kb.f(eh2Var, "this$0");
                gf gfVar2 = eh2Var.b;
                if (gfVar2 == null) {
                    kb.m("parentFragment");
                    throw null;
                }
                gfVar2.V2();
                eh2Var.d(false);
                ug1.j("panel");
                return;
        }
    }
}
