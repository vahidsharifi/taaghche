package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class np0 extends a {
    public static float c(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        double d = f;
        Double.isNaN(d);
        return (float) (1.0d - Math.cos((d * 3.141592653589793d) / 2.0d));
    }

    @Override // com.google.android.material.tabs.a
    public final void b(TabLayout tabLayout, View view, View view2, float f, @NonNull Drawable drawable) {
        float fSin;
        float fC;
        RectF rectFA = a.a(tabLayout, view);
        RectF rectFA2 = a.a(tabLayout, view2);
        if (rectFA.left < rectFA2.left) {
            fSin = c(f);
            double d = f;
            Double.isNaN(d);
            Double.isNaN(d);
            fC = (float) Math.sin((d * 3.141592653589793d) / 2.0d);
        } else {
            double d2 = f;
            Double.isNaN(d2);
            Double.isNaN(d2);
            fSin = (float) Math.sin((d2 * 3.141592653589793d) / 2.0d);
            fC = c(f);
        }
        drawable.setBounds(j8.b((int) rectFA.left, (int) rectFA2.left, fSin), drawable.getBounds().top, j8.b((int) rectFA.right, (int) rectFA2.right, fC), drawable.getBounds().bottom);
    }
}
