package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import defpackage.g93;
import defpackage.gk3;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class cm3 extends z02 implements gk3.b {

    @Nullable
    public CharSequence D;

    @NonNull
    public final Context E;

    @Nullable
    public final Paint.FontMetrics F;

    @NonNull
    public final gk3 G;

    @NonNull
    public final a H;

    @NonNull
    public final Rect I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public float P;
    public float Q;
    public float R;
    public float S;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            cm3 cm3Var = cm3.this;
            cm3Var.getClass();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            cm3Var.O = iArr[0];
            view.getWindowVisibleDisplayFrame(cm3Var.I);
        }
    }

    public cm3(@NonNull Context context, @StyleRes int i) {
        super(context, null, 0, i);
        this.F = new Paint.FontMetrics();
        gk3 gk3Var = new gk3(this);
        this.G = gk3Var;
        this.H = new a();
        this.I = new Rect();
        this.P = 1.0f;
        this.Q = 1.0f;
        this.R = 0.5f;
        this.S = 1.0f;
        this.E = context;
        gk3Var.a.density = context.getResources().getDisplayMetrics().density;
        gk3Var.a.setTextAlign(Paint.Align.CENTER);
    }

    public final float E() {
        int i;
        if (((this.I.right - getBounds().right) - this.O) - this.M < 0) {
            i = ((this.I.right - getBounds().right) - this.O) - this.M;
        } else {
            if (((this.I.left - getBounds().left) - this.O) + this.M <= 0) {
                return 0.0f;
            }
            i = ((this.I.left - getBounds().left) - this.O) + this.M;
        }
        return i;
    }

    public final fp0 F() {
        float f = -E();
        double dWidth = getBounds().width();
        double d = this.N;
        double dSqrt = Math.sqrt(2.0d);
        Double.isNaN(d);
        Double.isNaN(dWidth);
        float f2 = ((float) (dWidth - (dSqrt * d))) / 2.0f;
        return new nb2(new e02(this.N), Math.min(Math.max(f, -f2), f2));
    }

    @Override // gk3.b
    public final void b() {
        invalidateSelf();
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        canvas.save();
        float fE = E();
        double d = this.N;
        double dSqrt = Math.sqrt(2.0d);
        Double.isNaN(d);
        Double.isNaN(d);
        double d2 = dSqrt * d;
        double d3 = this.N;
        Double.isNaN(d3);
        Double.isNaN(d3);
        canvas.scale(this.P, this.Q, (getBounds().width() * 0.5f) + getBounds().left, (getBounds().height() * this.R) + getBounds().top);
        canvas.translate(fE, (float) (-(d2 - d3)));
        super.draw(canvas);
        if (this.D != null) {
            float fCenterY = getBounds().centerY();
            this.G.a.getFontMetrics(this.F);
            Paint.FontMetrics fontMetrics = this.F;
            int i = (int) (fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f));
            gk3 gk3Var = this.G;
            if (gk3Var.f != null) {
                gk3Var.a.drawableState = getState();
                gk3 gk3Var2 = this.G;
                gk3Var2.f.d(this.E, gk3Var2.a, gk3Var2.b);
                this.G.a.setAlpha((int) (this.S * 255.0f));
            }
            CharSequence charSequence = this.D;
            canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), i, this.G.a);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) Math.max(this.G.a.getTextSize(), this.L);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.J * 2;
        CharSequence charSequence = this.D;
        return (int) Math.max(f + (charSequence == null ? 0.0f : this.G.a(charSequence.toString())), this.K);
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        g93 g93Var = this.a.a;
        g93Var.getClass();
        g93.a aVar = new g93.a(g93Var);
        aVar.k = F();
        setShapeAppearanceModel(aVar.a());
    }

    @Override // defpackage.z02, android.graphics.drawable.Drawable, gk3.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }
}
