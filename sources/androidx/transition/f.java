package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.transition.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j implements ViewGroupOverlayImpl {
    public f(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public final void add(@NonNull View view) {
        j.a aVar = this.a;
        if (aVar.e) {
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != aVar.a && viewGroup.getParent() != null && ViewCompat.isAttachedToWindow(viewGroup)) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                aVar.a.getLocationOnScreen(iArr2);
                ViewCompat.offsetLeftAndRight(view, iArr[0] - iArr2[0]);
                ViewCompat.offsetTopAndBottom(view, iArr[1] - iArr2[1]);
            }
            viewGroup.removeView(view);
            if (view.getParent() != null) {
                viewGroup.removeView(view);
            }
        }
        aVar.addView(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public final void remove(@NonNull View view) {
        j.a aVar = this.a;
        aVar.removeView(view);
        aVar.a();
    }
}
