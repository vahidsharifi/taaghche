package androidx.lifecycle;

import android.view.View;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeViewModelKt {
    public static final ViewModelStoreOwner findViewTreeViewModelStoreOwner(View view) {
        kb.f(view, "<this>");
        return ViewTreeViewModelStoreOwner.get(view);
    }
}
