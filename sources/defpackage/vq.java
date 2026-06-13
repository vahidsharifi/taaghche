package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import defpackage.kv3;

/* JADX INFO: loaded from: classes2.dex */
public final class vq implements kv3.b {
    @Override // kv3.b
    @NonNull
    public final WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull kv3.c cVar) {
        cVar.d = windowInsetsCompat.getSystemWindowInsetBottom() + cVar.d;
        boolean z = ViewCompat.getLayoutDirection(view) == 1;
        int systemWindowInsetLeft = windowInsetsCompat.getSystemWindowInsetLeft();
        int systemWindowInsetRight = windowInsetsCompat.getSystemWindowInsetRight();
        cVar.a += z ? systemWindowInsetRight : systemWindowInsetLeft;
        int i = cVar.c;
        if (!z) {
            systemWindowInsetLeft = systemWindowInsetRight;
        }
        cVar.c = i + systemWindowInsetLeft;
        cVar.a(view);
        return windowInsetsCompat;
    }
}
