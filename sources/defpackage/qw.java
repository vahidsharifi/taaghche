package defpackage;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import carbon.widget.EditText;
import carbon.widget.ImageView;
import carbon.widget.InputLayout;
import carbon.widget.RelativeLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class qw extends pw {

    @Nullable
    public static final SparseIntArray f;

    @NonNull
    public final ImageView c;

    @NonNull
    public final InputLayout d;
    public long e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f = sparseIntArray;
        sparseIntArray.put(R.id.carbon_marker, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qw(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        Object[] objArrMapBindings = ViewDataBinding.mapBindings(dataBindingComponent, view, 5, (ViewDataBinding.IncludedLayouts) null, f);
        super(dataBindingComponent, view, (EditText) objArrMapBindings[3]);
        this.e = -1L;
        this.a.setTag(null);
        ((RelativeLayout) objArrMapBindings[0]).setTag(null);
        ImageView imageView = (ImageView) objArrMapBindings[1];
        this.c = imageView;
        imageView.setTag(null);
        InputLayout inputLayout = (InputLayout) objArrMapBindings[2];
        this.d = inputLayout;
        inputLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        Drawable icon;
        String str;
        synchronized (this) {
            j = this.e;
            this.e = 0L;
        }
        pg1 pg1Var = this.b;
        long j2 = j & 3;
        String str2 = null;
        if (j2 == 0 || pg1Var == null) {
            icon = null;
            str = null;
        } else {
            String hint = pg1Var.getHint();
            String text = pg1Var.getText();
            icon = pg1Var.getIcon();
            str = hint;
            str2 = text;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.a, str2);
            ImageViewBindingAdapter.setImageDrawable(this.c, icon);
            this.d.setLabel(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean hasPendingBindings() {
        synchronized (this) {
            return this.e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void invalidateAll() {
        synchronized (this) {
            this.e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean setVariable(int i, @Nullable Object obj) {
        if (4 != i) {
            return false;
        }
        this.b = (pg1) obj;
        synchronized (this) {
            this.e |= 1;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
        return true;
    }
}
