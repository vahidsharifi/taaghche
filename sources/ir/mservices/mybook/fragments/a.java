package ir.mservices.mybook.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper;
import defpackage.bz0;
import defpackage.ch3;
import defpackage.cz0;
import defpackage.dh3;
import defpackage.s21;
import defpackage.t21;
import defpackage.to;
import defpackage.y53;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends to {
    public final /* synthetic */ int m0;
    public ViewComponentManager$FragmentContextWrapper n0;
    public boolean o0;
    public boolean p0 = false;

    public /* synthetic */ a(int i) {
        this.m0 = i;
    }

    private void B3() {
        if (this.n0 == null) {
            this.n0 = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.o0 = t21.a(super.getContext());
        }
    }

    @Override // defpackage.ca1, androidx.fragment.app.Fragment
    public final Context getContext() {
        switch (this.m0) {
            case 0:
                if (super.getContext() != null || this.o0) {
                    B3();
                }
                break;
            default:
                if (super.getContext() != null || this.o0) {
                    s3();
                }
                break;
        }
        return this.n0;
    }

    @Override // defpackage.to, defpackage.ca1, defpackage.t42, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        switch (this.m0) {
            case 0:
                super.onAttach(context);
                B3();
                t3();
                break;
            default:
                super.onAttach(context);
                s3();
                t3();
                break;
        }
    }

    @Override // defpackage.ca1, androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        switch (this.m0) {
            case 0:
                LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
                return layoutInflaterOnGetLayoutInflater.cloneInContext(new ViewComponentManager$FragmentContextWrapper(layoutInflaterOnGetLayoutInflater, this));
            default:
                LayoutInflater layoutInflaterOnGetLayoutInflater2 = super.onGetLayoutInflater(bundle);
                return layoutInflaterOnGetLayoutInflater2.cloneInContext(new ViewComponentManager$FragmentContextWrapper(layoutInflaterOnGetLayoutInflater2, this));
        }
    }

    public final void s3() {
        if (this.n0 == null) {
            this.n0 = new ViewComponentManager$FragmentContextWrapper(super.getContext(), this);
            this.o0 = t21.a(super.getContext());
        }
    }

    @Override // defpackage.ca1
    public final void t3() {
        switch (this.m0) {
            case 0:
                if (!this.p0) {
                    this.p0 = true;
                    ((cz0) i()).J0((bz0) this);
                }
                break;
            default:
                if (!this.p0) {
                    this.p0 = true;
                    ((dh3) i()).j((ch3) this);
                }
                break;
        }
    }

    @Override // defpackage.ca1, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        boolean z = true;
        switch (this.m0) {
            case 0:
                super.onAttach(activity);
                ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper = this.n0;
                if (viewComponentManager$FragmentContextWrapper != null && s21.b(viewComponentManager$FragmentContextWrapper) != activity) {
                    z = false;
                }
                y53.b(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
                B3();
                t3();
                break;
            default:
                super.onAttach(activity);
                ViewComponentManager$FragmentContextWrapper viewComponentManager$FragmentContextWrapper2 = this.n0;
                if (viewComponentManager$FragmentContextWrapper2 != null && s21.b(viewComponentManager$FragmentContextWrapper2) != activity) {
                    z = false;
                }
                y53.b(z, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
                s3();
                t3();
                break;
        }
    }
}
