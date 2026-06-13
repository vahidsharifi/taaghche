package ir.mservices.presentation.views;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import defpackage.b21;

/* JADX INFO: loaded from: classes3.dex */
public class Button extends AppCompatButton {
    public Button(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setTypeface(b21.a(getContext(), "Nazanintar"));
    }

    public Button(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setTypeface(b21.a(getContext(), "Nazanintar"));
    }
}
