package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.xq1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yy implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        switch (this.a) {
            case 0:
                zy zyVar = (zy) this.b;
                int i2 = zy.q;
                zyVar.C2(1);
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i3 = xq1.K;
                xq1Var.getClass();
                xq1.h hVar = new xq1.h();
                hVar.setArguments(xq1Var.B.serialize(new Bundle()));
                hVar.show(xq1Var.J.getSupportFragmentManager(), "DeleteChoiceBottomSheet");
                return;
            case 2:
                ds3 ds3Var = (ds3) this.b;
                int i4 = ds3.C;
                ds3Var.dismissAllowingStateLoss();
                return;
            case 3:
                ks1 ks1Var = (ks1) this.b;
                if (ma0.m(ks1Var.B0)) {
                    ks1Var.h.onBackPressed();
                    return;
                } else {
                    ks1Var.D0.setText("");
                    return;
                }
            case 4:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                if (sendCommentNewFragment.C == 2) {
                    sendCommentNewFragment.C = 0;
                } else {
                    sendCommentNewFragment.C = 2;
                }
                sendCommentNewFragment.V2();
                return;
            case 5:
                jn jnVar = (jn) this.b;
                kb.f(jnVar, "this$0");
                xm xmVar = da.e;
                if (xmVar != null) {
                    xmVar.c("bd_destination_clicked", null);
                }
                pk0 pk0Var = jnVar.b;
                if (pk0Var != null) {
                    jnVar.a.l0(pk0Var, null, false);
                    return;
                }
                return;
            case 6:
                je jeVar = (je) this.b;
                int i5 = je.r;
                jeVar.getClass();
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < jeVar.j.getAuthorList().size(); i6++) {
                    bg bgVar = jeVar.j.getAuthorList().get(i6);
                    arrayList.add(new d.e(bgVar.getFullNameWithTypeString(jeVar.i), new ie(jeVar, bgVar, i)));
                }
                jeVar.i.P(arrayList);
                return;
            case 7:
                sm smVar = (sm) this.b;
                smVar.getClass();
                new Handler(Looper.getMainLooper()).postDelayed(new ud2(smVar, 6), 1500L);
                smVar.j.c();
                return;
            case 8:
                dk3 dk3Var = (dk3) this.b;
                if ((dk3Var.h.d() == dk3Var.k.getId() ? 1 : 0) != 0) {
                    dk3Var.p.c();
                    return;
                }
                if (dk3Var.h.a() == 1) {
                    MainActivity mainActivity = dk3Var.j;
                    dk3Var.k.getId();
                    mainActivity.n0(new oy1(dk3Var, i), new Runnable() { // from class: bk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7 = dk3.s;
                        }
                    });
                    return;
                } else {
                    if (dk3Var.h.a() == 0) {
                        dk3Var.h.e(1);
                    }
                    dk3Var.p.c();
                    return;
                }
            case 9:
                g10 g10Var = (g10) this.b;
                int i7 = g10.y;
                g10Var.getClass();
                if (!wv2.m()) {
                    g10Var.h.a(g10Var.getResources().getString(R.string.network_error), null);
                    return;
                }
                f10 f10Var = new f10(g10Var);
                if (wv2.l()) {
                    g10Var.P2(true);
                    return;
                } else {
                    ((MainActivity) g10Var.h).w(f10Var);
                    return;
                }
            case 10:
                ((es1) this.b).a0.toggle();
                return;
            case 11:
                g63 g63Var = (g63) this.b;
                int i8 = g63.y;
                kb.f(g63Var, "this$0");
                String str = g63Var.g;
                int iHashCode = str.hashCode();
                if (iHashCode == 299222270) {
                    if (str.equals("STATE_INTRO")) {
                        g63Var.startActivity(new Intent(g63Var.a, (Class<?>) MainActivity.class));
                        g63Var.a.finish();
                        return;
                    }
                    return;
                }
                if (iHashCode == 308631411) {
                    if (str.equals("STATE_STORE")) {
                        g63Var.dismissAllowingStateLoss();
                        return;
                    }
                    return;
                } else {
                    if (iHashCode == 1816889275 && str.equals("STATE_PROFILE")) {
                        g63Var.dismissAllowingStateLoss();
                        return;
                    }
                    return;
                }
            case 12:
                zo1 zo1Var = (zo1) this.b;
                zo1Var.r(zo1Var.V, -2);
                return;
            default:
                eh2 eh2Var = (eh2) this.b;
                int i9 = eh2.e;
                kb.f(eh2Var, "this$0");
                gf gfVar = eh2Var.b;
                if (gfVar != null) {
                    gfVar.Q2(Integer.valueOf(R.drawable.ic_player_pause), Integer.valueOf(R.drawable.ic_player_play), "panel", (AppCompatImageView) eh2Var.a.a.findViewById(R.id.imgBtmPanelPlayPause));
                    return;
                } else {
                    kb.m("parentFragment");
                    throw null;
                }
        }
    }
}
