package ir.mservices.mybook.reader.epub.ui;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.dk2;
import defpackage.eo2;
import defpackage.ld1;
import defpackage.ma0;
import defpackage.mc;
import defpackage.oi3;
import defpackage.qk3;
import defpackage.s73;
import defpackage.y71;
import ir.mservices.mybook.R;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TGSwitchButton;

/* JADX INFO: loaded from: classes2.dex */
public class SendQuoteFragment extends ld1 {

    @Optional
    @InjectView(R.id.quoteDialogActionBar)
    public View actionBar;

    @Optional
    @InjectView(R.id.quoteDialogLeftArrow)
    public View backBtn;

    @Optional
    @InjectView(R.id.divider)
    public View divider;

    @Optional
    @InjectView(R.id.dividerActionQoute)
    public View dividerActionBar;
    public View f;

    @Optional
    @InjectView(R.id.quoteDialogActionBarTitle)
    public TextView fragmentTitle;
    public eo2 g;
    public LayoutInflater h;
    public QuoteViewHolder i;
    public oi3 j;

    @Optional
    @InjectView(R.id.quoteDialogLeftArrow)
    public ImageView leftArrow;

    @Optional
    @InjectView(R.id.quoteDialogContainer)
    public View quoteContainer;

    @Optional
    @InjectView(R.id.quoteShareDesc)
    public EditText quoteDescription;

    @Optional
    @InjectView(R.id.quoteRootView)
    public ViewGroup quoteRootView;

    @Optional
    @InjectView(R.id.scrollView)
    public View scrollView;

    @Optional
    @InjectView(R.id.quoteShareBtn)
    public View sendButton;

    @Optional
    @InjectView(R.id.quoteShareProgress)
    public View sendProgress;

    @Optional
    @InjectView(R.id.quoteShareBtnText)
    public TextView sendText;

    @Optional
    @InjectView(R.id.quoteDialogShareBtn)
    public ImageView shareBtn;

    @Optional
    @InjectView(R.id.sendQuoteSwitchButton)
    public TGSwitchButton switchButton;

    @Optional
    @InjectView(R.id.sendQuoteSwitchButtonPanel)
    public View switchButtonPanel;

    @Optional
    @InjectView(R.id.allow_comments)
    public TextView txtAllowComment;

    public class a implements dk2 {
        public a() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            if (SendQuoteFragment.this.isAdded()) {
                if (!ma0.m(str)) {
                    Toast.makeText(SendQuoteFragment.this.getActivity(), str, 0).show();
                }
                SendQuoteFragment.this.v2();
            }
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            if (SendQuoteFragment.this.isAdded()) {
                SendQuoteFragment sendQuoteFragment = SendQuoteFragment.this;
                sendQuoteFragment.g.id = str;
                sendQuoteFragment.v2();
                SendQuoteFragment sendQuoteFragment2 = SendQuoteFragment.this;
                QuoteViewHolder quoteViewHolder = sendQuoteFragment2.i;
                if (quoteViewHolder != null) {
                    quoteViewHolder.d(sendQuoteFragment2.g, null, null);
                }
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(sendQuoteFragment2.getActivity(), R.anim.slide_out_up_bottom);
                sendQuoteFragment2.sendButton.setEnabled(false);
                sendQuoteFragment2.sendButton.startAnimation(animationLoadAnimation);
                animationLoadAnimation.setAnimationListener(new s73(sendQuoteFragment2));
                sendQuoteFragment2.switchButtonPanel.setVisibility(8);
                sendQuoteFragment2.quoteDescription.setVisibility(8);
                sendQuoteFragment2.divider.setVisibility(8);
                ((FrameLayout.LayoutParams) sendQuoteFragment2.scrollView.getLayoutParams()).setMargins(0, (int) sendQuoteFragment2.getResources().getDimension(R.dimen.action_bar_height), 0, 0);
                sendQuoteFragment2.shareBtn.setVisibility(0);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(350L);
                sendQuoteFragment2.shareBtn.startAnimation(alphaAnimation);
            }
        }
    }

    @Override // defpackage.ld1, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.h = LayoutInflater.from(activity);
    }

    @OnClick({R.id.quoteDialogLeftArrow})
    @Optional
    public void onCancelClicked() {
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.g = (eo2) new y71().c(getArguments().getString("quote"), eo2.class);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(getActivity(), android.R.style.Theme.Translucent.NoTitleBar);
        try {
            dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimationVerticalBottomUp;
            dialog.getWindow().setSoftInputMode(3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_epub_share, (ViewGroup) null);
        this.f = viewInflate;
        ButterKnife.inject(this, viewInflate);
        ViewGroup viewGroup2 = this.quoteRootView;
        View viewInflate2 = this.h.inflate(R.layout.item_quote, (ViewGroup) null, false);
        QuoteViewHolder quoteViewHolder = new QuoteViewHolder(getActivity(), this.j, viewInflate2, 6);
        this.i = quoteViewHolder;
        quoteViewHolder.d(this.g, null, null);
        this.i.divider.setVisibility(8);
        viewGroup2.addView(viewInflate2);
        this.quoteDescription.requestFocus();
        mc mcVarB = qk3.b();
        if (mcVarB.id() == 2) {
            this.switchButtonPanel.setBackgroundColor(mcVarB.S1(getActivity()));
            this.dividerActionBar.setBackgroundColor(mcVarB.u0(getActivity()));
            this.f.setBackgroundColor(mcVarB.S1(getActivity()));
            this.quoteRootView.setBackgroundColor(mcVarB.S1(getActivity()));
            this.sendText.setTextColor(mcVarB.Q1(getActivity()));
            this.quoteDescription.setBackgroundColor(mcVarB.O0(getActivity()));
            this.quoteContainer.setBackgroundColor(mcVarB.S1(getActivity()));
            this.quoteDescription.setTextColor(mcVarB.Q1(getActivity()));
            this.quoteDescription.setHintTextColor(mcVarB.j2(getActivity()));
            this.txtAllowComment.setTextColor(mcVarB.Q1(getActivity()));
            this.leftArrow.setColorFilter(mcVarB.f2(getActivity()));
            this.shareBtn.setColorFilter(mcVarB.f2(getActivity()));
            this.fragmentTitle.setTextColor(mcVarB.Q1(getActivity()));
            this.actionBar.setBackgroundColor(mcVarB.O0(getActivity()));
        }
        return this.f;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        v2();
        this.quoteDescription.setText("");
        this.g = null;
        super.onDetach();
    }

    @OnClick({R.id.quoteDialogShareBtn})
    @Optional
    public void onShareClicked() {
        QuoteViewHolder.e(getActivity(), this.g);
    }

    @OnClick({R.id.quoteShareBtn})
    @Optional
    public void sendQuoteListener() {
        String string = this.quoteDescription.getText().toString();
        if (!ma0.m(string)) {
            this.g.description = string;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.quoteDescription.getWindowToken(), 0);
        this.sendButton.setEnabled(false);
        this.quoteDescription.setEnabled(false);
        this.sendText.setVisibility(8);
        this.sendProgress.setVisibility(0);
        this.g.data.sign = ma0.g(this.g.data.quote + "." + this.g.accountId + "." + this.g.bookId);
        this.g.turnOffComment = this.switchButton.isChecked() ^ true;
        this.j.b.v(this.g, new a());
    }

    public final void v2() {
        this.sendButton.setEnabled(true);
        this.quoteDescription.setEnabled(true);
        this.sendProgress.setVisibility(8);
        this.sendText.setVisibility(0);
    }
}
