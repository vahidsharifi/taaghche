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
import defpackage.d4;
import defpackage.dk2;
import defpackage.e4;
import defpackage.f4;
import defpackage.g4;
import defpackage.h0;
import defpackage.h4;
import defpackage.i4;
import defpackage.i8;
import defpackage.ma0;
import defpackage.mc;
import defpackage.no1;
import defpackage.oi3;
import defpackage.p12;
import defpackage.qk2;
import defpackage.rt0;
import defpackage.t3;
import defpackage.tf3;
import defpackage.u3;
import defpackage.xc3;
import defpackage.y3;
import defpackage.z91;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class AddPhoneDialogFragment extends z91 {
    public static final /* synthetic */ int y = 0;

    @Optional
    @InjectView(R.id.addPhoneLayout)
    public LinearLayout addPhoneLayout;

    @Optional
    @InjectView(R.id.btnAddPhoneLoading)
    public ButtonWithLoading btnAddPhoneLoading;

    @Optional
    @InjectView(R.id.no)
    public ButtonWithLoading btnNo;

    @Optional
    @InjectView(R.id.btnOtpLoading)
    public ButtonWithLoading btnOtpLoading;

    @Optional
    @InjectView(R.id.btnRemovePhoneLoading)
    public ButtonWithLoading btnRemovePhoneLoading;

    @Optional
    @InjectView(R.id.yes)
    public ButtonWithLoading btnYes;

    @Optional
    @InjectView(R.id.dialogLayout)
    public LinearLayout dialogLayout;

    @Optional
    @InjectView(R.id.edtAddPhoneTxt)
    public EditText edtAddPhoneTxt;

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
    public TextView n;
    public d o;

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
    @InjectView(R.id.txtOtpInputLayout)
    public TextInputLayout txtOtpInputLayout;

    @Optional
    @InjectView(R.id.txtOtpRemainder)
    public android.widget.TextView txtOtpRemainder;

    @Optional
    @InjectView(R.id.txtPhoneInputLayout)
    public TextInputLayout txtPhoneInputLayout;
    public String p = "";
    public boolean r = true;
    public b s = new b();

    public class a implements dk2 {
        public a() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            if (AddPhoneDialogFragment.this.getActivity() == null || !AddPhoneDialogFragment.this.isAdded()) {
                return;
            }
            AddPhoneDialogFragment.C2(AddPhoneDialogFragment.this);
            d dVar = AddPhoneDialogFragment.this.o;
            if (dVar != null) {
                dVar.o();
            }
            AddPhoneDialogFragment.D2(AddPhoneDialogFragment.this, str);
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
            if (AddPhoneDialogFragment.this.getActivity() == null || !AddPhoneDialogFragment.this.isAdded()) {
                return;
            }
            AddPhoneDialogFragment.C2(AddPhoneDialogFragment.this);
            if (!ma0.m(str)) {
                Toast.makeText(AddPhoneDialogFragment.this.getActivity(), str, 0).show();
            }
            d dVar = AddPhoneDialogFragment.this.o;
            if (dVar != null) {
                dVar.m();
            }
            AddPhoneDialogFragment.this.j.d(new cz());
            AddPhoneDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    public class b implements xc3.b {
        public b() {
        }

        @Override // xc3.b
        public final void b(long j) {
            AddPhoneDialogFragment addPhoneDialogFragment = AddPhoneDialogFragment.this;
            addPhoneDialogFragment.txtOtpRemainder.setText(String.format("%s (%s)", addPhoneDialogFragment.p, xc3.b(j)));
            AddPhoneDialogFragment addPhoneDialogFragment2 = AddPhoneDialogFragment.this;
            addPhoneDialogFragment2.txtOtpRemainder.setTypeface(b21.a(addPhoneDialogFragment2.getActivity(), "Nazanintar"));
        }

        @Override // xc3.b
        public final void d() {
            AddPhoneDialogFragment addPhoneDialogFragment = AddPhoneDialogFragment.this;
            addPhoneDialogFragment.txtOtpRemainder.setText(addPhoneDialogFragment.q);
            AddPhoneDialogFragment.this.txtOtpRemainder.setEnabled(true);
            AddPhoneDialogFragment.this.btnOtpLoading.setEnabled(false);
        }
    }

    public class c implements dk2 {
        public c() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            if (AddPhoneDialogFragment.this.isAdded()) {
                AddPhoneDialogFragment.C2(AddPhoneDialogFragment.this);
                AddPhoneDialogFragment.D2(AddPhoneDialogFragment.this, str);
            }
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            if (AddPhoneDialogFragment.this.isAdded()) {
                AddPhoneDialogFragment.C2(AddPhoneDialogFragment.this);
                xc3.a().c();
                AddPhoneDialogFragment addPhoneDialogFragment = AddPhoneDialogFragment.this;
                addPhoneDialogFragment.getClass();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                addPhoneDialogFragment.getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i = displayMetrics.widthPixels;
                ObjectAnimator objectAnimatorA = i8.a(addPhoneDialogFragment.addPhoneLayout, -i, new h4(addPhoneDialogFragment));
                ObjectAnimator objectAnimatorB = i8.b(addPhoneDialogFragment.otpLayout, i, new i4(addPhoneDialogFragment));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(objectAnimatorA, objectAnimatorB);
                animatorSet.start();
            }
        }
    }

    public interface d extends Serializable {
        void m();

        void o();
    }

    public static void B2(AddPhoneDialogFragment addPhoneDialogFragment) {
        addPhoneDialogFragment.k = addPhoneDialogFragment.edtAddPhoneTxt.getText().toString().trim();
        addPhoneDialogFragment.n.setHtmlText(Html.fromHtml(String.format(addPhoneDialogFragment.getResources().getString(R.string.verification_code_sent_to_phone), h0.a(p12.a("<font color='#199693'>"), addPhoneDialogFragment.k, "</font>"))));
        addPhoneDialogFragment.n.setTextSize(0, addPhoneDialogFragment.getResources().getDimension(R.dimen.text_size_medium));
        addPhoneDialogFragment.edtOtpInputLayout.setText("");
        if (xc3.a().b) {
            addPhoneDialogFragment.txtOtpRemainder.setEnabled(false);
        }
        addPhoneDialogFragment.l = 1;
    }

    public static void C2(AddPhoneDialogFragment addPhoneDialogFragment) {
        int i = addPhoneDialogFragment.l;
        if (i == -2) {
            addPhoneDialogFragment.btnRemovePhoneLoading.a();
            return;
        }
        if (i == -1) {
            addPhoneDialogFragment.edtAddPhoneTxt.setEnabled(true);
            addPhoneDialogFragment.btnAddPhoneLoading.a();
            return;
        }
        if (i == 1) {
            addPhoneDialogFragment.btnOtpLoading.a();
            addPhoneDialogFragment.edtOtpInputLayout.setEnabled(true);
        } else {
            if (i != 2) {
                return;
            }
            addPhoneDialogFragment.txtOtpRemainder.setVisibility(0);
            addPhoneDialogFragment.otpProgressbar.setVisibility(8);
            addPhoneDialogFragment.txtOtpRemainder.setEnabled(true);
            addPhoneDialogFragment.edtOtpInputLayout.setEnabled(true);
            addPhoneDialogFragment.btnOtpLoading.setEnabled(true);
        }
    }

    public static void D2(AddPhoneDialogFragment addPhoneDialogFragment, String str) {
        addPhoneDialogFragment.getClass();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(addPhoneDialogFragment.getActivity(), str, 1).show();
    }

    public final void E2() {
        String strTrim = this.edtAddPhoneTxt.getText().toString().trim();
        if (strTrim.equalsIgnoreCase("")) {
            G2(getResources().getString(R.string.single_empty_input), this.txtPhoneInputLayout);
            return;
        }
        Pattern pattern = tf3.a;
        if (!tf3.a.matcher(strTrim).matches()) {
            G2(getResources().getString(R.string.invalid_phone), this.txtPhoneInputLayout);
            return;
        }
        G2(null, this.txtPhoneInputLayout);
        H2();
        this.i.b.S(tf3.d(strTrim), new c());
    }

    public final void F2() {
        String strTrim = this.edtOtpInputLayout.getText().toString().trim();
        if (ma0.m(strTrim)) {
            G2(getResources().getString(R.string.empty_confirm_code), this.txtOtpInputLayout);
            return;
        }
        G2(null, this.txtOtpInputLayout);
        H2();
        xc3.a().c();
        this.i.b.s0(strTrim, new a());
    }

    public final void G2(String str, TextInputLayout textInputLayout) {
        textInputLayout.setErrorIconDrawable((Drawable) null);
        textInputLayout.setError(str);
    }

    public final void H2() {
        this.a.requestFocus();
        int i = this.l;
        if (i == -2) {
            this.btnRemovePhoneLoading.c();
            return;
        }
        if (i == -1) {
            this.edtAddPhoneTxt.setEnabled(false);
            this.btnAddPhoneLoading.c();
            return;
        }
        if (i == 1) {
            this.btnOtpLoading.c();
            this.edtOtpInputLayout.setEnabled(false);
        } else {
            if (i != 2) {
                return;
            }
            this.n.setText("");
            this.txtOtpRemainder.setVisibility(8);
            this.txtOtpRemainder.setEnabled(false);
            this.otpProgressbar.setVisibility(0);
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
            this.k = arguments.getString("PHONE", "");
            this.m = arguments.getBoolean("CAN_DELETE", false);
            if (arguments.getSerializable("CALLBACK") != null) {
                this.o = (d) arguments.getSerializable("CALLBACK");
            }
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
        xc3VarA.a.remove(this.s);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        xc3 xc3VarA = xc3.a();
        xc3VarA.a.add(this.s);
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_add_phone, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        this.edtAddPhoneTxt.setHighlightColor(getActivity().getResources().getColor(R.color.green_light));
        this.edtOtpInputLayout.setHighlightColor(getActivity().getResources().getColor(R.color.green_light));
        this.p = getResources().getString(R.string.retry_confirm_code);
        SpannableString spannableStringL = qk2.l(getActivity(), getResources().getString(R.string.retry_confirm_code), ContextCompat.getDrawable(getContext(), R.drawable.ic_arrow_left_black));
        this.q = spannableStringL;
        spannableStringL.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.text_secondary)), 0, this.q.length(), 17);
        no1.a(this.a, new d4(this));
        int i2 = this.l;
        if (i2 == -2) {
            this.n.setText(tf3.b(this.k));
            this.n.setTextSize(0, getResources().getDimension(R.dimen.text_size_large));
            if (this.m) {
                this.message.setText(getResources().getString(R.string.remove_phone_description));
                this.btnRemovePhoneLoading.b(true);
                this.btnRemovePhoneLoading.setText(getResources().getString(R.string.remove_phone));
            } else {
                this.message.setText(getResources().getString(R.string.cant_remove_phone_description));
                this.btnRemovePhoneLoading.setText(getResources().getString(R.string.remove_phone));
                this.btnRemovePhoneLoading.setEnabled(false);
            }
            this.removeLayout.setVisibility(0);
            this.btnRemovePhoneLoading.setOnTouchListener(new e4(this));
            this.btnYes.setOnTouchListener(new View.OnTouchListener() { // from class: w3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    AddPhoneDialogFragment addPhoneDialogFragment = this.a;
                    int i3 = AddPhoneDialogFragment.y;
                    addPhoneDialogFragment.getClass();
                    if (motionEvent.getAction() == 1) {
                        addPhoneDialogFragment.btnYes.c();
                        addPhoneDialogFragment.i.b.p0(new b4(addPhoneDialogFragment));
                    }
                    return true;
                }
            });
            this.btnNo.setOnTouchListener(new View.OnTouchListener() { // from class: v3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    AddPhoneDialogFragment addPhoneDialogFragment = this.a;
                    int i3 = AddPhoneDialogFragment.y;
                    addPhoneDialogFragment.getClass();
                    if (motionEvent.getAction() == 1) {
                        addPhoneDialogFragment.dismissAllowingStateLoss();
                    }
                    return true;
                }
            });
        } else if (i2 == -1) {
            this.btnAddPhoneLoading.setEnabled(false);
            this.btnOtpLoading.setEnabled(false);
            this.n.setText(getResources().getString(R.string.register_phone));
            this.n.setTextSize(0, getResources().getDimension(R.dimen.text_size_large));
            this.removeLayout.setVisibility(8);
            this.addPhoneLayout.setVisibility(0);
            this.txtPhoneInputLayout.setHint(getResources().getString(R.string.enter_phone));
            this.edtAddPhoneTxt.addTextChangedListener(new f4(this));
            ma0.b(this.txtPhoneInputLayout, this.edtAddPhoneTxt);
            this.edtAddPhoneTxt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: z3
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(android.widget.TextView textView, int i3, KeyEvent keyEvent) {
                    AddPhoneDialogFragment addPhoneDialogFragment = this.a;
                    int i4 = AddPhoneDialogFragment.y;
                    addPhoneDialogFragment.getClass();
                    if (i3 != 6) {
                        return false;
                    }
                    addPhoneDialogFragment.E2();
                    return false;
                }
            });
            this.edtAddPhoneTxt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: r3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddPhoneDialogFragment addPhoneDialogFragment = this.a;
                    int i3 = AddPhoneDialogFragment.y;
                    addPhoneDialogFragment.getClass();
                    if (z && addPhoneDialogFragment.r) {
                        addPhoneDialogFragment.r = false;
                        qk2.z(view);
                    }
                }
            });
            this.edtOtpInputLayout.addTextChangedListener(new g4(this));
            ma0.b(this.txtOtpInputLayout, this.edtOtpInputLayout);
            this.edtOtpInputLayout.setOnEditorActionListener(new y3(this, i));
            this.edtOtpInputLayout.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: s3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    AddPhoneDialogFragment addPhoneDialogFragment = this.a;
                    int i3 = AddPhoneDialogFragment.y;
                    addPhoneDialogFragment.getClass();
                    if (z && addPhoneDialogFragment.r) {
                        addPhoneDialogFragment.r = false;
                        qk2.z(view);
                    }
                }
            });
            this.btnAddPhoneLoading.setOnTouchListener(new u3(this, 0));
            this.btnOtpLoading.setOnTouchListener(new t3(this, 0));
            this.txtOtpRemainder.setOnTouchListener(new View.OnTouchListener() { // from class: x3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    AddPhoneDialogFragment addPhoneDialogFragment = this.a;
                    int i3 = AddPhoneDialogFragment.y;
                    addPhoneDialogFragment.getClass();
                    if (motionEvent.getAction() == 1) {
                        addPhoneDialogFragment.l = 2;
                        addPhoneDialogFragment.H2();
                        addPhoneDialogFragment.i.b.S("", new c4(addPhoneDialogFragment));
                    }
                    return true;
                }
            });
        }
        return viewInflate;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_phone_email_header, viewGroup, false);
        this.n = (ir.mservices.presentation.TextView) viewInflate.findViewById(R.id.header);
        return viewInflate;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        this.n.setTextColor(mcVar.A0(getActivity()));
        this.txtPhoneInputLayout.setBoxStrokeColorStateList(mcVar.p2(getActivity()));
        this.txtPhoneInputLayout.setHintTextColor(mcVar.j2(getActivity()));
        this.txtPhoneInputLayout.setStartIconTintList(mcVar.Q(getActivity()));
        this.txtOtpInputLayout.setBoxStrokeColorStateList(mcVar.p2(getActivity()));
        this.txtOtpInputLayout.setHintTextColor(mcVar.j2(getActivity()));
        this.txtOtpInputLayout.setStartIconTintList(mcVar.Q(getActivity()));
        this.edtAddPhoneTxt.setTextColor(mcVar.Q1(getActivity()));
        this.edtOtpInputLayout.setTextColor(mcVar.Q1(getActivity()));
        this.txtOtpRemainder.setTextColor(mcVar.S(getActivity()));
        this.otpProgressbar.setBarColor(mcVar.C1(getActivity()));
        this.message.setTextColor(mcVar.S(getActivity()));
        this.txtDialog.setTextColor(mcVar.S(getActivity()));
    }
}
