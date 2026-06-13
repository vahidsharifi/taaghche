package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class eh1<Z> extends fv3<ImageView, Z> {

    @Nullable
    public Animatable c;

    public eh1(ImageView imageView) {
        super(imageView);
    }

    public final void b(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    public abstract void c(@Nullable Z z);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mj3
    public final void e(@NonNull Object obj) {
        k(obj);
    }

    @Override // defpackage.mj3
    public final void g(@Nullable Drawable drawable) {
        k(null);
        b(drawable);
    }

    @Override // defpackage.mj3
    public final void h(@Nullable Drawable drawable) {
        k(null);
        b(drawable);
    }

    @Override // defpackage.mj3
    public final void j(@Nullable Drawable drawable) {
        this.b.a();
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
        k(null);
        b(drawable);
    }

    public final void k(@Nullable Z z) {
        c(z);
        if (!(z instanceof Animatable)) {
            this.c = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.c = animatable;
        animatable.start();
    }

    @Override // defpackage.xs1
    public final void onStart() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // defpackage.xs1
    public final void onStop() {
        Animatable animatable = this.c;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
