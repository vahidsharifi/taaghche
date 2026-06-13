package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.qu3;

/* JADX INFO: loaded from: classes2.dex */
class g<V extends View> extends CoordinatorLayout.Behavior<V> {
    public qu3 a;
    public int b;

    public g() {
        this.b = 0;
    }

    public final int a() {
        qu3 qu3Var = this.a;
        if (qu3Var != null) {
            return qu3Var.d;
        }
        return 0;
    }

    public void b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        coordinatorLayout.onLayoutChild(v, i);
    }

    public final boolean c(int i) {
        qu3 qu3Var = this.a;
        if (qu3Var != null) {
            return qu3Var.b(i);
        }
        this.b = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        b(coordinatorLayout, v, i);
        if (this.a == null) {
            this.a = new qu3(v);
        }
        qu3 qu3Var = this.a;
        qu3Var.b = qu3Var.a.getTop();
        qu3Var.c = qu3Var.a.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        this.a.b(i2);
        this.b = 0;
        return true;
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }
}
