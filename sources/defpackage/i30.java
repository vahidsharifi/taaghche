package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.mikhaellopez.circularimageview.CircularImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class i30 extends ViewOutlineProvider {
    public final /* synthetic */ CircularImageView a;

    public i30(CircularImageView circularImageView) {
        this.a = circularImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (outline == null) {
            return;
        }
        int i = this.a.f;
        outline.setOval(0, 0, i, i);
    }
}
