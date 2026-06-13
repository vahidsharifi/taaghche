package ir.mservices.mybook.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.kr3;
import defpackage.ma0;
import defpackage.nb0;
import defpackage.qb0;
import defpackage.rb0;
import defpackage.sb0;
import defpackage.vb2;
import defpackage.wv2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public class ItemBottomsheetCreateUserCategoryBindingImpl extends ItemBottomsheetCreateUserCategoryBinding implements vb2.a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;

    @Nullable
    private final View.OnClickListener mCallback17;
    private long mDirtyFlags;

    @NonNull
    private final LinearLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.textInputLayout, 2);
        sparseIntArray.put(R.id.inputEditText, 3);
    }

    public ItemBottomsheetCreateUserCategoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // vb2.a
    public final void _internalCallbackOnClick(int i, View view) {
        qb0.b bVar = this.mHandler;
        if (bVar != null) {
            String strTrim = qb0.this.i.inputEditText.getText().toString().trim();
            if (ma0.m(strTrim)) {
                String string = qb0.this.getString(R.string.create_user_category_empty);
                TextInputLayout textInputLayout = qb0.this.i.textInputLayout;
                textInputLayout.setErrorIconDrawable((Drawable) null);
                textInputLayout.setError(string);
                return;
            }
            if (!wv2.m()) {
                qb0 qb0Var = qb0.this;
                qb0.B2(qb0Var, qb0Var.getActivity().getResources().getString(R.string.network_error));
                return;
            }
            qb0.this.i.buttonWithLoading.c();
            if (qb0.this.k == null) {
                qb0.this.l.b.t0(new nb0(strTrim, false, false), new rb0(bVar, strTrim));
                return;
            }
            kr3 kr3Var = new kr3(strTrim);
            int id = qb0.this.k.getId();
            qb0.this.l.b.u0(id, kr3Var, new sb0(bVar, id, strTrim));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        if ((j & 2) != 0) {
            this.buttonWithLoading.setOnClickListener(this.mCallback17);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // ir.mservices.mybook.databinding.ItemBottomsheetCreateUserCategoryBinding
    public void setHandler(@Nullable qb0.b bVar) {
        this.mHandler = bVar;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(5);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, @Nullable Object obj) {
        if (5 != i) {
            return false;
        }
        setHandler((qb0.b) obj);
        return true;
    }

    private ItemBottomsheetCreateUserCategoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ButtonWithLoading) objArr[1], (EditText) objArr[3], (TextInputLayout) objArr[2]);
        this.mDirtyFlags = -1L;
        this.buttonWithLoading.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.mCallback17 = new vb2(this, 1);
        invalidateAll();
    }
}
