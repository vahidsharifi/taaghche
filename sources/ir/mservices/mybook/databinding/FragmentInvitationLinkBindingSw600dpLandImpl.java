package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import defpackage.dl1;
import defpackage.rl;
import defpackage.vb2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.invitation.link.InvitationLinkViewModel;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.TextWithIcon;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.SquareImageView;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentInvitationLinkBindingSw600dpLandImpl extends FragmentInvitationLinkBinding implements vb2.a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;

    @Nullable
    private final View.OnClickListener mCallback10;

    @Nullable
    private final View.OnClickListener mCallback9;
    private long mDirtyFlags;

    @NonNull
    private final FrameLayout mboundView0;

    @NonNull
    private final ConstraintLayout mboundView1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline5, 9);
    }

    public FragmentInvitationLinkBindingSw600dpLandImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelLinkResponse(MutableLiveData<dl1> mutableLiveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelLoading(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelShowLayout(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // vb2.a
    public final void _internalCallbackOnClick(int i, View view) {
        if (i == 1) {
            InvitationLinkViewModel invitationLinkViewModel = this.mViewModel;
            if (invitationLinkViewModel != null) {
                invitationLinkViewModel.a();
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        InvitationLinkViewModel invitationLinkViewModel2 = this.mViewModel;
        if (invitationLinkViewModel2 != null) {
            invitationLinkViewModel2.b();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean zSafeUnbox;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        InvitationLinkViewModel invitationLinkViewModel = this.mViewModel;
        boolean zSafeUnbox2 = false;
        dl1 value = null;
        if ((31 & j) != 0) {
            if ((j & 25) != 0) {
                MutableLiveData<Boolean> mutableLiveData = invitationLinkViewModel != null ? invitationLinkViewModel.d : null;
                updateLiveDataRegistration(0, mutableLiveData);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j & 26) != 0) {
                MutableLiveData<Boolean> mutableLiveData2 = invitationLinkViewModel != null ? invitationLinkViewModel.f : null;
                updateLiveDataRegistration(1, mutableLiveData2);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveData2 != null ? mutableLiveData2.getValue() : null);
            }
            if ((j & 28) != 0) {
                MutableLiveData<dl1> mutableLiveData3 = invitationLinkViewModel != null ? invitationLinkViewModel.g : null;
                updateLiveDataRegistration(2, mutableLiveData3);
                if (mutableLiveData3 != null) {
                    value = mutableLiveData3.getValue();
                }
            }
        } else {
            zSafeUnbox = false;
        }
        if ((j & 16) != 0) {
            this.btnInvite.setOnClickListener(this.mCallback10);
            this.txtCopy.setOnClickListener(this.mCallback9);
        }
        if ((28 & j) != 0) {
            rl.c(this.imgInvitation, value);
            rl.b(this.txtDescription, value);
            rl.d(this.txtLink, value);
            rl.e(this.txtTitle, value);
        }
        if ((26 & j) != 0) {
            rl.a(this.mboundView1, zSafeUnbox2);
        }
        if ((j & 25) != 0) {
            rl.f(this.progress, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeViewModelLoading((MutableLiveData) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelShowLayout((MutableLiveData) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeViewModelLinkResponse((MutableLiveData) obj, i2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (13 != i) {
            return false;
        }
        setViewModel((InvitationLinkViewModel) obj);
        return true;
    }

    @Override // ir.mservices.mybook.databinding.FragmentInvitationLinkBinding
    public void setViewModel(@Nullable InvitationLinkViewModel invitationLinkViewModel) {
        this.mViewModel = invitationLinkViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(13);
        super.requestRebind();
    }

    private FragmentInvitationLinkBindingSw600dpLandImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ButtonWithLoading) objArr[7], (Guideline) objArr[9], null, null, (SquareImageView) objArr[2], null, (LProgressWheel) objArr[8], (TextWithIcon) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.btnInvite.setTag(null);
        this.imgInvitation.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        this.progress.setTag(null);
        this.txtCopy.setTag(null);
        this.txtDescription.setTag(null);
        this.txtLink.setTag(null);
        this.txtTitle.setTag(null);
        setRootTag(view);
        this.mCallback10 = new vb2(this, 2);
        this.mCallback9 = new vb2(this, 1);
        invalidateAll();
    }
}
