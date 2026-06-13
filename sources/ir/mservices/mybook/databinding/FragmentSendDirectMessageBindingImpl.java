package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.i73;
import defpackage.j73;
import defpackage.k73;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSendDirectMessageBindingImpl extends FragmentSendDirectMessageBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private OnClickListenerImpl mHandlerSendFeedBackSendBtnListenerAndroidViewViewOnClickListener;

    @NonNull
    private final RelativeLayout mboundView0;

    public static class OnClickListenerImpl implements View.OnClickListener {
        private k73.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k73.a aVar = this.value;
            k73 k73Var = k73.this;
            int i = k73.H;
            k73Var.Q2();
            if (k73.this.F.feedBackMsg.getText().toString().trim().equals("")) {
                k73 k73Var2 = k73.this;
                k73.P2(k73Var2, k73Var2.getActivity().getResources().getString(R.string.empty_content));
                return;
            }
            k73.this.h.W();
            k73 k73Var3 = k73.this;
            if (k73Var3.D) {
                k73Var3.a.b.b(k73Var3.B, k73Var3.C, k73Var3.F.feedBackMsg.getText().toString(), new i73(aVar));
            } else {
                k73Var3.a.b.f0(k73Var3.F.senderMail.getText().toString(), k73.this.F.feedBackMsg.getText().toString(), new j73(aVar));
            }
        }

        public OnClickListenerImpl setValue(k73.a aVar) {
            this.value = aVar;
            if (aVar == null) {
                return null;
            }
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.senderMail, 2);
        sparseIntArray.put(R.id.sendDirectMessageDivider, 3);
        sparseIntArray.put(R.id.feedBackMsg, 4);
    }

    public FragmentSendDirectMessageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        k73.a aVar = this.mHandler;
        OnClickListenerImpl value = null;
        long j2 = j & 3;
        if (j2 != 0 && aVar != null) {
            OnClickListenerImpl onClickListenerImpl = this.mHandlerSendFeedBackSendBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl == null) {
                onClickListenerImpl = new OnClickListenerImpl();
                this.mHandlerSendFeedBackSendBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl;
            }
            value = onClickListenerImpl.setValue(aVar);
        }
        if (j2 != 0) {
            this.sendDirectMessageSendBtn.setOnClickListener(value);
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

    @Override // ir.mservices.mybook.databinding.FragmentSendDirectMessageBinding
    public void setHandler(@Nullable k73.a aVar) {
        this.mHandler = aVar;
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
        setHandler((k73.a) obj);
        return true;
    }

    private FragmentSendDirectMessageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (EditText) objArr[4], (View) objArr[3], (Button) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.sendDirectMessageSendBtn.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
