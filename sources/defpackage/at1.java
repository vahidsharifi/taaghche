package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class at1 extends bo0<ht1> {
    public float c;
    public float d;
    public float e;

    public at1(@NonNull ht1 ht1Var) {
        super(ht1Var);
        this.c = 300.0f;
    }

    @Override // defpackage.bo0
    public final void a(@NonNull Canvas canvas, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        Rect clipBounds = canvas.getClipBounds();
        this.c = clipBounds.width();
        float f2 = ((ht1) this.a).a;
        canvas.translate((clipBounds.width() / 2.0f) + clipBounds.left, Math.max(0.0f, (clipBounds.height() - ((ht1) this.a).a) / 2.0f) + (clipBounds.height() / 2.0f) + clipBounds.top);
        if (((ht1) this.a).i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.b.e() && ((ht1) this.a).e == 1) || (this.b.d() && ((ht1) this.a).f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.b.e() || this.b.d()) {
            canvas.translate(0.0f, ((f - 1.0f) * ((ht1) this.a).a) / 2.0f);
        }
        float f3 = this.c;
        canvas.clipRect((-f3) / 2.0f, (-f2) / 2.0f, f3 / 2.0f, f2 / 2.0f);
        S s = this.a;
        this.d = ((ht1) s).a * f;
        this.e = ((ht1) s).b * f;
    }

    @Override // defpackage.bo0
    public final void b(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f2, @ColorInt int i) {
        if (f == f2) {
            return;
        }
        float f3 = this.c;
        float f4 = this.e;
        float f5 = ((f3 - (f4 * 2.0f)) * f) + ((-f3) / 2.0f);
        float f6 = ((f3 - (f4 * 2.0f)) * f2) + ((-f3) / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i);
        float f7 = this.d;
        RectF rectF = new RectF(f5, (-f7) / 2.0f, (f4 * 2.0f) + f6, f7 / 2.0f);
        float f8 = this.e;
        canvas.drawRoundRect(rectF, f8, f8, paint);
    }

    @Override // defpackage.bo0
    public final void c(@NonNull Canvas canvas, @NonNull Paint paint) {
        int iA = et.a(((ht1) this.a).d, this.b.j);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iA);
        float f = this.c;
        float f2 = this.d;
        RectF rectF = new RectF((-f) / 2.0f, (-f2) / 2.0f, f / 2.0f, f2 / 2.0f);
        float f3 = this.e;
        canvas.drawRoundRect(rectF, f3, f3, paint);
    }

    @Override // defpackage.bo0
    public final int d() {
        return ((ht1) this.a).a;
    }

    @Override // defpackage.bo0
    public final int e() {
        return -1;
    }
}
