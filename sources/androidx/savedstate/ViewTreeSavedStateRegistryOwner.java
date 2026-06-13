package androidx.savedstate;

import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.c83;
import defpackage.fp1;
import defpackage.g83;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeSavedStateRegistryOwner {

    public static final class a extends fp1 implements y31<View, View> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final View invoke(View view) {
            View view2 = view;
            kb.f(view2, Promotion.ACTION_VIEW);
            Object parent = view2.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    public static final class b extends fp1 implements y31<View, SavedStateRegistryOwner> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.y31
        public final SavedStateRegistryOwner invoke(View view) {
            View view2 = view;
            kb.f(view2, Promotion.ACTION_VIEW);
            Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
            if (tag instanceof SavedStateRegistryOwner) {
                return (SavedStateRegistryOwner) tag;
            }
            return null;
        }
    }

    public static final SavedStateRegistryOwner get(View view) {
        kb.f(view, "<this>");
        return (SavedStateRegistryOwner) g83.w(g83.x(c83.v(view, a.a), b.a));
    }

    public static final void set(View view, SavedStateRegistryOwner savedStateRegistryOwner) {
        kb.f(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, savedStateRegistryOwner);
    }
}
