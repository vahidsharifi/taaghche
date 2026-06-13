package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ta1<Item> extends xq0<Item> implements i51 {
    public ViewComponentManager$FragmentContextWrapper J;
    public boolean K;
    public volatile s21 L;
    public final Object M = new Object();
    public boolean N = false;

    @Override // androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.K) {
            return null;
        }
        s3();
        return this.J;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.L == null) {
            synchronized (this.M) {
                if (this.L == null) {
                    this.L = new s21(this);
                }
            }
        }
        return this.L.i();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    @CallSuper
    public final void onAttach(Context context) {
        super.onAttach(context);
        s3();
        if (this.N) {
            return;
        }
        this.N = true;
        ((d60) i()).d0((c60) this);
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(new ViewComponentManager$FragmentContextWrapper(layoutInflaterOnGetLayoutInflater, this));
    }

    public final void s3() {
        if (this.J == null) {
            this.J = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.K = t21.a(super.getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    @MainThread
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.J;
        y53.b(viewComponentManager$FragmentContextWrapper == null || s21.b(viewComponentManager$FragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        s3();
        if (this.N) {
            return;
        }
        this.N = true;
        ((d60) i()).d0((c60) this);
    }
}
