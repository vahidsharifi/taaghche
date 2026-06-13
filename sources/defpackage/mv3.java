package defpackage;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.transition.m;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
public class mv3 extends m {
    public static boolean f = true;

    @Override // androidx.transition.m
    public final void a(@NonNull View view) {
    }

    @Override // androidx.transition.m
    @SuppressLint({"NewApi"})
    public float b(@NonNull View view) {
        if (f) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.m
    public final void c(@NonNull View view) {
    }

    @Override // androidx.transition.m
    @SuppressLint({"NewApi"})
    public void f(@NonNull View view, float f2) {
        if (f) {
            try {
                view.setTransitionAlpha(f2);
                return;
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
        view.setAlpha(f2);
    }
}
