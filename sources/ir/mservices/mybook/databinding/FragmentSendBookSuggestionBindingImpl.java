package ir.mservices.mybook.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import defpackage.t63;
import defpackage.u63;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentSendBookSuggestionBindingImpl extends FragmentSendBookSuggestionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private OnClickListenerImpl mHandlerSendBookSuggestionSendBtnListenerAndroidViewViewOnClickListener;

    @NonNull
    private final RelativeLayout mboundView0;

    public static class OnClickListenerImpl implements View.OnClickListener {
        private u63.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u63.a aVar = this.value;
            u63 u63Var = u63.this;
            int i = u63.D;
            u63Var.Q2();
            if (u63.this.B.suggestedBookName.getText().toString().trim().equals("")) {
                u63 u63Var2 = u63.this;
                u63.P2(u63Var2, u63Var2.getActivity().getResources().getString(R.string.empty_content));
            } else {
                u63.this.h.W();
                u63 u63Var3 = u63.this;
                u63Var3.a.b.a0(u63Var3.B.suggestedBookName.getText().toString().trim(), u63.this.B.suggestedBookAuthor.getText().toString().trim(), u63.this.B.suggestedBookPublisher.getText().toString().trim(), u63.this.B.suggestedBookDescription.getText().toString(), new t63(aVar));
            }
        }

        public OnClickListenerImpl setValue(u63.a aVar) {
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
        sparseIntArray.put(R.id.frame, 2);
        sparseIntArray.put(R.id.sendBookSuggestionDividerTop, 3);
        sparseIntArray.put(R.id.suggestedBookName, 4);
        sparseIntArray.put(R.id.sendBookSuggestionDivider10, 5);
        sparseIntArray.put(R.id.suggestedBookAuthor, 6);
        sparseIntArray.put(R.id.sendBookSuggestionDivider20, 7);
        sparseIntArray.put(R.id.suggestedBookPublisher, 8);
        sparseIntArray.put(R.id.sendBookSuggestionDivider30, 9);
        sparseIntArray.put(R.id.suggestedBookDescription, 10);
    }

    public FragmentSendBookSuggestionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        u63.a aVar = this.mHandler;
        OnClickListenerImpl value = null;
        long j2 = j & 3;
        if (j2 != 0 && aVar != null) {
            OnClickListenerImpl onClickListenerImpl = this.mHandlerSendBookSuggestionSendBtnListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl == null) {
                onClickListenerImpl = new OnClickListenerImpl();
                this.mHandlerSendBookSuggestionSendBtnListenerAndroidViewViewOnClickListener = onClickListenerImpl;
            }
            value = onClickListenerImpl.setValue(aVar);
        }
        if (j2 != 0) {
            this.sendBookSuggestionSendBtn.setOnClickListener(value);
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

    @Override // ir.mservices.mybook.databinding.FragmentSendBookSuggestionBinding
    public void setHandler(@Nullable u63.a aVar) {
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
        setHandler((u63.a) obj);
        return true;
    }

    private FragmentSendBookSuggestionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[2], (View) objArr[5], (View) objArr[7], (View) objArr[9], (View) objArr[3], (Button) objArr[1], (EditText) objArr[6], (EditText) objArr[10], (EditText) objArr[4], (EditText) objArr[8]);
        this.mDirtyFlags = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        this.sendBookSuggestionSendBtn.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
