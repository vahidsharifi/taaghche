package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes2.dex */
public final class ci implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ BadgeDrawable c;

    public ci(BadgeDrawable badgeDrawable, View view, FrameLayout frameLayout) {
        this.c = badgeDrawable;
        this.a = view;
        this.b = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.m(this.a, this.b);
    }
}
