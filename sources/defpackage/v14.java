package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.base.zai;

/* JADX INFO: loaded from: classes2.dex */
public final class v14 extends Drawable.ConstantState {
    public int a;
    public int b;

    public v14(@Nullable v14 v14Var) {
        if (v14Var != null) {
            this.a = v14Var.a;
            this.b = v14Var.b;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new zai(this);
    }
}
