package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class gk3 {
    public float c;

    @Nullable
    public WeakReference<b> e;

    @Nullable
    public vj3 f;
    public final TextPaint a = new TextPaint(1);
    public final a b = new a();
    public boolean d = true;

    public class a extends xj3 {
        public a() {
        }

        @Override // defpackage.xj3
        public final void a(int i) {
            gk3 gk3Var = gk3.this;
            gk3Var.d = true;
            b bVar = gk3Var.e.get();
            if (bVar != null) {
                bVar.b();
            }
        }

        @Override // defpackage.xj3
        public final void b(@NonNull Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            gk3 gk3Var = gk3.this;
            gk3Var.d = true;
            b bVar = gk3Var.e.get();
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public interface b {
        void b();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public gk3(@Nullable b bVar) {
        this.e = new WeakReference<>(null);
        this.e = new WeakReference<>(bVar);
    }

    public final float a(String str) {
        if (!this.d) {
            return this.c;
        }
        float fMeasureText = str == null ? 0.0f : this.a.measureText((CharSequence) str, 0, str.length());
        this.c = fMeasureText;
        this.d = false;
        return fMeasureText;
    }

    public final void b(@Nullable vj3 vj3Var, Context context) {
        if (this.f != vj3Var) {
            this.f = vj3Var;
            if (vj3Var != null) {
                vj3Var.e(context, this.a, this.b);
                b bVar = this.e.get();
                if (bVar != null) {
                    this.a.drawableState = bVar.getState();
                }
                vj3Var.d(context, this.a, this.b);
                this.d = true;
            }
            b bVar2 = this.e.get();
            if (bVar2 != null) {
                bVar2.b();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}
