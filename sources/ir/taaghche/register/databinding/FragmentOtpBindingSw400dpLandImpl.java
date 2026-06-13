package ir.taaghche.register.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import defpackage.je0;
import defpackage.wb2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.otp.OtpView;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.register.otp.OtpViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentOtpBindingSw400dpLandImpl extends FragmentOtpBinding implements wb2.a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;

    @Nullable
    private final View.OnClickListener mCallback35;

    @Nullable
    private final View.OnClickListener mCallback36;

    @Nullable
    private final View.OnClickListener mCallback37;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rightTopGuideLine, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.subtitle, 7);
        sparseIntArray.put(R.id.guideline, 8);
        sparseIntArray.put(R.id.leftTopGuideLine, 9);
        sparseIntArray.put(R.id.editMobile, 10);
        sparseIntArray.put(R.id.edtOtp, 11);
        sparseIntArray.put(R.id.txtOtpError, 12);
        sparseIntArray.put(R.id.noUserName, 13);
        sparseIntArray.put(R.id.txtOtpRemainder, 14);
        sparseIntArray.put(R.id.otpProgressbar, 15);
        sparseIntArray.put(R.id.txtRetry, 16);
        sparseIntArray.put(R.id.txtRetryTitle, 17);
        sparseIntArray.put(R.id.btnOtp, 18);
        sparseIntArray.put(R.id.or, 19);
    }

    public FragmentOtpBindingSw400dpLandImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private boolean onChangeOtpViewModelEmailOrPhone(ObservableField<String> observableField, int i) {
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
        if (i == 1) {
            OtpViewModel otpViewModel = this.mOtpViewModel;
            if (otpViewModel != null) {
                otpViewModel.i();
                return;
            }
            return;
        }
        if (i == 2) {
            OtpViewModel otpViewModel2 = this.mOtpViewModel;
            if (otpViewModel2 != null) {
                otpViewModel2.j();
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        OtpViewModel otpViewModel3 = this.mOtpViewModel;
        if (otpViewModel3 != null) {
            otpViewModel3.j();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        OtpViewModel otpViewModel = this.mOtpViewModel;
        long j2 = 7 & j;
        String str = null;
        if (j2 != 0) {
            ObservableField<String> observableField = otpViewModel != null ? otpViewModel.n : null;
            updateRegistration(0, observableField);
            if (observableField != null) {
                str = observableField.get();
            }
        }
        if ((j & 4) != 0) {
            je0.D(this.btnPass, this.mCallback37);
            je0.D(this.loginWithPass, this.mCallback36);
            je0.D(this.txtEdit, this.mCallback35);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.txtEmailOrPhone, str);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeOtpViewModelEmailOrPhone((ObservableField) obj, i2);
    }

    @Override // ir.taaghche.register.databinding.FragmentOtpBinding
    public void setOtpViewModel(@Nullable OtpViewModel otpViewModel) {
        this.mOtpViewModel = otpViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (8 != i) {
            return false;
        }
        setOtpViewModel((OtpViewModel) obj);
        return true;
    }

    private FragmentOtpBindingSw400dpLandImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, null, (ButtonWithLoading) objArr[18], (ButtonWithLoading) objArr[4], (LinearLayout) objArr[10], (OtpView) objArr[11], (Guideline) objArr[8], (View) objArr[9], (TextView) objArr[3], (LinearLayout) objArr[13], (TextView) objArr[19], (LProgressWheel) objArr[15], (View) objArr[5], (ScrollView) objArr[0], (TextView) objArr[7], (TextView) objArr[6], null, (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[12], (TextView) objArr[14], (TextView) objArr[16], (TextView) objArr[17]);
        this.mDirtyFlags = -1L;
        this.btnPass.setTag(null);
        this.loginWithPass.setTag(null);
        this.scrollView.setTag(null);
        this.txtEdit.setTag(null);
        this.txtEmailOrPhone.setTag(null);
        setRootTag(view);
        this.mCallback37 = new wb2(this, 3);
        this.mCallback35 = new wb2(this, 1);
        this.mCallback36 = new wb2(this, 2);
        invalidateAll();
    }
}
