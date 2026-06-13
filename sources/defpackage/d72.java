package defpackage;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d72 implements TextWatcher {
    public boolean a = false;

    public void a(boolean z) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (editable.length() > 0) {
            if (this.a) {
                return;
            }
            a(true);
            this.a = true;
            return;
        }
        if (editable.length() == 0 && this.a) {
            a(false);
            this.a = false;
        }
    }

    public void b() {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence.length() > 0) {
            b();
        }
    }
}
