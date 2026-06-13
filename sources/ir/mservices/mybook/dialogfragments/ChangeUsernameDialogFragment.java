package ir.mservices.mybook.dialogfragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.b72;
import defpackage.g1;
import defpackage.iz;
import defpackage.ka1;
import defpackage.lz;
import defpackage.ma0;
import defpackage.mc;
import defpackage.mz;
import defpackage.no1;
import defpackage.oi3;
import defpackage.qk2;
import defpackage.rt0;
import defpackage.y2;
import defpackage.yk0;
import ir.mservices.mybook.R;
import ir.mservices.mybook.dialogfragments.ChangeUsernameDialogFragment;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public class ChangeUsernameDialogFragment extends ka1 {
    public static final /* synthetic */ int n = 0;

    @Optional
    @InjectView(R.id.buttonUserNameLoading)
    public ButtonWithLoading buttonUserNameLoading;

    @Optional
    @InjectView(R.id.edtUserNameInputLayout)
    public EditText edtUserNameInputLayout;
    public oi3 i;
    public rt0 j;
    public TextView k;
    public String l;
    public boolean m = true;

    @Optional
    @InjectView(R.id.txtUserNameInputLayout)
    public TextInputLayout txtUserNameInputLayout;

    public class a extends b72<yk0> {
        public a() {
        }

        @Override // defpackage.b72
        public final void a(String str) {
            if (ChangeUsernameDialogFragment.this.getActivity() == null || !ChangeUsernameDialogFragment.this.isAdded()) {
                return;
            }
            ChangeUsernameDialogFragment.B2(ChangeUsernameDialogFragment.this, str);
            ChangeUsernameDialogFragment.this.edtUserNameInputLayout.setEnabled(true);
            ChangeUsernameDialogFragment.this.buttonUserNameLoading.a();
        }

        @Override // defpackage.b72
        public final void b(yk0 yk0Var) {
            yk0 yk0Var2 = yk0Var;
            if (ChangeUsernameDialogFragment.this.getActivity() == null || !ChangeUsernameDialogFragment.this.isAdded()) {
                return;
            }
            if (Boolean.TRUE.equals(yk0Var2.getShowDialog())) {
                ChangeUsernameDialogFragment.this.edtUserNameInputLayout.setEnabled(true);
                ChangeUsernameDialogFragment changeUsernameDialogFragment = ChangeUsernameDialogFragment.this;
                EditText editText = changeUsernameDialogFragment.edtUserNameInputLayout;
                if (editText != null) {
                    editText.setEnabled(true);
                }
                ButtonWithLoading buttonWithLoading = changeUsernameDialogFragment.buttonUserNameLoading;
                if (buttonWithLoading != null) {
                    buttonWithLoading.a();
                }
                changeUsernameDialogFragment.dismissAllowingStateLoss();
                return;
            }
            if (!ma0.m(yk0Var2.getMessage())) {
                ChangeUsernameDialogFragment.B2(ChangeUsernameDialogFragment.this, yk0Var2.getMessage());
            }
            ChangeUsernameDialogFragment changeUsernameDialogFragment2 = ChangeUsernameDialogFragment.this;
            EditText editText2 = changeUsernameDialogFragment2.edtUserNameInputLayout;
            if (editText2 != null) {
                editText2.setEnabled(true);
            }
            ButtonWithLoading buttonWithLoading2 = changeUsernameDialogFragment2.buttonUserNameLoading;
            if (buttonWithLoading2 != null) {
                buttonWithLoading2.a();
            }
            changeUsernameDialogFragment2.dismissAllowingStateLoss();
            ChangeUsernameDialogFragment.this.j.d(new iz());
        }
    }

    public static void B2(ChangeUsernameDialogFragment changeUsernameDialogFragment, String str) {
        changeUsernameDialogFragment.getClass();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(changeUsernameDialogFragment.getActivity(), str, 1).show();
    }

    public final void C2() {
        EditText editText = this.edtUserNameInputLayout;
        if (editText == null || editText.getEditableText() == null) {
            return;
        }
        String strTrim = this.edtUserNameInputLayout.getEditableText().toString().trim();
        if (ma0.m(strTrim)) {
            D2(getResources().getString(R.string.invalid_username));
            return;
        }
        D2(null);
        this.a.requestFocus();
        this.edtUserNameInputLayout.setEnabled(false);
        this.buttonUserNameLoading.c();
        this.i.b.z(strTrim, new a());
    }

    public final void D2(String str) {
        this.txtUserNameInputLayout.setError(str);
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        this.l = getArguments().getString("TITLE", null);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        y2(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        qk2.r(this.a);
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_username, viewGroup, false);
        ButterKnife.inject(this, viewInflate);
        g1 g1VarD = this.i.g.d();
        this.txtUserNameInputLayout.setHint(getActivity().getResources().getString(R.string.enter_name));
        this.edtUserNameInputLayout.addTextChangedListener(new lz(this));
        ma0.b(this.txtUserNameInputLayout, this.edtUserNameInputLayout);
        this.edtUserNameInputLayout.setText(g1VarD.nickname);
        if (this.edtUserNameInputLayout.getEditableText() != null) {
            EditText editText = this.edtUserNameInputLayout;
            editText.setSelection(0, editText.getEditableText().length());
        }
        this.edtUserNameInputLayout.setHighlightColor(getActivity().getResources().getColor(R.color.green_light));
        this.edtUserNameInputLayout.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: kz
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(android.widget.TextView textView, int i, KeyEvent keyEvent) {
                ChangeUsernameDialogFragment changeUsernameDialogFragment = this.a;
                int i2 = ChangeUsernameDialogFragment.n;
                changeUsernameDialogFragment.getClass();
                if (i != 6) {
                    return false;
                }
                changeUsernameDialogFragment.C2();
                return false;
            }
        });
        this.edtUserNameInputLayout.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: jz
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ChangeUsernameDialogFragment changeUsernameDialogFragment = this.a;
                int i = ChangeUsernameDialogFragment.n;
                changeUsernameDialogFragment.getClass();
                if (z && changeUsernameDialogFragment.m) {
                    changeUsernameDialogFragment.m = false;
                    qk2.z(view);
                }
            }
        });
        no1.a(this.a, new mz(this));
        this.buttonUserNameLoading.setOnTouchListener(new y2(this, 1));
        return viewInflate;
    }

    @Override // defpackage.r42
    public final View x2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(getActivity());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.k = new ir.mservices.presentation.TextView(getContext());
        if (ma0.m(this.l)) {
            this.k.setText(getContext().getResources().getString(R.string.change_user_name));
        } else {
            this.k.setText(this.l);
        }
        this.k.setTextColor(ContextCompat.getColor(getActivity(), R.color.text_dark));
        this.k.setGravity(17);
        this.k.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.k.setTextSize(0, getResources().getDimension(R.dimen.text_size_large));
        this.k.setPadding(0, qk2.c(16.0f, getContext()), 0, qk2.c(16.0f, getContext()));
        frameLayout.addView(this.k);
        return frameLayout;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        this.edtUserNameInputLayout.setTextColor(mcVar.Q1(getActivity()));
        this.txtUserNameInputLayout.setBoxStrokeColorStateList(mcVar.p2(getActivity()));
        this.txtUserNameInputLayout.setHintTextColor(mcVar.j2(getActivity()));
        this.txtUserNameInputLayout.setStartIconTintList(mcVar.Q(getActivity()));
        this.k.setTextColor(mcVar.A0(getActivity()));
    }
}
