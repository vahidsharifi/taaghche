package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ub1 extends es1 {
    public boolean A0 = false;
    public ViewComponentManager$FragmentContextWrapper y0;
    public boolean z0;

    private void s3() {
        if (this.y0 == null) {
            this.y0 = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.z0 = t21.a(super.getContext());
        }
    }

    @Override // defpackage.es1, defpackage.xq0
    public /* bridge */ /* synthetic */ View V2(Object obj, View view, int i, int i2, ViewGroup viewGroup) {
        return V2((jp) obj, view, i, i2, viewGroup);
    }

    @Override // defpackage.wb1, androidx.fragment.app.Fragment
    public final Context getContext() {
        if (super.getContext() == null && !this.z0) {
            return null;
        }
        s3();
        return this.y0;
    }

    @Override // defpackage.wb1, defpackage.t42, androidx.fragment.app.Fragment
    @CallSuper
    public final void onAttach(Context context) {
        super.onAttach(context);
        s3();
        t3();
    }

    @Override // defpackage.wb1, androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(new ViewComponentManager$FragmentContextWrapper(layoutInflaterOnGetLayoutInflater, this));
    }

    @Override // defpackage.wb1
    public final void t3() {
        if (this.A0) {
            return;
        }
        this.A0 = true;
        ((yr1) i()).O((xr1) this);
    }

    @Override // defpackage.wb1, androidx.fragment.app.Fragment
    @CallSuper
    @MainThread
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.y0;
        y53.b(viewComponentManager$FragmentContextWrapper == null || s21.b(viewComponentManager$FragmentContextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        s3();
        t3();
    }
}
