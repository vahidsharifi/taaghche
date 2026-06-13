package ir.mservices.presentation.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import defpackage.b21;
import defpackage.fm1;
import defpackage.qk3;
import defpackage.rp0;
import ir.mservices.presentation.CustomTypefaceSpan;

/* JADX INFO: loaded from: classes3.dex */
public class MyEllipsizeTextView extends rp0 {
    public String g;

    public MyEllipsizeTextView(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet);
        this.g = "... بیشتر";
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.k, 0, 0);
            z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            z = false;
        }
        if (z) {
            setTypeface(b21.a(context, "NazanintarB"));
        } else {
            setTypeface(b21.a(context, "Nazanintar"));
        }
        SpannableString spannableString = new SpannableString(this.g);
        spannableString.setSpan(new ForegroundColorSpan(qk3.b().A(context)), 3, spannableString.length(), 33);
        spannableString.setSpan(new CustomTypefaceSpan(b21.a(getContext(), "NazanintarB")), 3, spannableString.length(), 33);
        this.a = spannableString;
        this.c = 0;
    }

    @Override // defpackage.rp0, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence == null || charSequence.length() == 0 || charSequence.charAt(charSequence.length() - 1) != '\n') {
            super.setText(charSequence, bufferType);
        } else {
            super.setText(charSequence.subSequence(0, charSequence.length() - 1), bufferType);
        }
    }
}
