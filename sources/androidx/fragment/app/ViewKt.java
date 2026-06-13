package androidx.fragment.app;

import android.view.View;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ViewKt {
    public static final <F extends Fragment> F findFragment(View view) {
        kb.f(view, "<this>");
        F f = (F) FragmentManager.findFragment(view);
        kb.e(f, "findFragment(this)");
        return f;
    }
}
