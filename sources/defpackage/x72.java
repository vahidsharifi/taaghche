package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import defpackage.kv3;

/* JADX INFO: loaded from: classes2.dex */
public final class x72 implements kv3.b {
    @Override // kv3.b
    @NonNull
    public final WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull kv3.c cVar) {
        cVar.b = windowInsetsCompat.getSystemWindowInsetTop() + cVar.b;
        cVar.d = windowInsetsCompat.getSystemWindowInsetBottom() + cVar.d;
        boolean z = ViewCompat.getLayoutDirection(view) == 1;
        int systemWindowInsetLeft = windowInsetsCompat.getSystemWindowInsetLeft();
        int systemWindowInsetRight = windowInsetsCompat.getSystemWindowInsetRight();
        int i = cVar.a;
        if (z) {
            systemWindowInsetLeft = systemWindowInsetRight;
        }
        cVar.a = i + systemWindowInsetLeft;
        cVar.a(view);
        return windowInsetsCompat;
    }
}
