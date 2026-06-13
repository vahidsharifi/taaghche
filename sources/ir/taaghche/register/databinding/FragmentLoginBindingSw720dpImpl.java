package ir.taaghche.register.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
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
import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentLoginBindingSw720dpImpl extends FragmentLoginBinding implements wb2.a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener edtLoginInputLayoutandroidTextAttrChanged;

    @Nullable
    private final View.OnClickListener mCallback1;

    @Nullable
    private final View.OnClickListener mCallback2;

    @Nullable
    private final View.OnClickListener mCallback3;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.topGuideLine, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.subtitle, 7);
        sparseIntArray.put(R.id.txtLoginInputLayout, 8);
        sparseIntArray.put(R.id.or, 9);
        sparseIntArray.put(R.id.linearGoogle, 10);
        sparseIntArray.put(R.id.txtGoogle, 11);
        sparseIntArray.put(R.id.imgGoogle, 12);
        sparseIntArray.put(R.id.middle_view, 13);
        sparseIntArray.put(R.id.noUserName, 14);
    }

    public FragmentLoginBindingSw720dpImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, sIncludes, sViewsWithIds));
    }

    private boolean onChangeLoginViewModelEmailOrPhone(ObservableField<String> observableField, int i) {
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
            Boolean bool = this.mSignUp;
            Boolean bool2 = this.mSplash;
            LoginViewModel loginViewModel = this.mLoginViewModel;
            if (bool.booleanValue()) {
                if (loginViewModel != null) {
                    loginViewModel.l(bool2.booleanValue());
                    return;
                }
                return;
            } else {
                if (loginViewModel != null) {
                    loginViewModel.p(bool2.booleanValue());
                    return;
                }
                return;
            }
        }
        if (i == 2) {
            Boolean bool3 = this.mSignUp;
            Boolean bool4 = this.mSplash;
            LoginViewModel loginViewModel2 = this.mLoginViewModel;
            if (loginViewModel2 != null) {
                loginViewModel2.j(bool4.booleanValue(), bool3.booleanValue());
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        Boolean bool5 = this.mSplash;
        LoginViewModel loginViewModel3 = this.mLoginViewModel;
        if (loginViewModel3 != null) {
            loginViewModel3.k(bool5.booleanValue());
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
            long r0 = r10.mDirtyFlags     // Catch: java.lang.Throwable -> L53
            r2 = 0
            r10.mDirtyFlags = r2     // Catch: java.lang.Throwable -> L53
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L53
            ir.taaghche.register.login.LoginViewModel r4 = r10.mLoginViewModel
            r5 = 25
            long r5 = r5 & r0
            r7 = 0
            int r8 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r8 == 0) goto L25
            if (r4 == 0) goto L17
            androidx.databinding.ObservableField<java.lang.String> r4 = r4.g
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
            if (r8 == 0) goto L49
            ir.mservices.presentation.views.ButtonWithLoading r0 = r10.btnLogin
            android.view.View$OnClickListener r1 = r10.mCallback1
            defpackage.je0.D(r0, r1)
            ir.mservices.presentation.views.EditText r0 = r10.edtLoginInputLayout
            androidx.databinding.InverseBindingListener r1 = r10.edtLoginInputLayoutandroidTextAttrChanged
            androidx.databinding.adapters.TextViewBindingAdapter.setTextWatcher(r0, r7, r7, r7, r1)
            ir.mservices.presentation.TextView r0 = r10.rules
            android.view.View$OnClickListener r1 = r10.mCallback3
            defpackage.je0.D(r0, r1)
            ir.mservices.presentation.TextView r0 = r10.txtLogin
            android.view.View$OnClickListener r1 = r10.mCallback2
            defpackage.je0.D(r0, r1)
        L49:
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L52
            ir.mservices.presentation.views.EditText r0 = r10.edtLoginInputLayout
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r4)
        L52:
            return
        L53:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L53
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.register.databinding.FragmentLoginBindingSw720dpImpl.executeBindings():void");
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
        return onChangeLoginViewModelEmailOrPhone((ObservableField) obj, i2);
    }

    @Override // ir.taaghche.register.databinding.FragmentLoginBinding
    public void setLoginViewModel(@Nullable LoginViewModel loginViewModel) {
        this.mLoginViewModel = loginViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    @Override // ir.taaghche.register.databinding.FragmentLoginBinding
    public void setSignUp(@Nullable Boolean bool) {
        this.mSignUp = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // ir.taaghche.register.databinding.FragmentLoginBinding
    public void setSplash(@Nullable Boolean bool) {
        this.mSplash = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(12);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (11 == i) {
            setSignUp((Boolean) obj);
        } else if (12 == i) {
            setSplash((Boolean) obj);
        } else {
            if (7 != i) {
                return false;
            }
            setLoginViewModel((LoginViewModel) obj);
        }
        return true;
    }

    private FragmentLoginBindingSw720dpImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, null, (ButtonWithLoading) objArr[2], (EditText) objArr[1], null, (ImageView) objArr[12], (LinearLayout) objArr[10], (View) objArr[13], (LinearLayout) objArr[14], (TextView) objArr[9], (TextView) objArr[4], null, (TextView) objArr[7], (TextView) objArr[6], (View) objArr[5], (TextView) objArr[11], (TextView) objArr[3], (TextInputLayout) objArr[8]);
        this.edtLoginInputLayoutandroidTextAttrChanged = new InverseBindingListener() { // from class: ir.taaghche.register.databinding.FragmentLoginBindingSw720dpImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentLoginBindingSw720dpImpl.this.edtLoginInputLayout);
                LoginViewModel loginViewModel = FragmentLoginBindingSw720dpImpl.this.mLoginViewModel;
                if (loginViewModel != null) {
                    ObservableField<String> observableField = loginViewModel.g;
                    if (observableField != null) {
                        observableField.set(textString);
                    }
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.btnLogin.setTag(null);
        this.edtLoginInputLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.rules.setTag(null);
        this.txtLogin.setTag(null);
        setRootTag(view);
        this.mCallback2 = new wb2(this, 2);
        this.mCallback3 = new wb2(this, 3);
        this.mCallback1 = new wb2(this, 1);
        invalidateAll();
    }
}
