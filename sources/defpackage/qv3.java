package defpackage;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(29)
public final class qv3 extends pv3 {
    @Override // defpackage.mv3, androidx.transition.m
    public final float b(@NonNull View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.nv3, androidx.transition.m
    public final void d(@NonNull View view, @Nullable Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // defpackage.ov3, androidx.transition.m
    public final void e(@NonNull View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.mv3, androidx.transition.m
    public final void f(@NonNull View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.pv3, androidx.transition.m
    public final void g(@NonNull View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.nv3, androidx.transition.m
    public final void h(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.nv3, androidx.transition.m
    public final void i(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
