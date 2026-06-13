package defpackage;

import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.oh2;
import defpackage.t00;
import defpackage.w10;
import ir.mservices.mybook.adapters.checkInBox.CheckInTimerViewHolder;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.presentation.actionbar.CheckInActionbar;
import ir.taaghche.generics.base.d;
import ir.taaghche.register.base.BaseRegisterActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x10 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x10(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        switch (this.a) {
            case 0:
                w10.a aVar = (w10.a) this.b;
                int i2 = CheckInTimerViewHolder.f;
                if (aVar != null) {
                    t00.a aVar2 = (t00.a) aVar;
                    t00 t00Var = t00.this;
                    w00 w00Var = t00Var.b;
                    int i3 = w00.a0;
                    ma0.c(w00Var.h, "Taaghche CheckIn Prize", t00Var.a.coupon);
                    Toast.makeText(t00.this.b.h, "هدیه شما در clipboard کپی شد", 1).show();
                }
                break;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i4 = xq1.K;
                xq1Var.getClass();
                xq1Var.I2(true, new o90(xq1Var, i));
                break;
            case 2:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                sendCommentNewFragment.F = true;
                sendCommentNewFragment.U2();
                sendCommentNewFragment.layout3.post(new n90(sendCommentNewFragment, 3));
                break;
            case 3:
                dk3 dk3Var = (dk3) this.b;
                int i5 = dk3.s;
                dk3Var.getClass();
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < dk3Var.k.getAuthorList().size(); i6++) {
                    bg bgVar = dk3Var.k.getAuthorList().get(i6);
                    arrayList.add(new d.e(bgVar.getFullNameWithTypeString(dk3Var.j), new ie(dk3Var, bgVar, i)));
                }
                dk3Var.j.P(arrayList);
                break;
            case 4:
                d10 d10Var = (d10) this.b;
                int i7 = d10.i;
                d10Var.dismissAllowingStateLoss();
                break;
            case 5:
                oa3 oa3Var = (oa3) this.b;
                int i8 = oa3.m;
                kb.f(oa3Var, "this$0");
                oa3Var.dismissAllowingStateLoss();
                break;
            case 6:
                jr1 jr1Var = (jr1) this.b;
                if (jr1Var.n.isAudioBook()) {
                    jr1Var.e.s(jr1Var.n);
                    jr1Var.e.j();
                } else {
                    jr1Var.d.h(jr1Var.n, false, false, false, false, true, null);
                    jr1Var.d.e();
                }
                break;
            case 7:
                CheckInActionbar.a aVar3 = ((CheckInActionbar) this.b).f0;
                if (aVar3 != null) {
                    aVar3.c();
                }
                break;
            case 8:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar4 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.o3();
                break;
            default:
                BaseRegisterActivity baseRegisterActivity = (BaseRegisterActivity) this.b;
                int i9 = BaseRegisterActivity.q;
                kb.f(baseRegisterActivity, "this$0");
                Fragment fragment = ((NavHostFragment) baseRegisterActivity.k.getValue()).getChildFragmentManager().getFragments().get(0);
                if ((fragment instanceof jj) && !((jj) fragment).v2()) {
                    baseRegisterActivity.onBackPressed();
                    break;
                }
                break;
        }
    }
}
