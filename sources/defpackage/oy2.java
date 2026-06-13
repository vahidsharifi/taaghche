package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes3.dex */
public class oy2 extends HorizontalScrollView {
    public oy2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        post(new ny2(this));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        view.setVisibility(4);
        super.addView(view);
    }

    public oy2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        post(new ny2(this));
    }
}
