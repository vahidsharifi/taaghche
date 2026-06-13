package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;

/* JADX INFO: loaded from: classes3.dex */
public class fg extends AppCompatAutoCompleteTextView {
    public fg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        if (Build.VERSION.SDK_INT == 16) {
            setGravity(8388611 | (getGravity() & 112));
        }
        setTypeface(b21.a(getContext(), "Nazanintar"));
    }

    public fg(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
