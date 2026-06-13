package androidx.activity;

import android.view.View;
import defpackage.c83;
import defpackage.fp1;
import defpackage.g83;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeOnBackPressedDispatcherOwner {

    public static final class a extends fp1 implements y31<View, View> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final View invoke(View view) {
            View view2 = view;
            kb.f(view2, "it");
            Object parent = view2.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    public static final class b extends fp1 implements y31<View, OnBackPressedDispatcherOwner> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.y31
        public final OnBackPressedDispatcherOwner invoke(View view) {
            View view2 = view;
            kb.f(view2, "it");
            Object tag = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
            if (tag instanceof OnBackPressedDispatcherOwner) {
                return (OnBackPressedDispatcherOwner) tag;
            }
            return null;
        }
    }

    public static final OnBackPressedDispatcherOwner get(View view) {
        kb.f(view, "<this>");
        return (OnBackPressedDispatcherOwner) g83.w(g83.x(c83.v(view, a.a), b.a));
    }

    public static final void set(View view, OnBackPressedDispatcherOwner onBackPressedDispatcherOwner) {
        kb.f(view, "<this>");
        kb.f(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }
}
