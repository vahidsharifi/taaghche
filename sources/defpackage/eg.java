package defpackage;

import android.text.Editable;
import carbon.widget.AutoCompleteEditText;

/* JADX INFO: loaded from: classes.dex */
public final class eg extends nb3 {
    public final /* synthetic */ AutoCompleteEditText a;

    public eg(AutoCompleteEditText autoCompleteEditText) {
        this.a = autoCompleteEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (!this.a.B0.equals(editable.toString())) {
            this.a.r();
        }
        this.a.B0 = editable.toString();
    }
}
