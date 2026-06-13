package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class d73 implements TextWatcher {
    public final /* synthetic */ SendCommentNewFragment a;

    public d73(SendCommentNewFragment sendCommentNewFragment) {
        this.a = sendCommentNewFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence.length() >= 1) {
            this.a.openHintButton.setVisibility(8);
        } else {
            SendCommentNewFragment sendCommentNewFragment = this.a;
            sendCommentNewFragment.openHintButton.setVisibility(sendCommentNewFragment.sendCommentHintLayout.getVisibility() != 0 ? 0 : 8);
        }
    }
}
