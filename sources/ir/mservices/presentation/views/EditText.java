package ir.mservices.presentation.views;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import defpackage.b21;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class EditText extends AppCompatEditText {
    public EditText(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        b(context);
        if (Build.VERSION.SDK_INT != 16 || (getGravity() & 17) == 17 || (getGravity() & 3) == 3) {
            return;
        }
        setGravity(8388611 | (getGravity() & 112));
    }

    public final void b(Context context) {
        setTypeface(b21.a(context, "Nazanintar"));
        setHighlightColor(context.getResources().getColor(R.color.text_primary));
        setHintTextColor(context.getResources().getColor(R.color.text_third));
    }

    public EditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public EditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
