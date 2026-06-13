package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import defpackage.jq3;
import defpackage.p41;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewKt$addTextChangedListener$textWatcher$1 implements TextWatcher {
    public final /* synthetic */ y31<Editable, jq3> $afterTextChanged;
    public final /* synthetic */ p41<CharSequence, Integer, Integer, Integer, jq3> $beforeTextChanged;
    public final /* synthetic */ p41<CharSequence, Integer, Integer, Integer, jq3> $onTextChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public TextViewKt$addTextChangedListener$textWatcher$1(y31<? super Editable, jq3> y31Var, p41<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, jq3> p41Var, p41<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, jq3> p41Var2) {
        this.$afterTextChanged = y31Var;
        this.$beforeTextChanged = p41Var;
        this.$onTextChanged = p41Var2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.$afterTextChanged.invoke(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$beforeTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$onTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
