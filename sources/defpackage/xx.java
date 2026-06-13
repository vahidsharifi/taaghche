package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.bh2;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.slider.IntroSliderActivity;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xx implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xx(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kr1 kr1Var;
        switch (this.a) {
            case 0:
                ((at) this.b).performClick();
                return;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.x0(true, true);
                return;
            case 2:
                xq1 xq1Var = (xq1) this.b;
                int i2 = xq1.K;
                xq1Var.getClass();
                if (!wv2.m()) {
                    d.c(xq1Var.J, R.string.network_error, null, null, null);
                    return;
                }
                xq1Var.J.W();
                ic.l(FirebaseAnalytics.Event.SHARE);
                new wm(xq1Var.p, xq1Var.B.getId(), "Library-Share").a(new zq1(xq1Var));
                return;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i3 = SendCommentNewFragment.P;
                sendCommentNewFragment.R2();
                return;
            case 4:
                jk0 jk0Var = (jk0) this.b;
                int i4 = jk0.p;
                kb.f(jk0Var, "this$0");
                jk0Var.dismissAllowingStateLoss();
                int i5 = jk0Var.y2().i.d().id;
                int id = jk0Var.g.getId();
                b60 b60Var = jk0Var.h;
                String str = b60Var.comment;
                int i6 = (int) b60Var.rate;
                Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i7 = calendar.get(11);
                int i8 = calendar.get(12);
                StringBuilder sb = new StringBuilder();
                sb.append(i7);
                sb.append(':');
                sb.append(i8);
                kx0.a(i5, id, str, i6, sb.toString());
                return;
            case 5:
                qc3 qc3Var = (qc3) this.b;
                int i9 = qc3.y;
                kb.f(qc3Var, "this$0");
                int i10 = qc3Var.p;
                if ((i10 == 0 || i10 == 1) && qc3Var.b.slides.size() != 1) {
                    ViewPager2 viewPager2 = qc3Var.f;
                    if (viewPager2 != null) {
                        viewPager2.setCurrentItem(qc3Var.p + 1, true);
                        return;
                    }
                    return;
                }
                if (qc3Var.b.slides.size() == 1) {
                    qc3Var.b();
                    return;
                }
                qc3Var.n = 222;
                FragmentActivity fragmentActivity = qc3Var.a;
                kb.d(fragmentActivity, "null cannot be cast to non-null type ir.mservices.mybook.slider.IntroSliderActivity");
                IntroSliderActivity introSliderActivity = (IntroSliderActivity) fragmentActivity;
                if (wv2.m()) {
                    introSliderActivity.P(true, true);
                    return;
                } else {
                    introSliderActivity.O();
                    return;
                }
            case 6:
                jr1 jr1Var = (jr1) this.b;
                if (jr1Var.m == 5 && (kr1Var = ic.b) != null) {
                    kr1Var.c("lb_click_bookmore", null);
                }
                xq1 xq1Var2 = new xq1();
                xq1Var2.H = new lg3(jr1Var, 7);
                xq1Var2.H2(jr1Var.n, jr1Var.o, jr1Var.l);
                xq1Var2.show(jr1Var.f.getSupportFragmentManager(), "add_photo_dialog_fragment");
                return;
            case 7:
                qg2 qg2Var = (qg2) this.b;
                int i11 = qg2.o;
                kb.f(qg2Var, "this$0");
                kb.e(view, "it");
                Context contextRequireContext = qg2Var.requireContext();
                kb.e(contextRequireContext, "requireContext()");
                contextRequireContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putFloat("PlaybackSpeedKey", qg2Var.m).apply();
                bh2.a aVar = qg2Var.j;
                if (aVar == null) {
                    kb.m("buttonsListener");
                    throw null;
                }
                aVar.b(qg2Var, view);
                Context contextRequireContext2 = qg2Var.requireContext();
                kb.e(contextRequireContext2, "requireContext()");
                contextRequireContext2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putInt("PlaybackSpeedIndexKey", qg2Var.l).apply();
                float f = qg2Var.m;
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("keySpeedConfirmValue", f);
                    gh2Var.c("ply_speed_change_confirm", bundle);
                    return;
                }
                return;
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar2 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.m3(Build.VERSION.SDK_INT >= 21);
                gh2 gh2Var2 = ug1.a;
                if (gh2Var2 != null) {
                    gh2Var2.c("ply_content_select", new Bundle());
                    return;
                }
                return;
        }
    }
}
