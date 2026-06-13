package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes2.dex */
public abstract class id1 extends g13 implements i51 {
    public ViewComponentManager$FragmentContextWrapper q;
    public boolean r;
    public volatile s21 s;
    public final Object y = new Object();
    public boolean z = false;

    public final void O2() {
        if (this.q == null) {
            this.q = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.r = t21.a(super.getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.r) {
            return null;
        }
        O2();
        return this.q;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.s == null) {
            synchronized (this.y) {
                if (this.s == null) {
                    this.s = new s21(this);
                }
            }
        }
        return this.s.i();
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    @CallSuper
    public final void onAttach(Context context) {
        super.onAttach(context);
        O2();
        if (this.z) {
            return;
        }
        this.z = true;
        ((g73) i()).S((SendCommentNewFragment) this);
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
        ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.q;
        y53.b(viewComponentManager$FragmentContextWrapper == null || s21.b(viewComponentManager$FragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        O2();
        if (this.z) {
            return;
        }
        this.z = true;
        ((g73) i()).S((SendCommentNewFragment) this);
    }
}
