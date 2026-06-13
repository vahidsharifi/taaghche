package ir.mservices.mybook.dialogfragments;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.b21;
import defpackage.cz;
import defpackage.dk2;
import defpackage.h0;
import defpackage.h3;
import defpackage.i3;
import defpackage.i8;
import defpackage.j3;
import defpackage.k3;
import defpackage.l3;
import defpackage.ma0;
import defpackage.mc;
import defpackage.no1;
import defpackage.oi3;
import defpackage.p12;
import defpackage.qk2;
import defpackage.rt0;
import defpackage.tf3;
import defpackage.xc3;
import defpackage.y2;
import defpackage.y91;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public class AddEmailDialogFragment extends y91 {
    public static final /* synthetic */ int s = 0;

    @Optional
    @InjectView(R.id.addEmailLayout)
    public LinearLayout addEmailLayout;

    @Optional
    @InjectView(R.id.btnAddEmailLoading)
    public ButtonWithLoading btnAddEmailLoading;

    @Optional
    @InjectView(R.id.no)
    public ButtonWithLoading btnNo;

    @Optional
    @InjectView(R.id.btnOtpLoading)
    public ButtonWithLoading btnOtpLoading;

    @Optional
    @InjectView(R.id.btnRemoveEmailLoading)
    public ButtonWithLoading btnRemoveEmailLoading;

    @Optional
    @InjectView(R.id.yes)
    public ButtonWithLoading btnYes;

    @Optional
    @InjectView(R.id.dialogLayout)
    public LinearLayout dialogLayout;

    @Optional
    @InjectView(R.id.edtAddEmailTxt)
    public EditText edtAddEmailTxt;

    @Optional
    @InjectView(R.id.edtOtpInputLayout)
    public EditText edtOtpInputLayout;
    public oi3 i;
    public rt0 j;
    public String k;
    public int l;
    public boolean m;

    @Optional
    @InjectView(R.id.txtMessage)
    public TextView message;
    public TextView o;

    @Optional
    @InjectView(R.id.otpLayout)
    public LinearLayout otpLayout;

    @Optional
    @InjectView(R.id.otpProgressbar)
    public LProgressWheel otpProgressbar;
    public SpannableString q;

    @Optional
    @InjectView(R.id.removeLayout)
    public LinearLayout removeLayout;

    @Optional
    @InjectView(R.id.txtDialog)
    public TextView txtDialog;

    @Optional
    @InjectView(R.id.txtEmailInputLayout)
    public TextInputLayout txtEmailInputLayout;

    @Optional
    @InjectView(R.id.txtOtpInputLayout)
    public TextInputLayout txtOtpInputLayout;

    @Optional
    @InjectView(R.id.txtOtpRemainder)
    public android.widget.TextView txtOtpRemainder;
    public boolean n = true;
    public String p = "";
    public a r = new a();

    public class a implements xc3.b {
        public a() {
        }

        @Override // xc3.b
        public final void b(long j) {
            AddEmailDialogFragment addEmailDialogFragment = AddEmailDialogFragment.this;
            addEmailDialogFragment.txtOtpRemainder.setText(String.format("%s (%s)", addEmailDialogFragment.p, xc3.b(j)));
            AddEmailDialogFragment addEmailDialogFragment2 = AddEmailDialogFragment.this;
            addEmailDialogFragment2.txtOtpRemainder.setTypeface(b21.a(addEmailDialogFragment2.getActivity(), "Nazanintar"));
        }

        @Override // xc3.b
        public final void d() {
            AddEmailDialogFragment addEmailDialogFragment = AddEmailDialogFragment.this;
            addEmailDialogFragment.txtOtpRemainder.setText(addEmailDialogFragment.q);
            AddEmailDialogFragment.this.txtOtpRemainder.setEnabled(true);
            AddEmailDialogFragment.this.btnOtpLoading.setEnabled(false);
        }
    }

    public class b implements dk2 {
        public b() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            if (AddEmailDialogFragment.this.getActivity() == null || !AddEmailDialogFragment.this.isAdded()) {
                return;
            }
            AddEmailDialogFragment.B2(AddEmailDialogFragment.this);
            AddEmailDialogFragment.C2(AddEmailDialogFragment.this, str);
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            if (AddEmailDialogFragment.this.getActivity() == null || !AddEmailDialogFragment.this.isAdded()) {
                return;
            }
            AddEmailDialogFragment.B2(AddEmailDialogFragment.this);
            xc3.a().c();
            AddEmailDialogFragment addEmailDialogFragment = AddEmailDialogFragment.this;
            addEmailDialogFragment.getClass();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            addEmailDialogFragment.getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            ObjectAnimator objectAnimatorA = i8.a(addEmailDialogFragment.addEmailLayout, -i, new h3(addEmailDialogFragment));
            ObjectAnimator objectAnimatorB = i8.b(addEmailDialogFragment.otpLayout, i, new i3(addEmailDialogFragment));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorA, objectAnimatorB);
            animatorSet.start();
        }
    }

    public class c implements dk2 {
        public c() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            if (AddEmailDialogFragment.this.getActivity() == null || !AddEmailDialogFragment.this.isAdded()) {
                return;
            }
            AddEmailDialogFragment.B2(AddEmailDialogFragment.this);
            AddEmailDialogFragment.C2(AddEmailDialogFragment.this, str);
            xc3.a().getClass();
            xc3.a aVar = xc3.d;
            if (aVar == null) {
                return;
            }
            aVar.cancel();
            xc3.d.onFinish();
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            if (AddEmailDialogFragment.this.getActivity() == null || !AddEmailDialogFragment.this.isAdded()) {
                return;
            }
            if (!ma0.m(str)) {
                Toast.makeText(AddEmailDialogFragment.this.getActivity(), str, 0).show();
            }
            AddEmailDialogFragment.B2(AddEmailDialogFragment.this);
            AddEmailDialogFragment.this.j.d(new cz());
            AddEmailDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    public static void B2(AddEmailDialogFragment addEmailDialogFragment) {
        int i = addEmailDialogFragment.l;
        if (i == -2) {
            addEmailDialogFragment.btnRemoveEmailLoading.a();
            return;
        }
        if (i == -1) {
            addEmailDialogFragment.edtAddEmailTxt.setEnabled(true);
            addEmailDialogFragment.btnAddEmailLoading.a();
            return;
        }
        if (i == 1) {
            addEmailDialogFragment.btnOtpLoading.a();
            addEmailDialogFragment.edtOtpInputLayout.setEnabled(true);
        } else {
            if (i != 2) {
                return;
            }
            addEmailDialogFragment.otpProgressbar.setVisibility(8);
            addEmailDialogFragment.txtOtpRemainder.setVisibility(0);
            addEmailDialogFragment.txtOtpRemainder.setEnabled(true);
            addEmailDialogFragment.edtOtpInputLayout.setEnabled(true);
            addEmailDialogFragment.btnOtpLoading.setEnabled(true);
        }
    }

    public static void C2(AddEmailDialogFragment addEmailDialogFragment, String str) {
        addEmailDialogFragment.getClass();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(addEmailDialogFragment.getActivity(), str, 1).show();
    }

    public static void D2(AddEmailDialogFragment addEmailDialogFragment) {
        addEmailDialogFragment.k = addEmailDialogFragment.edtAddEmailTxt.getText().toString().trim();
        addEmailDialogFragment.o.setHtmlText(Html.fromHtml(String.format(addEmailDialogFragment.getResources().getString(R.string.verification_code_sent_to_email), h0.a(p12.a("<font color='#199693'>"), addEmailDialogFragment.k, "</font>"))));
        addEmailDialogFragment.o.setTextSize(0, addEmailDialogFragment.getResources().getDimension(R.dimen.text_size_mini));
        addEmailDialogFragment.edtOtpInputLayout.setText("");
        if (xc3.a().b) {
            addEmailDialogFragment.txtOtpRemainder.setEnabled(false);
        }
    }

    public final void E2() {
        String strTrim = this.edtAddEmailTxt.getText().toString().trim();
        if (strTrim.equalsIgnoreCase("")) {
            G2(getResources().getString(R.string.single_empty_input), this.txtEmailInputLayout);
        } else {
            if (!tf3.g(strTrim)) {
                G2(getResources().getString(R.string.invalid_email), this.txtEmailInputLayout);
                return;
            }
            G2(null, this.txtEmailInputLayout);
            H2();
            this.i.b.t(tf3.d(strTrim), new b());
        }
    }

    public final void F2() {
        this.l = 1;
        String strTrim = this.edtOtpInputLayout.getText().toString().trim();
        if (ma0.m(strTrim)) {
            G2(getResources().getString(R.string.empty_confirm_code), this.txtOtpInputLayout);
            return;
        }
        G2(null, this.txtOtpInputLayout);
        H2();
        this.i.b.P(this.k, strTrim, new c());
    }

    public final void G2(@Nullable String str, TextInputLayout textInputLayout) {
        textInputLayout.setErrorIconDrawable((Drawable) null);
        textInputLayout.setError(str);
    }

    public final void H2() {
        this.a.requestFocus();
        int i = this.l;
        if (i == -2) {
            this.btnRemoveEmailLoading.c();
            return;
        }
        if (i == -1) {
            this.edtAddEmailTxt.setEnabled(false);
            this.btnAddEmailLoading.c();
            return;
        }
        if (i == 1) {
            this.btnOtpLoading.c();
            this.edtOtpInputLayout.setEnabled(false);
        } else {
            if (i != 2) {
                return;
            }
            this.o.setText("");
            this.txtOtpRemainder.setEnabled(false);
            this.otpProgressbar.setVisibility(0);
            this.txtOtpRemainder.setVisibility(8);
            this.txtOtpRemainder.setText("");
            this.edtOtpInputLayout.setEnabled(false);
            this.btnOtpLoading.setEnabled(false);
        }
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.l = arguments.getInt("INITIAL_STATE", 0);
            this.k = arguments.getString("EMAIL", "");
            this.m = arguments.getBoolean("CAN_DELETE", false);
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        int i = this.l;
        if (i == -1) {
            y2(dialogOnCreateDialog);
        } else if (i == -2) {
            dialogOnCreateDialog.getWindow().setSoftInputMode(19);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        qk2.r(this.a);
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        xc3 xc3VarA = xc3.a();
        xc3VarA.a.remove(this.r);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        xc3 xc3VarA = xc3.a();
        xc3VarA.a.add(this.r);
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_add_email, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        if (getActivity() != null) {
            this.edtAddEmailTxt.setHighlightColor(getActivity().getResources().getColor(R.color.green_light));
            this.edtOtpInputLayout.setHighlightColor(getActivity().getResources().getColor(R.color.green_light));
            int i2 = this.l;
            if (i2 == -2) {
                this.o.setText(this.k);
                this.o.setTextSize(0, getResources().getDimension(R.dimen.text_size_medium));
                if (this.m) {
                    this.message.setText(getResources().getString(R.string.remove_email_description));
                    this.btnRemoveEmailLoading.b(true);
                    this.btnRemoveEmailLoading.setText(getResources().getString(R.string.remove_email));
                } else {
                    this.message.setText(getResources().getString(R.string.cant_remove_email_description));
                    this.btnRemoveEmailLoading.setText(getResources().getString(R.string.remove_email));
                    this.btnRemoveEmailLoading.setEnabled(false);
                }
                this.removeLayout.setVisibility(0);
                this.btnRemoveEmailLoading.setOnTouchListener(new y2(this, i));
                this.btnYes.setOnTouchListener(new View.OnTouchListener() { // from class: c3
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i3 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (motionEvent.getAction() == 1) {
                            addEmailDialogFragment.btnYes.c();
                            addEmailDialogFragment.i.b.d(new g3(addEmailDialogFragment));
                        }
                        return true;
                    }
                });
                this.btnNo.setOnTouchListener(new View.OnTouchListener() { // from class: z2
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i3 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (motionEvent.getAction() == 1) {
                            addEmailDialogFragment.dismissAllowingStateLoss();
                        }
                        return true;
                    }
                });
            } else if (i2 == -1) {
                this.btnAddEmailLoading.setEnabled(false);
                this.btnOtpLoading.setEnabled(false);
                this.o.setText(getResources().getString(R.string.register_email));
                this.o.setTextSize(0, getResources().getDimension(R.dimen.text_size_large));
                this.removeLayout.setVisibility(8);
                this.addEmailLayout.setVisibility(0);
                this.txtEmailInputLayout.setHint(getResources().getString(R.string.enter_email));
                this.edtOtpInputLayout.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: x2
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i3 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (z && addEmailDialogFragment.n) {
                            addEmailDialogFragment.n = false;
                            qk2.z(view);
                        }
                    }
                });
                this.edtAddEmailTxt.addTextChangedListener(new j3(this));
                ma0.b(this.txtEmailInputLayout, this.edtAddEmailTxt);
                this.edtAddEmailTxt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e3
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(android.widget.TextView textView, int i3, KeyEvent keyEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i4 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (i3 != 6) {
                            return false;
                        }
                        addEmailDialogFragment.E2();
                        return false;
                    }
                });
                this.edtOtpInputLayout.addTextChangedListener(new k3(this));
                ma0.b(this.txtOtpInputLayout, this.edtOtpInputLayout);
                this.edtOtpInputLayout.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: f3
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(android.widget.TextView textView, int i3, KeyEvent keyEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i4 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (i3 != 6) {
                            return false;
                        }
                        addEmailDialogFragment.F2();
                        return false;
                    }
                });
                this.btnAddEmailLoading.setOnTouchListener(new View.OnTouchListener() { // from class: a3
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i3 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (motionEvent.getAction() == 1) {
                            addEmailDialogFragment.E2();
                        }
                        return true;
                    }
                });
                this.btnOtpLoading.setOnTouchListener(new View.OnTouchListener() { // from class: b3
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i3 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (motionEvent.getAction() == 1) {
                            addEmailDialogFragment.F2();
                        }
                        return true;
                    }
                });
                this.txtOtpRemainder.setOnTouchListener(new View.OnTouchListener() { // from class: d3
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        AddEmailDialogFragment addEmailDialogFragment = this.a;
                        int i3 = AddEmailDialogFragment.s;
                        addEmailDialogFragment.getClass();
                        if (motionEvent.getAction() == 1) {
                            addEmailDialogFragment.l = 2;
                            addEmailDialogFragment.H2();
                            addEmailDialogFragment.i.b.t(tf3.d(addEmailDialogFragment.k), new o3(addEmailDialogFragment));
                        }
                        return true;
                    }
                });
                no1.a(this.a, new l3(this));
            }
            this.p = getResources().getString(R.string.retry_confirm_code);
            SpannableString spannableStringL = qk2.l(getActivity(), getResources().getString(R.string.retry_confirm_code), ContextCompat.getDrawable(getContext(), R.drawable.ic_arrow_left_black));
            this.q = spannableStringL;
            spannableStringL.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.text_secondary)), 0, this.q.length(), 17);
        }
        return viewInflate;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_phone_email_header, viewGroup, false);
        this.o = (ir.mservices.presentation.TextView) viewInflate.findViewById(R.id.header);
        return viewInflate;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        this.o.setTextColor(mcVar.A0(getActivity()));
        this.txtEmailInputLayout.setBoxStrokeColorStateList(mcVar.p2(getActivity()));
        this.txtEmailInputLayout.setHintTextColor(mcVar.j2(getActivity()));
        this.txtEmailInputLayout.setStartIconTintList(mcVar.Q(getActivity()));
        this.txtOtpInputLayout.setBoxStrokeColorStateList(mcVar.p2(getActivity()));
        this.txtOtpInputLayout.setHintTextColor(mcVar.j2(getActivity()));
        this.txtOtpInputLayout.setStartIconTintList(mcVar.Q(getActivity()));
        this.edtAddEmailTxt.setTextColor(mcVar.Q1(getActivity()));
        this.edtOtpInputLayout.setTextColor(mcVar.Q1(getActivity()));
        this.txtOtpRemainder.setTextColor(mcVar.S(getActivity()));
        this.otpProgressbar.setBarColor(mcVar.C1(getActivity()));
        this.message.setTextColor(mcVar.S(getActivity()));
        this.txtDialog.setTextColor(mcVar.S(getActivity()));
    }
}
