package ir.mservices.presentation.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import defpackage.b21;

/* JADX INFO: loaded from: classes3.dex */
public class CheckBox extends AppCompatCheckBox {
    public CheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setTypeface(b21.a(getContext(), "Nazanintar"));
    }

    public CheckBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setTypeface(b21.a(getContext(), "Nazanintar"));
    }
}
