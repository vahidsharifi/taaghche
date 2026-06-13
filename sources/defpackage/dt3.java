package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.TintAwareDrawable;
import com.caverock.androidsvg.SVGParseException;

/* JADX INFO: loaded from: classes.dex */
public final class dt3 extends Drawable implements e5, TintAwareDrawable {
    public static SparseArray<v03> c = new SparseArray<>();
    public a a;
    public Bitmap b;

    public class a extends Drawable.ConstantState {
        public v03 a;
        public int c;
        public int d;
        public ColorFilter e;
        public ColorStateList f;
        public Paint b = new Paint(3);
        public PorterDuff.Mode g = PorterDuff.Mode.SRC_IN;

        public a(v03 v03Var, int i, int i2) {
            this.a = v03Var;
            this.c = i;
            this.d = i2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            return new dt3(this.a, this.c, this.d);
        }
    }

    public dt3(v03 v03Var, int i, int i2) {
        a aVar = new a(v03Var, i, i2);
        this.a = aVar;
        setBounds(0, 0, aVar.c, aVar.d);
    }

    public final void b() {
        a aVar = this.a;
        ColorFilter colorFilter = aVar.e;
        if (colorFilter != null) {
            aVar.b.setColorFilter(colorFilter);
        } else if (aVar.f == null || aVar.g == null) {
            aVar.b.setColorFilter(null);
        } else {
            aVar.b.setColorFilter(new PorterDuffColorFilter(this.a.f.getColorForState(getState(), this.a.f.getDefaultColor()), this.a.g));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth <= 0 || iHeight <= 0) {
            return;
        }
        if (this.b == null) {
            this.b = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
            this.a.a.e(new Canvas(this.b));
        }
        b();
        canvas.drawBitmap(this.b, getBounds().left, getBounds().top, this.a.b);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.e5
    public final int getAlpha() {
        return this.a.b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        a aVar = this.a;
        return new dt3(aVar.a, aVar.c, aVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (this.a.a == null || i5 == 0 || i6 == 0) {
            return;
        }
        Bitmap bitmap = this.b;
        if (bitmap != null && bitmap.getWidth() == i5 && this.b.getHeight() == i6) {
            return;
        }
        this.a.a.h(i5);
        this.a.a.g(i6);
        this.b = null;
        super.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        a aVar = this.a;
        aVar.e = colorFilter;
        aVar.f = null;
        aVar.g = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(@NonNull int[] iArr) {
        boolean state = super.setState(iArr);
        b();
        return state;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintList(@Nullable ColorStateList colorStateList) {
        a aVar = this.a;
        aVar.e = null;
        aVar.f = colorStateList;
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTintMode(@NonNull PorterDuff.Mode mode) {
        a aVar = this.a;
        aVar.e = null;
        aVar.g = mode;
    }

    public dt3(Resources resources, int i) {
        if (i == 0) {
            return;
        }
        try {
            v03 v03VarC = c.get(i);
            if (v03VarC == null) {
                v03VarC = v03.c(resources, i);
                c.put(i, v03VarC);
            }
            float f = resources.getDisplayMetrics().density;
            a aVar = new a(v03VarC, (int) (v03VarC.a().width() * f), (int) (v03VarC.a().height() * f));
            this.a = aVar;
            setBounds(0, 0, aVar.c, aVar.d);
        } catch (SVGParseException unused) {
        }
    }
}
