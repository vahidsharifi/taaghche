package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;

/* JADX INFO: loaded from: classes2.dex */
public abstract class uc1 extends t42 implements i51 {
    public ViewComponentManager$FragmentContextWrapper k;
    public boolean l;
    public volatile s21 m;
    public final Object n = new Object();
    public boolean o = false;

    public final void O2() {
        if (this.k == null) {
            this.k = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.l = t21.a(super.getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.l) {
            return null;
        }
        O2();
        return this.k;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.m == null) {
            synchronized (this.n) {
                if (this.m == null) {
                    this.m = new s21(this);
                }
            }
        }
        return this.m.i();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        O2();
        if (this.o) {
            return;
        }
        this.o = true;
        ((hn2) i()).H((QuoteCommentsListFragment) this);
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
        ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.k;
        y53.b(viewComponentManager$FragmentContextWrapper == null || s21.b(viewComponentManager$FragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        O2();
        if (this.o) {
            return;
        }
        this.o = true;
        ((hn2) i()).H((QuoteCommentsListFragment) this);
    }
}
