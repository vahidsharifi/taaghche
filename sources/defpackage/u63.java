package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.FragmentSendBookSuggestionBinding;

/* JADX INFO: loaded from: classes2.dex */
public class u63 extends hd1 {
    public static final /* synthetic */ int D = 0;
    public FragmentSendBookSuggestionBinding B;
    public a A = new a();
    public String C = null;

    public class a {
        public a() {
        }
    }

    public static void P2(u63 u63Var, String str) {
        u63Var.getClass();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(u63Var.getActivity(), str, 0).show();
    }

    @Override // defpackage.t42
    public final boolean C2() {
        return false;
    }

    @Override // defpackage.t42
    public final boolean D2() {
        return true;
    }

    @Override // defpackage.t42
    public final boolean F2() {
        return false;
    }

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
        this.B.frame.setBackgroundColor(mcVar.S1(this.h));
        this.B.sendBookSuggestionDivider10.setBackgroundColor(mcVar.u0(this.h));
        this.B.sendBookSuggestionDivider20.setBackgroundColor(mcVar.u0(this.h));
        this.B.sendBookSuggestionDivider30.setBackgroundColor(mcVar.u0(this.h));
        this.B.suggestedBookName.setHintTextColor(mcVar.S(this.h));
        this.B.suggestedBookName.setTextColor(mcVar.Q1(this.h));
        this.B.suggestedBookAuthor.setHintTextColor(mcVar.S(this.h));
        this.B.suggestedBookAuthor.setTextColor(mcVar.Q1(this.h));
        this.B.suggestedBookPublisher.setHintTextColor(mcVar.S(this.h));
        this.B.suggestedBookPublisher.setTextColor(mcVar.Q1(this.h));
        this.B.suggestedBookDescription.setHintTextColor(mcVar.S(this.h));
        this.B.suggestedBookDescription.setTextColor(mcVar.Q1(this.h));
    }

    public final void Q2() {
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        inputMethodManager.hideSoftInputFromWindow(this.B.suggestedBookName.getWindowToken(), 0);
        inputMethodManager.hideSoftInputFromWindow(this.B.suggestedBookPublisher.getWindowToken(), 0);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.C = arguments.getString(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentSendBookSuggestionBinding fragmentSendBookSuggestionBindingInflate = FragmentSendBookSuggestionBinding.inflate(layoutInflater);
        this.B = fragmentSendBookSuggestionBindingInflate;
        fragmentSendBookSuggestionBindingInflate.setHandler(this.A);
        this.B.suggestedBookName.setText(this.C);
        return this.B.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Q2();
    }

    @Override // defpackage.g13, defpackage.t42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.h.a0();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return getResources().getString(R.string.send_book_suggestion);
    }
}
