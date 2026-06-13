package carbon.widget;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.widget.TextView;
import defpackage.c33;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SearchEditText<Type> extends EditText {
    public c33 A0;
    public b<Type> B0;
    public List<Type> C0;
    public a y0;
    public String z0;

    public interface a {
        void a();
    }

    public interface b<Type> {
        String[] a();

        Object getItem();

        int getItemCount();
    }

    public SearchEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.carbon_searchEditTextStyle);
        this.z0 = "";
        this.C0 = new ArrayList();
        c33 c33Var = new c33(this);
        this.A0 = c33Var;
        addTextChangedListener(c33Var);
    }

    public List getFilteredItems() {
        return this.C0;
    }

    public void setDataProvider(b<Type> bVar) {
        this.B0 = bVar;
    }

    public void setOnFilterListener(a aVar) {
        this.y0 = aVar;
    }

    @Override // carbon.widget.EditText, android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.z0 = getText().toString();
        super.setText(charSequence, bufferType);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        try {
            return super.getText();
        } catch (ClassCastException unused) {
            return new SpannableStringBuilder("");
        }
    }

    public SearchEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.carbon_searchEditTextStyle);
        this.z0 = "";
        this.C0 = new ArrayList();
        c33 c33Var = new c33(this);
        this.A0 = c33Var;
        addTextChangedListener(c33Var);
    }
}
