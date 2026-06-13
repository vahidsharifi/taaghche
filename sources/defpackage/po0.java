package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.b;

/* JADX INFO: loaded from: classes2.dex */
public final class po0 implements View.OnTouchListener {
    public final /* synthetic */ AutoCompleteTextView a;
    public final /* synthetic */ b b;

    public po0(b bVar, AutoCompleteTextView autoCompleteTextView) {
        this.b = bVar;
        this.a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(@NonNull View view, @NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.b.l()) {
                this.b.j = false;
            }
            b.g(this.b, this.a);
        }
        return false;
    }
}
