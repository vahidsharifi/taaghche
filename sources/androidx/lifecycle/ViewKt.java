package androidx.lifecycle;

import android.view.View;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ViewKt {
    public static final LifecycleOwner findViewTreeLifecycleOwner(View view) {
        kb.f(view, "<this>");
        return ViewTreeLifecycleOwner.get(view);
    }
}
