package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentSendDirectMessageBinding;
import ir.mservices.presentation.views.EditText;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public class k73 extends jd1 {
    public static final /* synthetic */ int H = 0;
    public g1 A;
    public int B;
    public String C;
    public FragmentSendDirectMessageBinding F;
    public boolean D = false;
    public boolean E = false;
    public a G = new a();

    public class a {
        public a() {
        }
    }

    public static void P2(k73 k73Var, String str) {
        k73Var.getClass();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(k73Var.getActivity(), str, 0).show();
    }

    @Override // defpackage.t42
    public final boolean C2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean F2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        MservicesActivity mservicesActivity;
        FragmentSendDirectMessageBinding fragmentSendDirectMessageBinding = this.F;
        if (fragmentSendDirectMessageBinding == null || (mservicesActivity = this.h) == null) {
            return;
        }
        fragmentSendDirectMessageBinding.sendDirectMessageDivider.setBackgroundColor(mcVar.u0(mservicesActivity));
        this.F.senderMail.setBackgroundColor(mcVar.S1(this.h));
        this.F.senderMail.setTextColor(mcVar.Q1(this.h));
        this.F.feedBackMsg.setBackgroundColor(mcVar.S1(this.h));
        this.F.feedBackMsg.setTextColor(mcVar.Q1(this.h));
        this.F.feedBackMsg.setHintTextColor(mcVar.S(this.h));
    }

    public final void Q2() {
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        inputMethodManager.hideSoftInputFromWindow(this.F.senderMail.getWindowToken(), 0);
        inputMethodManager.hideSoftInputFromWindow(this.F.feedBackMsg.getWindowToken(), 0);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.B = arguments.getInt("BOOK_ID_KEY");
        this.C = arguments.getString("BOOK_NAME_KEY");
        this.D = arguments.getBoolean("IS_BOOK_REPORT_KEY");
        this.A = this.a.g.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        g1 g1Var;
        FragmentSendDirectMessageBinding fragmentSendDirectMessageBindingInflate = FragmentSendDirectMessageBinding.inflate(layoutInflater);
        this.F = fragmentSendDirectMessageBindingInflate;
        fragmentSendDirectMessageBindingInflate.setHandler(this.G);
        N2(qk3.b());
        if (this.D) {
            this.F.senderMail.setText(this.C);
        } else {
            g1 g1Var2 = this.A;
            if (g1Var2 != null) {
                if (ma0.m(g1Var2.email)) {
                    this.F.senderMail.setText(tf3.b(this.A.phone));
                } else {
                    this.F.senderMail.setText(this.A.email);
                }
                this.F.senderMail.setEnabled(false);
            }
        }
        if (!this.D && (g1Var = this.A) != null) {
            EditText editText = this.F.feedBackMsg;
            pk2 pk2Var = this.f;
            int i = g1Var.id;
            editText.setText(pk2Var.a.getString(i + "_PREFS_DIRECT_Msg", ""));
        }
        return this.F.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Q2();
    }

    @Override // defpackage.g13, defpackage.t42, androidx.fragment.app.Fragment
    public final void onPause() {
        g1 g1Var;
        super.onPause();
        if (!this.D && (g1Var = this.A) != null && !this.E) {
            this.f.f(g1Var.id, this.F.feedBackMsg.getText() != null ? this.F.feedBackMsg.getText().toString() : "");
            return;
        }
        g1 g1Var2 = this.A;
        if (g1Var2 != null) {
            this.f.f(g1Var2.id, "");
        }
    }

    @Override // defpackage.g13, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.h.Z();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.D ? getResources().getString(R.string.send_book_report) : getResources().getString(R.string.send_direct_message);
    }
}
