package defpackage;

import android.view.MenuItem;
import android.view.View;
import carbon.widget.BottomBar;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sq implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sq(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                BottomBar bottomBar = (BottomBar) this.b;
                View view2 = (View) this.c;
                MenuItem menuItem = (MenuItem) this.d;
                View view3 = bottomBar.W;
                if (view2 != view3) {
                    if (view3 != null) {
                        bottomBar.q(view3);
                    }
                    bottomBar.r(view2);
                    MenuItem.OnMenuItemClickListener onMenuItemClickListener = bottomBar.a0;
                    if (onMenuItemClickListener != null) {
                        onMenuItemClickListener.onMenuItemClick(menuItem);
                    }
                    break;
                }
                break;
            default:
                MservicesActivity mservicesActivity = (MservicesActivity) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ButtonWithLoading buttonWithLoading = (ButtonWithLoading) this.d;
                mservicesActivity.s.dismiss();
                if (onClickListener != null) {
                    onClickListener.onClick(buttonWithLoading);
                }
                break;
        }
    }
}
