package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes3.dex */
public class mi1 extends ScrollView {
    public mi1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        getScrollY();
        return super.onTouchEvent(motionEvent);
    }

    public mi1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
