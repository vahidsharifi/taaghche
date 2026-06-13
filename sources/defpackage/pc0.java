package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class pc0<T> implements mj3<T> {
    public final int a;
    public final int b;

    @Nullable
    public zv2 c;

    public pc0() {
        if (!ns3.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.a = Integer.MIN_VALUE;
        this.b = Integer.MIN_VALUE;
    }

    @Override // defpackage.mj3
    public final void a(@NonNull fc3 fc3Var) {
        fc3Var.a(this.a, this.b);
    }

    @Override // defpackage.mj3
    public final void d(@Nullable zv2 zv2Var) {
        this.c = zv2Var;
    }

    @Override // defpackage.mj3
    public final void f(@NonNull fc3 fc3Var) {
    }

    @Override // defpackage.mj3
    public void g(@Nullable Drawable drawable) {
    }

    @Override // defpackage.mj3
    public void h(@Nullable Drawable drawable) {
    }

    @Override // defpackage.mj3
    @Nullable
    public final zv2 i() {
        return this.c;
    }

    @Override // defpackage.xs1
    public final void onDestroy() {
    }

    @Override // defpackage.xs1
    public final void onStart() {
    }

    @Override // defpackage.xs1
    public final void onStop() {
    }
}
