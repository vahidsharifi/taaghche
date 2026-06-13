package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.google.android.gms.analytics.ecommerce.Promotion;

/* JADX INFO: loaded from: classes2.dex */
public final class kk3 extends ji1 {
    public final TextView a;

    public static final class a extends mz1 implements TextWatcher {
        public final TextView b;
        public final lb2<? super CharSequence> c;

        public a(TextView textView, lb2<? super CharSequence> lb2Var) {
            kb.g(textView, Promotion.ACTION_VIEW);
            kb.g(lb2Var, "observer");
            this.b = textView;
            this.c = lb2Var;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            kb.g(editable, "s");
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            kb.g(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            kb.g(charSequence, "s");
            if (a()) {
                return;
            }
            this.c.b(charSequence);
        }
    }

    public kk3(TextView textView) {
        this.a = textView;
    }

    @Override // defpackage.ji1
    public final Object k() {
        return this.a.getText();
    }

    @Override // defpackage.ji1
    public final void l(lb2<? super CharSequence> lb2Var) {
        kb.g(lb2Var, "observer");
        a aVar = new a(this.a, lb2Var);
        lb2Var.a(aVar);
        this.a.addTextChangedListener(aVar);
    }
}
