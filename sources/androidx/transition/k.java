package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
public final class k implements ViewOverlayImpl {
    public final ViewOverlay a;

    public k(@NonNull View view) {
        this.a = view.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    public final void add(@NonNull Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public final void remove(@NonNull Drawable drawable) {
        this.a.remove(drawable);
    }
}
