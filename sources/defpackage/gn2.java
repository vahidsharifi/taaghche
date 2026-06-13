package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class gn2 implements TextWatcher {
    public final /* synthetic */ QuoteCommentsListFragment a;

    public gn2(QuoteCommentsListFragment quoteCommentsListFragment) {
        this.a = quoteCommentsListFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.a.btnReply.setEnabled(!ma0.m(r1.txtComment.getText().toString()));
    }
}
