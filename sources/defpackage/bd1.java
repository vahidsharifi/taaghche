package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.b;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bd1 extends b implements i51 {
    public ViewComponentManager$FragmentContextWrapper a;
    public boolean b;
    public volatile s21 c;
    public final Object d = new Object();
    public boolean e = false;

    @Override // androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.b) {
            return null;
        }
        v2();
        return this.a;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return aj0.b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.c == null) {
            synchronized (this.d) {
                if (this.c == null) {
                    this.c = new s21(this);
                }
            }
        }
        return this.c.i();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        v2();
        if (this.e) {
            return;
        }
        this.e = true;
        ((qu2) i()).X((ju2) this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(new ViewComponentManager$FragmentContextWrapper(layoutInflaterOnGetLayoutInflater, this));
    }

    public final void v2() {
        if (this.a == null) {
            this.a = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.b = t21.a(super.getContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    @MainThread
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.a;
        y53.b(viewComponentManager$FragmentContextWrapper == null || s21.b(viewComponentManager$FragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        v2();
        if (this.e) {
            return;
        }
        this.e = true;
        ((qu2) i()).X((ju2) this);
    }
}
