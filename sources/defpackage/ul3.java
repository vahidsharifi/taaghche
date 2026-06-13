package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.oh2;
import defpackage.xq1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ul3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ul3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                vl3 vl3Var = (vl3) this.b;
                int[] iArr = vl3.N;
                if (vl3Var.getContext() == null) {
                    return;
                }
                Object context = vl3Var.getContext();
                while (!(context instanceof Activity)) {
                    context = ((ContextWrapper) context).getBaseContext();
                }
                if (context instanceof cr3) {
                    ((cr3) context).a();
                    return;
                } else {
                    ((Activity) context).onBackPressed();
                    return;
                }
            case 1:
                xq1.h hVar = (xq1.h) this.b;
                hVar.y.W();
                hVar.p.b.I(hVar.s.getId(), new dr1(hVar));
                return;
            case 2:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i = SendCommentNewFragment.P;
                sendCommentNewFragment.R2();
                return;
            case 3:
                ym ymVar = (ym) this.b;
                kb.f(ymVar, "this$0");
                ymVar.h.onBackPressed();
                return;
            case 4:
                jk0 jk0Var = (jk0) this.b;
                int i2 = jk0.p;
                kb.f(jk0Var, "this$0");
                jk0Var.z2(false);
                jk0Var.dismissAllowingStateLoss();
                jk0Var.A2();
                jk0Var.y2().h(jk0Var.h);
                int i3 = jk0Var.y2().i.d().id;
                int id = jk0Var.g.getId();
                b60 b60Var = jk0Var.h;
                String str = b60Var.comment;
                int i4 = (int) b60Var.rate;
                Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i5 = calendar.get(11);
                int i6 = calendar.get(12);
                StringBuilder sb = new StringBuilder();
                sb.append(i5);
                sb.append(':');
                sb.append(i6);
                kx0.a(i3, id, str, i4, sb.toString());
                return;
            case 5:
                ck0 ck0Var = (ck0) this.b;
                int i7 = ck0.z;
                kb.f(ck0Var, "this$0");
                if (!wv2.m()) {
                    ck0Var.d.g0(ck0Var.i);
                    return;
                }
                jp jpVar = ck0Var.j;
                if (jpVar == null) {
                    kb.m("item");
                    throw null;
                }
                jp jpVar2 = ck0Var.j;
                if (jpVar2 == null) {
                    kb.m("item");
                    throw null;
                }
                gk0 gk0Var = new gk0(jpVar2, ck0Var.e, ck0Var.f);
                gk0Var.H = new qj(ck0Var, jpVar, 1);
                gk0Var.H2(jpVar, false, -1);
                gk0Var.show(ck0Var.d.getSupportFragmentManager(), "ShowMoreButtonSheetTag");
                int i8 = ck0Var.c.i.d().id;
                bp2 bp2Var = kx0.f;
                if (bp2Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("keyBookMoreClickUserId", i8);
                    bp2Var.c("dsk_more_clicked", bundle);
                    return;
                }
                return;
            case 6:
                qg2 qg2Var = (qg2) this.b;
                int i9 = qg2.o;
                kb.f(qg2Var, "this$0");
                float f = (((int) (10 * qg2Var.m)) - 1) / 10.0f;
                if (f >= 0.5f) {
                    qg2Var.m = f;
                    qg2Var.z2(f);
                    qg2Var.C2(qg2Var.m);
                }
                ug1.i("minus", qg2Var.m);
                return;
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar = oh2.H;
                kb.f(oh2Var, "this$0");
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_dl_one", new Bundle());
                }
                en0 en0Var = oh2Var.C;
                if (en0Var == null) {
                    kb.m("downloadStateSwitcher");
                    throw null;
                }
                dn0 dn0VarB = en0Var.b();
                if (dn0VarB instanceof fn0) {
                    if (wv2.m()) {
                        en0 en0Var2 = oh2Var.C;
                        if (en0Var2 == null) {
                            kb.m("downloadStateSwitcher");
                            throw null;
                        }
                        en0Var2.e();
                    } else {
                        AudioPlayerActivity audioPlayerActivity = oh2Var.i;
                        kb.c(audioPlayerActivity);
                        String string = oh2Var.getResources().getString(R.string.network_error);
                        kb.e(string, "resources.getString(R.string.network_error)");
                        audioPlayerActivity.g0(string);
                    }
                } else if (dn0VarB instanceof cn0) {
                    en0 en0Var3 = oh2Var.C;
                    if (en0Var3 == null) {
                        kb.m("downloadStateSwitcher");
                        throw null;
                    }
                    en0Var3.f();
                } else if (dn0VarB instanceof qm0) {
                    ph2 ph2Var = new ph2(oh2Var);
                    jh2 jh2Var = new jh2();
                    Bundle bundle2 = new Bundle();
                    bundle2.putSerializable("ArgsButtonActions", ph2Var);
                    jh2Var.setArguments(bundle2);
                    jh2Var.show(oh2Var.getParentFragmentManager(), oh2Var.getTag());
                }
                c31 c31Var = oh2Var.B;
                kb.c(c31Var);
                LinearLayout linearLayout = (LinearLayout) c31Var.a.findViewById(R.id.llDownloadFile);
                if (linearLayout != null) {
                    linearLayout.setEnabled(false);
                }
                qh2 qh2Var = new qh2(oh2Var, null);
                fi0 fi0Var = ql0.a;
                m80.f(ic.b(lz1.a), null, 0, new gj0(500L, qh2Var, null), 3);
                return;
        }
    }
}
