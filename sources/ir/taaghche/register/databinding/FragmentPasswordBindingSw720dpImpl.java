package ir.taaghche.register.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import ir.taaghche.register.pass.PasswordViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPasswordBindingSw720dpImpl extends FragmentPasswordBinding implements wb2.a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener edtPasswordInputLayoutandroidTextAttrChanged;

    @Nullable
    private final View.OnClickListener mCallback22;

    @Nullable
    private final View.OnClickListener mCallback23;

    @Nullable
    private final View.OnClickListener mCallback24;

    @Nullable
    private final View.OnClickListener mCallback25;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.topGuideLine, 7);
        sparseIntArray.put(R.id.title, 8);
        sparseIntArray.put(R.id.subtitle, 9);
        sparseIntArray.put(R.id.editMobile, 10);
        sparseIntArray.put(R.id.txtPasswordInputLayout, 11);
        sparseIntArray.put(R.id.or, 12);
    }

    public FragmentPasswordBindingSw720dpImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private boolean onChangePassViewModelEmailOrPhone(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangePassViewModelPassword(ObservableField<String> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // wb2.a
    public final void _internalCallbackOnClick(int i, View view) {
        if (i == 1) {
            PasswordViewModel passwordViewModel = this.mPassViewModel;
            if (passwordViewModel != null) {
                passwordViewModel.f();
                return;
            }
            return;
        }
        if (i == 2) {
            Boolean bool = this.mSplash;
            PasswordViewModel passwordViewModel2 = this.mPassViewModel;
            if (passwordViewModel2 != null) {
                passwordViewModel2.g(bool.booleanValue());
                return;
            }
            return;
        }
        if (i == 3) {
            Boolean bool2 = this.mSplash;
            PasswordViewModel passwordViewModel3 = this.mPassViewModel;
            if (passwordViewModel3 != null) {
                bool2.booleanValue();
                passwordViewModel3.i();
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        Boolean bool3 = this.mSplash;
        PasswordViewModel passwordViewModel4 = this.mPassViewModel;
        if (passwordViewModel4 != null) {
            passwordViewModel4.h(bool3.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.mDirtyFlags     // Catch: java.lang.Throwable -> L8c
            r2 = 0
            r14.mDirtyFlags = r2     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L8c
            ir.taaghche.register.pass.PasswordViewModel r4 = r14.mPassViewModel
            r5 = 23
            long r5 = r5 & r0
            r7 = 22
            r9 = 21
            r11 = 0
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L4b
            long r5 = r0 & r9
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L2f
            if (r4 == 0) goto L21
            androidx.databinding.ObservableField<java.lang.String> r5 = r4.n
            goto L22
        L21:
            r5 = r11
        L22:
            r6 = 0
            r14.updateRegistration(r6, r5)
            if (r5 == 0) goto L2f
            java.lang.Object r5 = r5.get()
            java.lang.String r5 = (java.lang.String) r5
            goto L30
        L2f:
            r5 = r11
        L30:
            long r12 = r0 & r7
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r6 == 0) goto L49
            if (r4 == 0) goto L3b
            androidx.databinding.ObservableField<java.lang.String> r4 = r4.o
            goto L3c
        L3b:
            r4 = r11
        L3c:
            r6 = 1
            r14.updateRegistration(r6, r4)
            if (r4 == 0) goto L49
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            goto L4d
        L49:
            r4 = r11
            goto L4d
        L4b:
            r4 = r11
            r5 = r4
        L4d:
            r12 = 16
            long r12 = r12 & r0
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r6 == 0) goto L77
            ir.mservices.presentation.views.ButtonWithLoading r6 = r14.btnOtp
            android.view.View$OnClickListener r12 = r14.mCallback25
            defpackage.je0.D(r6, r12)
            ir.mservices.presentation.views.ButtonWithLoading r6 = r14.btnPass
            android.view.View$OnClickListener r12 = r14.mCallback24
            defpackage.je0.D(r6, r12)
            ir.mservices.presentation.views.EditText r6 = r14.edtPasswordInputLayout
            androidx.databinding.InverseBindingListener r12 = r14.edtPasswordInputLayoutandroidTextAttrChanged
            androidx.databinding.adapters.TextViewBindingAdapter.setTextWatcher(r6, r11, r11, r11, r12)
            ir.mservices.presentation.TextView r6 = r14.forgetPass
            android.view.View$OnClickListener r11 = r14.mCallback23
            defpackage.je0.D(r6, r11)
            ir.mservices.presentation.TextView r6 = r14.txtEdit
            android.view.View$OnClickListener r11 = r14.mCallback22
            defpackage.je0.D(r6, r11)
        L77:
            long r7 = r7 & r0
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 == 0) goto L81
            ir.mservices.presentation.views.EditText r6 = r14.edtPasswordInputLayout
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r6, r4)
        L81:
            long r0 = r0 & r9
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L8b
            ir.mservices.presentation.TextView r0 = r14.txtEmailOrPhone
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r5)
        L8b:
            return
        L8c:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L8c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.register.databinding.FragmentPasswordBindingSw720dpImpl.executeBindings():void");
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
            return onChangePassViewModelEmailOrPhone((ObservableField) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangePassViewModelPassword((ObservableField) obj, i2);
    }

    @Override // ir.taaghche.register.databinding.FragmentPasswordBinding
    public void setPassViewModel(@Nullable PasswordViewModel passwordViewModel) {
        this.mPassViewModel = passwordViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(9);
        super.requestRebind();
    }

    @Override // ir.taaghche.register.databinding.FragmentPasswordBinding
    public void setSplash(@Nullable Boolean bool) {
        this.mSplash = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(12);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (9 == i) {
            setPassViewModel((PasswordViewModel) obj);
        } else {
            if (12 != i) {
                return false;
            }
            setSplash((Boolean) obj);
        }
        return true;
    }

    private FragmentPasswordBindingSw720dpImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, null, (ButtonWithLoading) objArr[6], (ButtonWithLoading) objArr[5], (LinearLayout) objArr[10], (EditText) objArr[3], (TextView) objArr[4], null, null, (TextView) objArr[12], null, (TextView) objArr[9], (TextView) objArr[8], (View) objArr[7], (TextView) objArr[2], (TextView) objArr[1], (TextInputLayout) objArr[11]);
        this.edtPasswordInputLayoutandroidTextAttrChanged = new InverseBindingListener() { // from class: ir.taaghche.register.databinding.FragmentPasswordBindingSw720dpImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentPasswordBindingSw720dpImpl.this.edtPasswordInputLayout);
                PasswordViewModel passwordViewModel = FragmentPasswordBindingSw720dpImpl.this.mPassViewModel;
                if (passwordViewModel != null) {
                    ObservableField<String> observableField = passwordViewModel.o;
                    if (observableField != null) {
                        observableField.set(textString);
                    }
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.btnOtp.setTag(null);
        this.btnPass.setTag(null);
        this.edtPasswordInputLayout.setTag(null);
        this.forgetPass.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.txtEdit.setTag(null);
        this.txtEmailOrPhone.setTag(null);
        setRootTag(view);
        this.mCallback25 = new wb2(this, 4);
        this.mCallback23 = new wb2(this, 2);
        this.mCallback24 = new wb2(this, 3);
        this.mCallback22 = new wb2(this, 1);
        invalidateAll();
    }
}
