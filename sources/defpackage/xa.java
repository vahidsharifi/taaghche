package defpackage;

import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;

/* JADX INFO: loaded from: classes.dex */
public final class xa implements ContentFrameLayout.OnAttachListener {
    public final /* synthetic */ AppCompatDelegateImpl a;

    public xa(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.a = appCompatDelegateImpl;
    }

    @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
    public final void onAttachedFromWindow() {
    }

    @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
    public final void onDetachedFromWindow() {
        AppCompatDelegateImpl appCompatDelegateImpl = this.a;
        DecorContentParent decorContentParent = appCompatDelegateImpl.i;
        if (decorContentParent != null) {
            decorContentParent.dismissPopups();
        }
        if (appCompatDelegateImpl.n != null) {
            appCompatDelegateImpl.c.getDecorView().removeCallbacks(appCompatDelegateImpl.o);
            if (appCompatDelegateImpl.n.isShowing()) {
                try {
                    appCompatDelegateImpl.n.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            appCompatDelegateImpl.n = null;
        }
        appCompatDelegateImpl.i();
        MenuBuilder menuBuilder = appCompatDelegateImpl.o(0).menu;
        if (menuBuilder != null) {
            menuBuilder.close();
        }
    }
}
