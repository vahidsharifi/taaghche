package ir.taaghche.register.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import defpackage.wb2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;
import ir.taaghche.register.changePass.ChangePasswordViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentChangePasswordBindingSw400dpLandImpl extends FragmentChangePasswordBinding implements wb2.a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener edtPasswordInputLayoutandroidTextAttrChanged;

    @Nullable
    private final View.OnClickListener mCallback50;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.leftTopGuideLine, 3);
        sparseIntArray.put(R.id.txtPasswordInputLayout, 4);
        sparseIntArray.put(R.id.guideline, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.subtitle, 7);
    }

    public FragmentChangePasswordBindingSw400dpLandImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    private boolean onChangeViewModelPassword(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // wb2.a
    public final void _internalCallbackOnClick(int i, View view) {
        Boolean bool = this.mIsProfile;
        ChangePasswordViewModel changePasswordViewModel = this.mViewModel;
        String str = this.mCode;
        if (bool.booleanValue()) {
            if (changePasswordViewModel != null) {
                changePasswordViewModel.g();
            }
        } else {
            if (changePasswordViewModel != null) {
                changePasswordViewModel.h(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r10 = this;
            monitor-enter(r10)
            long r0 = r10.mDirtyFlags     // Catch: java.lang.Throwable -> L45
            r2 = 0
            r10.mDirtyFlags = r2     // Catch: java.lang.Throwable -> L45
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L45
            ir.taaghche.register.changePass.ChangePasswordViewModel r4 = r10.mViewModel
            r5 = 25
            long r5 = r5 & r0
            r7 = 0
            int r8 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r8 == 0) goto L25
            if (r4 == 0) goto L17
            androidx.databinding.ObservableField<java.lang.String> r4 = r4.i
            goto L18
        L17:
            r4 = r7
        L18:
            r8 = 0
            r10.updateRegistration(r8, r4)
            if (r4 == 0) goto L25
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            goto L26
        L25:
            r4 = r7
        L26:
            r8 = 16
            long r0 = r0 & r8
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 == 0) goto L3b
            ir.mservices.presentation.views.ButtonWithLoading r0 = r10.btnChangePass
            android.view.View$OnClickListener r1 = r10.mCallback50
            defpackage.je0.D(r0, r1)
            ir.mservices.presentation.views.EditText r0 = r10.edtPasswordInputLayout
            androidx.databinding.InverseBindingListener r1 = r10.edtPasswordInputLayoutandroidTextAttrChanged
            androidx.databinding.adapters.TextViewBindingAdapter.setTextWatcher(r0, r7, r7, r7, r1)
        L3b:
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L44
            ir.mservices.presentation.views.EditText r0 = r10.edtPasswordInputLayout
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r4)
        L44:
            return
        L45:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.register.databinding.FragmentChangePasswordBindingSw400dpLandImpl.executeBindings():void");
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
        if (i != 0) {
            return false;
        }
        return onChangeViewModelPassword((ObservableField) obj, i2);
    }

    @Override // ir.taaghche.register.databinding.FragmentChangePasswordBinding
    public void setCode(@Nullable String str) {
        this.mCode = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(3);
        super.requestRebind();
    }

    @Override // ir.taaghche.register.databinding.FragmentChangePasswordBinding
    public void setIsProfile(@Nullable Boolean bool) {
        this.mIsProfile = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(6);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (6 == i) {
            setIsProfile((Boolean) obj);
        } else if (3 == i) {
            setCode((String) obj);
        } else {
            if (13 != i) {
                return false;
            }
            setViewModel((ChangePasswordViewModel) obj);
        }
        return true;
    }

    @Override // ir.taaghche.register.databinding.FragmentChangePasswordBinding
    public void setViewModel(@Nullable ChangePasswordViewModel changePasswordViewModel) {
        this.mViewModel = changePasswordViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(13);
        super.requestRebind();
    }

    private FragmentChangePasswordBindingSw400dpLandImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, null, (ButtonWithLoading) objArr[2], (EditText) objArr[1], (Guideline) objArr[5], (View) objArr[3], (TextView) objArr[7], (TextView) objArr[6], null, (TextInputLayout) objArr[4]);
        this.edtPasswordInputLayoutandroidTextAttrChanged = new InverseBindingListener() { // from class: ir.taaghche.register.databinding.FragmentChangePasswordBindingSw400dpLandImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentChangePasswordBindingSw400dpLandImpl.this.edtPasswordInputLayout);
                ChangePasswordViewModel changePasswordViewModel = FragmentChangePasswordBindingSw400dpLandImpl.this.mViewModel;
                if (changePasswordViewModel != null) {
                    ObservableField<String> observableField = changePasswordViewModel.i;
                    if (observableField != null) {
                        observableField.set(textString);
                    }
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.btnChangePass.setTag(null);
        this.edtPasswordInputLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.mCallback50 = new wb2(this, 1);
        invalidateAll();
    }
}
