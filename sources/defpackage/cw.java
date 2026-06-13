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
import carbon.widget.ImageView;
import carbon.widget.RelativeLayout;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class cw extends bw {

    @Nullable
    public static final SparseIntArray g;

    @NonNull
    public final ImageView e;
    public long f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g = sparseIntArray;
        sparseIntArray.put(R.id.carbon_marker, 5);
        sparseIntArray.put(R.id.carbon_marker2, 6);
        sparseIntArray.put(R.id.carbon_marker3, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cw(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        Object[] objArrMapBindings = ViewDataBinding.mapBindings(dataBindingComponent, view, 8, (ViewDataBinding.IncludedLayouts) null, g);
        TextView textView = (TextView) objArrMapBindings[4];
        super(dataBindingComponent, view, textView, (TextView) objArrMapBindings[3], (TextView) objArrMapBindings[2]);
        this.f = -1L;
        this.a.setTag(null);
        this.b.setTag(null);
        this.c.setTag(null);
        ((RelativeLayout) objArrMapBindings[0]).setTag(null);
        ImageView imageView = (ImageView) objArrMapBindings[1];
        this.e = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void executeBindings() {
        long j;
        String str;
        String strN;
        Drawable drawableP;
        synchronized (this) {
            j = this.f;
            this.f = 0L;
        }
        mh mhVar = this.d;
        long j2 = j & 3;
        String str2 = null;
        if (j2 == 0 || mhVar == null) {
            str = null;
            strN = null;
            drawableP = null;
        } else {
            String text = mhVar.getText();
            strN = mhVar.n();
            String strQ = mhVar.q();
            drawableP = mhVar.p();
            str = text;
            str2 = strQ;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.a, str2);
            TextViewBindingAdapter.setText(this.b, strN);
            TextViewBindingAdapter.setText(this.c, str);
            ImageViewBindingAdapter.setImageDrawable(this.e, drawableP);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean hasPendingBindings() {
        synchronized (this) {
            return this.f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void invalidateAll() {
        synchronized (this) {
            this.f = 2L;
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
        this.d = (mh) obj;
        synchronized (this) {
            this.f |= 1;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
        return true;
    }
}
