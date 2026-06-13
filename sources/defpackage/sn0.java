package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class sn0<T extends Drawable> implements xw2<T>, ki1 {
    public final T a;

    public sn0(T t) {
        jk2.f(t);
        this.a = t;
    }

    public void a() {
        T t = this.a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof f61) {
            ((f61) t).b().prepareToDraw();
        }
    }

    @Override // defpackage.xw2
    @NonNull
    public final Object get() {
        Drawable.ConstantState constantState = this.a.getConstantState();
        return constantState == null ? this.a : constantState.newDrawable();
    }
}
