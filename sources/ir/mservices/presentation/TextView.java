package ir.mservices.presentation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.b21;
import defpackage.fm1;

/* JADX INFO: loaded from: classes2.dex */
public class TextView extends AppCompatTextView {
    public TextView(Context context) {
        super(context);
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        boolean z = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.k, 0, 0);
            z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        b(context, z);
    }

    public final void b(Context context, boolean z) {
        if (z) {
            setTypeface(b21.a(context, "NazanintarB"));
        } else {
            setTypeface(b21.a(context, "Nazanintar"));
        }
    }

    public void setHtmlText(CharSequence charSequence) {
        super.setText(charSequence, TextView.BufferType.NORMAL);
    }

    @SuppressLint({"SetTextI18n"})
    public void setSpannableStringBuilder(SpannableStringBuilder spannableStringBuilder) {
        super.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence != null) {
            charSequence = (char) 8207 + charSequence.toString();
        }
        super.setText(charSequence, bufferType);
    }

    public void setTextNormally(CharSequence charSequence) {
        super.setText(charSequence, TextView.BufferType.NORMAL);
    }

    public void setTypeFaceStyle(int i) {
        setTypeface(b21.a(getContext(), "Nazanintar"), i);
    }

    public TextView(Context context, boolean z) {
        super(context);
        b(context, true);
    }

    public TextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public TextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
    }
}
