package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class h30 extends bo0<o30> {
    public int c;
    public float d;
    public float e;
    public float f;

    public h30(@NonNull o30 o30Var) {
        super(o30Var);
        this.c = 1;
    }

    @Override // defpackage.bo0
    public final void a(@NonNull Canvas canvas, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        S s = this.a;
        float f2 = (((o30) s).g / 2.0f) + ((o30) s).h;
        canvas.translate(f2, f2);
        canvas.rotate(-90.0f);
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        this.c = ((o30) this.a).i == 0 ? 1 : -1;
        this.d = ((o30) r5).a * f;
        this.e = ((o30) r5).b * f;
        this.f = (((o30) r5).g - ((o30) r5).a) / 2.0f;
        if ((this.b.e() && ((o30) this.a).e == 2) || (this.b.d() && ((o30) this.a).f == 1)) {
            this.f = (((1.0f - f) * ((o30) this.a).a) / 2.0f) + this.f;
        } else if ((this.b.e() && ((o30) this.a).e == 1) || (this.b.d() && ((o30) this.a).f == 2)) {
            this.f -= ((1.0f - f) * ((o30) this.a).a) / 2.0f;
        }
    }

    @Override // defpackage.bo0
    public final void b(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f2, @ColorInt int i) {
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.d);
        float f3 = this.c;
        float f4 = f * 360.0f * f3;
        float f5 = (f2 >= f ? f2 - f : (1.0f + f2) - f) * 360.0f * f3;
        float f6 = this.f;
        float f7 = -f6;
        canvas.drawArc(new RectF(f7, f7, f6, f6), f4, f5, false, paint);
        if (this.e <= 0.0f || Math.abs(f5) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        f(canvas, paint, this.d, this.e, f4);
        f(canvas, paint, this.d, this.e, f4 + f5);
    }

    @Override // defpackage.bo0
    public final void c(@NonNull Canvas canvas, @NonNull Paint paint) {
        int iA = et.a(((o30) this.a).d, this.b.j);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iA);
        paint.setStrokeWidth(this.d);
        float f = this.f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // defpackage.bo0
    public final int d() {
        o30 o30Var = (o30) this.a;
        return (o30Var.h * 2) + o30Var.g;
    }

    @Override // defpackage.bo0
    public final int e() {
        o30 o30Var = (o30) this.a;
        return (o30Var.h * 2) + o30Var.g;
    }

    public final void f(Canvas canvas, Paint paint, float f, float f2, float f3) {
        canvas.save();
        canvas.rotate(f3);
        float f4 = this.f;
        float f5 = f / 2.0f;
        canvas.drawRoundRect(new RectF(f4 - f5, f2, f4 + f5, -f2), f2, f2, paint);
        canvas.restore();
    }
}
