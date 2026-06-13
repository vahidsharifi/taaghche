package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class wj3 extends xj3 {
    public final /* synthetic */ TextPaint a;
    public final /* synthetic */ xj3 b;
    public final /* synthetic */ vj3 c;

    public wj3(vj3 vj3Var, TextPaint textPaint, xj3 xj3Var) {
        this.c = vj3Var;
        this.a = textPaint;
        this.b = xj3Var;
    }

    @Override // defpackage.xj3
    public final void a(int i) {
        this.b.a(i);
    }

    @Override // defpackage.xj3
    public final void b(@NonNull Typeface typeface, boolean z) {
        this.c.f(this.a, typeface);
        this.b.b(typeface, z);
    }
}
