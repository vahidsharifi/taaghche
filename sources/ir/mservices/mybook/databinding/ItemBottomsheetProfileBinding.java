package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBottomsheetProfileBinding implements ViewBinding {

    @NonNull
    public final ButtonWithLoading buttonLoginLoading;

    @NonNull
    public final ButtonWithLoading buttonOtpLoading;

    @NonNull
    public final ButtonWithLoading buttonPasswordLoading;

    @NonNull
    public final EditText edtLoginInputLayout;

    @NonNull
    public final EditText edtNewPassInputLayout;

    @NonNull
    public final EditText edtOtpInputLayout;

    @NonNull
    public final EditText edtPasswordInputLayout;

    @NonNull
    public final LProgressWheel forgotPassProgressbar;

    @NonNull
    public final TextView later;

    @NonNull
    public final LProgressWheel laterProgressbar;

    @NonNull
    public final LinearLayout linearGoogle;

    @NonNull
    public final LinearLayout linearLater;

    @NonNull
    public final android.widget.TextView loginForgotPassTxt;

    @NonNull
    public final LinearLayout loginLayout;

    @NonNull
    public final LProgressWheel loginProgressbar;

    @NonNull
    public final LinearLayout otpLayout;

    @NonNull
    public final LProgressWheel otpProgressbar;

    @NonNull
    public final LinearLayout passwordLayout;

    @NonNull
    public final ButtonWithLoading registerPass;

    @NonNull
    public final FrameLayout rootLayout;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final LinearLayout setNewPassLayout;

    @NonNull
    public final android.widget.TextView txtGoogle;

    @NonNull
    public final TextInputLayout txtLoginInputLayout;

    @NonNull
    public final TextInputLayout txtNewPassInputLayout;

    @NonNull
    public final TextInputLayout txtOtpInputLayout;

    @NonNull
    public final android.widget.TextView txtOtpRemainder;

    @NonNull
    public final TextInputLayout txtPasswordInputLayout;

    private ItemBottomsheetProfileBinding(@NonNull FrameLayout frameLayout, @NonNull ButtonWithLoading buttonWithLoading, @NonNull ButtonWithLoading buttonWithLoading2, @NonNull ButtonWithLoading buttonWithLoading3, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull EditText editText4, @NonNull LProgressWheel lProgressWheel, @NonNull TextView textView, @NonNull LProgressWheel lProgressWheel2, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull android.widget.TextView textView2, @NonNull LinearLayout linearLayout3, @NonNull LProgressWheel lProgressWheel3, @NonNull LinearLayout linearLayout4, @NonNull LProgressWheel lProgressWheel4, @NonNull LinearLayout linearLayout5, @NonNull ButtonWithLoading buttonWithLoading4, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout6, @NonNull android.widget.TextView textView3, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull android.widget.TextView textView4, @NonNull TextInputLayout textInputLayout4) {
        this.rootView = frameLayout;
        this.buttonLoginLoading = buttonWithLoading;
        this.buttonOtpLoading = buttonWithLoading2;
        this.buttonPasswordLoading = buttonWithLoading3;
        this.edtLoginInputLayout = editText;
        this.edtNewPassInputLayout = editText2;
        this.edtOtpInputLayout = editText3;
        this.edtPasswordInputLayout = editText4;
        this.forgotPassProgressbar = lProgressWheel;
        this.later = textView;
        this.laterProgressbar = lProgressWheel2;
        this.linearGoogle = linearLayout;
        this.linearLater = linearLayout2;
        this.loginForgotPassTxt = textView2;
        this.loginLayout = linearLayout3;
        this.loginProgressbar = lProgressWheel3;
        this.otpLayout = linearLayout4;
        this.otpProgressbar = lProgressWheel4;
        this.passwordLayout = linearLayout5;
        this.registerPass = buttonWithLoading4;
        this.rootLayout = frameLayout2;
        this.setNewPassLayout = linearLayout6;
        this.txtGoogle = textView3;
        this.txtLoginInputLayout = textInputLayout;
        this.txtNewPassInputLayout = textInputLayout2;
        this.txtOtpInputLayout = textInputLayout3;
        this.txtOtpRemainder = textView4;
        this.txtPasswordInputLayout = textInputLayout4;
    }

    @NonNull
    public static ItemBottomsheetProfileBinding bind(@NonNull View view) {
        int i = R.id.buttonLoginLoading;
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.buttonLoginLoading);
        if (buttonWithLoading != null) {
            i = R.id.buttonOtpLoading;
            ButtonWithLoading buttonWithLoading2 = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.buttonOtpLoading);
            if (buttonWithLoading2 != null) {
                i = R.id.buttonPasswordLoading;
                ButtonWithLoading buttonWithLoading3 = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.buttonPasswordLoading);
                if (buttonWithLoading3 != null) {
                    i = R.id.edtLoginInputLayout;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.edtLoginInputLayout);
                    if (editText != null) {
                        i = R.id.edtNewPassInputLayout;
                        EditText editText2 = (EditText) ViewBindings.findChildViewById(view, R.id.edtNewPassInputLayout);
                        if (editText2 != null) {
                            i = R.id.edtOtpInputLayout;
                            EditText editText3 = (EditText) ViewBindings.findChildViewById(view, R.id.edtOtpInputLayout);
                            if (editText3 != null) {
                                i = R.id.edtPasswordInputLayout;
                                EditText editText4 = (EditText) ViewBindings.findChildViewById(view, R.id.edtPasswordInputLayout);
                                if (editText4 != null) {
                                    i = R.id.forgotPassProgressbar;
                                    LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.forgotPassProgressbar);
                                    if (lProgressWheel != null) {
                                        i = R.id.later;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.later);
                                        if (textView != null) {
                                            i = R.id.laterProgressbar;
                                            LProgressWheel lProgressWheel2 = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.laterProgressbar);
                                            if (lProgressWheel2 != null) {
                                                i = R.id.linearGoogle;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearGoogle);
                                                if (linearLayout != null) {
                                                    i = R.id.linearLater;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearLater);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.loginForgotPassTxt;
                                                        android.widget.TextView textView2 = (android.widget.TextView) ViewBindings.findChildViewById(view, R.id.loginForgotPassTxt);
                                                        if (textView2 != null) {
                                                            i = R.id.loginLayout;
                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.loginLayout);
                                                            if (linearLayout3 != null) {
                                                                i = R.id.loginProgressbar;
                                                                LProgressWheel lProgressWheel3 = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.loginProgressbar);
                                                                if (lProgressWheel3 != null) {
                                                                    i = R.id.otpLayout;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.otpLayout);
                                                                    if (linearLayout4 != null) {
                                                                        i = R.id.otpProgressbar;
                                                                        LProgressWheel lProgressWheel4 = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.otpProgressbar);
                                                                        if (lProgressWheel4 != null) {
                                                                            i = R.id.passwordLayout;
                                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.passwordLayout);
                                                                            if (linearLayout5 != null) {
                                                                                i = R.id.register_pass;
                                                                                ButtonWithLoading buttonWithLoading4 = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.register_pass);
                                                                                if (buttonWithLoading4 != null) {
                                                                                    FrameLayout frameLayout = (FrameLayout) view;
                                                                                    i = R.id.setNewPassLayout;
                                                                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.setNewPassLayout);
                                                                                    if (linearLayout6 != null) {
                                                                                        i = R.id.txtGoogle;
                                                                                        android.widget.TextView textView3 = (android.widget.TextView) ViewBindings.findChildViewById(view, R.id.txtGoogle);
                                                                                        if (textView3 != null) {
                                                                                            i = R.id.txtLoginInputLayout;
                                                                                            TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view, R.id.txtLoginInputLayout);
                                                                                            if (textInputLayout != null) {
                                                                                                i = R.id.txtNewPassInputLayout;
                                                                                                TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view, R.id.txtNewPassInputLayout);
                                                                                                if (textInputLayout2 != null) {
                                                                                                    i = R.id.txtOtpInputLayout;
                                                                                                    TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(view, R.id.txtOtpInputLayout);
                                                                                                    if (textInputLayout3 != null) {
                                                                                                        i = R.id.txtOtpRemainder;
                                                                                                        android.widget.TextView textView4 = (android.widget.TextView) ViewBindings.findChildViewById(view, R.id.txtOtpRemainder);
                                                                                                        if (textView4 != null) {
                                                                                                            i = R.id.txtPasswordInputLayout;
                                                                                                            TextInputLayout textInputLayout4 = (TextInputLayout) ViewBindings.findChildViewById(view, R.id.txtPasswordInputLayout);
                                                                                                            if (textInputLayout4 != null) {
                                                                                                                return new ItemBottomsheetProfileBinding(frameLayout, buttonWithLoading, buttonWithLoading2, buttonWithLoading3, editText, editText2, editText3, editText4, lProgressWheel, textView, lProgressWheel2, linearLayout, linearLayout2, textView2, linearLayout3, lProgressWheel3, linearLayout4, lProgressWheel4, linearLayout5, buttonWithLoading4, frameLayout, linearLayout6, textView3, textInputLayout, textInputLayout2, textInputLayout3, textView4, textInputLayout4);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBottomsheetProfileBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBottomsheetProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_bottomsheet_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
