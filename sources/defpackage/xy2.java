package defpackage;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public final class xy2 extends RippleDrawable implements uy2 {
    public final Drawable a;
    public int b;
    public int c;

    public xy2(ColorStateList colorStateList, Drawable drawable, int i) {
        super(colorStateList, drawable, i == 3 ? null : new ColorDrawable(-1));
        this.b = i;
        this.a = drawable;
    }

    @Override // defpackage.uy2
    public final void a() {
    }

    @Override // defpackage.uy2
    public final int c() {
        return this.b;
    }

    @Override // defpackage.uy2
    public final Drawable getBackground() {
        return this.a;
    }

    @Override // android.graphics.drawable.RippleDrawable, defpackage.uy2
    public final int getRadius() {
        return this.c;
    }

    @Override // android.graphics.drawable.RippleDrawable, defpackage.uy2
    public final void setRadius(int i) {
        this.c = i;
        try {
            RippleDrawable.class.getDeclaredMethod("setMaxRadius", Integer.TYPE).invoke(this, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }
}
