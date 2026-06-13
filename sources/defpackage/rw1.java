package defpackage;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class rw1 implements TextWatcher {
    public final TextInputLayout a;
    public final EditText b;
    public final ButtonWithLoading c;
    public final int d;
    public boolean e;

    public rw1(TextInputLayout textInputLayout, EditText editText, ButtonWithLoading buttonWithLoading, @DrawableRes int i) {
        this.a = textInputLayout;
        this.b = editText;
        this.c = buttonWithLoading;
        this.d = i;
        editText.setOnTouchListener(new u3(this, 1));
    }

    public final void a(@DrawableRes int i) {
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setStartIconVisible(true);
        textInputLayout.setStartIconDrawable(ContextCompat.getDrawable(textInputLayout.getContext(), i));
        textInputLayout.setStartIconTintList(qk3.b().e1(textInputLayout.getContext()));
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (editable != null) {
            if (editable.length() > 0) {
                if (this.e) {
                    return;
                }
                this.e = true;
                this.c.b(true);
                a(R.drawable.ic_edittext_clear);
                return;
            }
            if (this.e) {
                this.e = false;
                this.c.b(false);
                a(this.d);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence != null) {
            if (charSequence.length() > 0) {
                TextInputLayout textInputLayout = this.a;
                textInputLayout.setErrorIconDrawable((Drawable) null);
                textInputLayout.setError(null);
            }
        }
    }
}
