package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
public final class g implements ViewGroupOverlayImpl {
    public final ViewGroupOverlay a;

    public g(@NonNull ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    public final void add(@NonNull Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public final void remove(@NonNull Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public final void add(@NonNull View view) {
        this.a.add(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public final void remove(@NonNull View view) {
        this.a.remove(view);
    }
}
