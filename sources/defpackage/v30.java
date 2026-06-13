package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.y30;

/* JADX INFO: loaded from: classes2.dex */
public final class v30 {
    public static final int j;
    public final a a;

    @NonNull
    public final View b;

    @NonNull
    public final Path c;

    @NonNull
    public final Paint d;

    @NonNull
    public final Paint e;

    @Nullable
    public y30.d f;

    @Nullable
    public Drawable g;
    public boolean h;
    public boolean i;

    public interface a {
        void d(Canvas canvas);

        boolean e();
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            j = 2;
        } else if (i >= 18) {
            j = 1;
        } else {
            j = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v30(a aVar) {
        this.a = aVar;
        View view = (View) aVar;
        this.b = view;
        view.setWillNotDraw(false);
        this.c = new Path();
        this.d = new Paint(7);
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(0);
    }

    public final void a() {
        if (j == 0) {
            this.h = true;
            this.i = false;
            this.b.buildDrawingCache();
            Bitmap drawingCache = this.b.getDrawingCache();
            if (drawingCache == null && this.b.getWidth() != 0 && this.b.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.b.getWidth(), this.b.getHeight(), Bitmap.Config.ARGB_8888);
                this.b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.h = false;
            this.i = true;
        }
    }

    public final void b() {
        if (j == 0) {
            this.i = false;
            this.b.destroyDrawingCache();
            this.d.setShader(null);
            this.b.invalidate();
        }
    }

    public final void c(@NonNull Canvas canvas) {
        if (k()) {
            int i = j;
            if (i == 0) {
                y30.d dVar = this.f;
                canvas.drawCircle(dVar.a, dVar.b, dVar.c, this.d);
                if (l()) {
                    y30.d dVar2 = this.f;
                    canvas.drawCircle(dVar2.a, dVar2.b, dVar2.c, this.e);
                }
            } else if (i == 1) {
                int iSave = canvas.save();
                canvas.clipPath(this.c);
                this.a.d(canvas);
                if (l()) {
                    canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
                }
                canvas.restoreToCount(iSave);
            } else {
                if (i != 2) {
                    throw new IllegalStateException(ad0.d("Unsupported strategy ", i));
                }
                this.a.d(canvas);
                if (l()) {
                    canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
                }
            }
        } else {
            this.a.d(canvas);
            if (l()) {
                canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
            }
        }
        if ((this.h || this.g == null || this.f == null) ? false : true) {
            Rect bounds = this.g.getBounds();
            float fWidth = this.f.a - (bounds.width() / 2.0f);
            float fHeight = this.f.b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    @ColorInt
    public final int d() {
        return this.e.getColor();
    }

    public final float e(@NonNull y30.d dVar) {
        return l80.h(dVar.a, dVar.b, this.b.getWidth(), this.b.getHeight());
    }

    @Nullable
    public final y30.d f() {
        y30.d dVar = this.f;
        if (dVar == null) {
            return null;
        }
        y30.d dVar2 = new y30.d(dVar.a, dVar.b, dVar.c);
        if (dVar2.c == Float.MAX_VALUE) {
            dVar2.c = e(dVar2);
        }
        return dVar2;
    }

    public final boolean g() {
        return this.a.e() && !k();
    }

    public final void h(@Nullable Drawable drawable) {
        this.g = drawable;
        this.b.invalidate();
    }

    public final void i(@ColorInt int i) {
        this.e.setColor(i);
        this.b.invalidate();
    }

    public final void j(@Nullable y30.d dVar) {
        if (dVar == null) {
            this.f = null;
        } else {
            y30.d dVar2 = this.f;
            if (dVar2 == null) {
                this.f = new y30.d(dVar.a, dVar.b, dVar.c);
            } else {
                float f = dVar.a;
                float f2 = dVar.b;
                float f3 = dVar.c;
                dVar2.a = f;
                dVar2.b = f2;
                dVar2.c = f3;
            }
            if (dVar.c + 1.0E-4f >= e(dVar)) {
                this.f.c = Float.MAX_VALUE;
            }
        }
        if (j == 1) {
            this.c.rewind();
            y30.d dVar3 = this.f;
            if (dVar3 != null) {
                this.c.addCircle(dVar3.a, dVar3.b, dVar3.c, Path.Direction.CW);
            }
        }
        this.b.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k() {
        /*
            r4 = this;
            y30$d r0 = r4.f
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            float r0 = r0.c
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            int r3 = defpackage.v30.j
            if (r3 != 0) goto L24
            if (r0 != 0) goto L23
            boolean r0 = r4.i
            if (r0 == 0) goto L23
            r1 = 1
        L23:
            return r1
        L24:
            r0 = r0 ^ r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v30.k():boolean");
    }

    public final boolean l() {
        return (this.h || Color.alpha(this.e.getColor()) == 0) ? false : true;
    }
}
