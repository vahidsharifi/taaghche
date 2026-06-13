package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentContactUsNewBinding;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public class y80 extends wa1 {
    public static final /* synthetic */ int s = 0;
    public FragmentContactUsNewBinding q;
    public String p = li3.DEFAULT_SUPPORT_PHONE;
    public a r = new a();

    public class a {

        /* JADX INFO: renamed from: y80$a$a, reason: collision with other inner class name */
        public class C0203a implements vv1 {
            public final /* synthetic */ View a;

            public C0203a(View view) {
                this.a = view;
            }

            @Override // defpackage.vv1
            public final void m() {
                a.this.b(this.a);
            }

            @Override // defpackage.vv1
            public final void o() {
            }
        }

        public a() {
        }

        public final void a(String str, boolean z) {
            if (!wv2.m()) {
                y80 y80Var = y80.this;
                y80Var.L2(y80Var.getResources().getString(R.string.network_error), null);
            } else {
                if (!z) {
                    y80.this.g.d(new ow0(str));
                    return;
                }
                cw3 cw3Var = new cw3();
                cw3Var.setArguments(cw3.P2(str));
                y80 y80Var2 = y80.this;
                int i = y80.s;
                y80Var2.h.V(cw3Var);
            }
        }

        public final void b(View view) {
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_suggestbook", null);
            }
            if (!wv2.m()) {
                y80 y80Var = y80.this;
                int i = y80.s;
                MservicesActivity mservicesActivity = y80Var.h;
                Toast.makeText(mservicesActivity, mservicesActivity.getResources().getString(R.string.network_error), 0).show();
            }
            C0203a c0203a = new C0203a(view);
            if (wv2.l()) {
                ((MservicesActivity) y80.this.getActivity()).V(new u63());
                return;
            }
            y80 y80Var2 = y80.this;
            int i2 = y80.s;
            ((MainActivity) y80Var2.h).w(c0203a);
        }
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.q.getRoot().setBackgroundColor(mcVar.N1(this.h));
        this.q.card1.setBackground(mcVar.z(this.h));
        this.q.card2.setBackground(mcVar.z(this.h));
        this.q.card3.setBackground(mcVar.z(this.h));
        this.q.card4.setBackground(mcVar.z(this.h));
        this.q.taaghcheGuidIcon.setImageResource(mcVar.i2());
        this.q.callIcon.setImageResource(mcVar.O());
        this.q.bookSuggestionIcon.setImageResource(mcVar.g0());
        this.q.sendMessageIcon.setImageResource(mcVar.O1());
        this.q.taaghcheGuidTitle.setTextColor(mcVar.Q1(this.h));
        this.q.taaghcheGuidSubtitle.setTextColor(mcVar.S(this.h));
        this.q.callTitle.setTextColor(mcVar.Q1(this.h));
        this.q.callSubtitle.setTextColor(mcVar.S(this.h));
        this.q.bookSuggestionTitle.setTextColor(mcVar.Q1(this.h));
        this.q.bookSuggestionSubtitle.setTextColor(mcVar.S(this.h));
        this.q.sendMessageTitle.setTextColor(mcVar.Q1(this.h));
        this.q.sendMessageSubtitle.setTextColor(mcVar.S(this.h));
        this.q.taaghcheGuidArrow.setColorFilter(mcVar.Q1(this.h));
        this.q.callArrow.setColorFilter(mcVar.Q1(this.h));
        this.q.bookSuggestionArrow.setColorFilter(mcVar.Q1(this.h));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Object>] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String strTrim;
        FragmentContactUsNewBinding fragmentContactUsNewBindingInflate = FragmentContactUsNewBinding.inflate(layoutInflater);
        this.q = fragmentContactUsNewBindingInflate;
        fragmentContactUsNewBindingInflate.setHandler(this.r);
        g60 g60Var = this.c;
        synchronized (g60Var) {
            String str = (String) g60Var.c.get(li3.PREFS_SUPPORT_PHONE);
            if (str == null) {
                str = li3.DEFAULT_SUPPORT_PHONE;
            }
            strTrim = str.trim();
        }
        this.p = strTrim;
        return this.q.getRoot();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.h.a0();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.contact_us);
    }
}
