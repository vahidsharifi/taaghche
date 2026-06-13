package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rc1 extends gf implements i51 {
    public ViewComponentManager$FragmentContextWrapper p;
    public boolean q;
    public volatile s21 r;
    public final Object s = new Object();
    public boolean y = false;

    private void Y2() {
        if (this.p == null) {
            this.p = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.q = t21.a(super.getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.q) {
            return null;
        }
        Y2();
        return this.p;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.r == null) {
            synchronized (this.s) {
                if (this.r == null) {
                    this.r = new s21(this);
                }
            }
        }
        return this.r.i();
    }

    @Override // defpackage.gf, androidx.fragment.app.Fragment
    @CallSuper
    public final void onAttach(Context context) {
        super.onAttach(context);
        Y2();
        if (this.y) {
            return;
        }
        this.y = true;
        ((ri2) i()).f((ii2) this);
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(new ViewComponentManager$FragmentContextWrapper(layoutInflaterOnGetLayoutInflater, this));
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    @MainThread
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.p;
        y53.b(viewComponentManager$FragmentContextWrapper == null || s21.b(viewComponentManager$FragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        Y2();
        if (this.y) {
            return;
        }
        this.y = true;
        ((ri2) i()).f((ii2) this);
    }
}
