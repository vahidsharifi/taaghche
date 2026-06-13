package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import ir.taaghche.register.otp.OtpFragment;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ld2 implements TextWatcher {
    public final int a = 4;
    public boolean b;

    public abstract void a(boolean z);

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (editable != null) {
            if ((editable.length() > 0) && editable.length() == this.a) {
                if (this.b) {
                    return;
                }
                this.b = true;
                a(true);
                return;
            }
            if (this.b) {
                this.b = false;
                a(false);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence != null) {
            if ((charSequence.length() > 0) && charSequence.length() == this.a) {
                String string = charSequence.toString();
                kb.f(string, "code");
                OtpFragment otpFragment = OtpFragment.this;
                int i4 = OtpFragment.A;
                otpFragment.K2().o.set(string);
            }
        }
    }
}
