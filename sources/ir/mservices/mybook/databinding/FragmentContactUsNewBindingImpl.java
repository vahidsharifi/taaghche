package ir.mservices.mybook.databinding;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import defpackage.bl2;
import defpackage.dl2;
import defpackage.p12;
import defpackage.wv2;
import defpackage.y80;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentContactUsNewBindingImpl extends FragmentContactUsNewBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private OnClickListenerImpl1 mHandlerCallClickListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl3 mHandlerMessageHistoryClickListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl mHandlerOnTaaghcheGuildClickListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl4 mHandlerSendBookSuggestionBtnClickListenerAndroidViewViewOnClickListener;
    private OnClickListenerImpl2 mHandlerSendMessageBtnClickListenerAndroidViewViewOnClickListener;

    @NonNull
    private final MaterialCardView mboundView5;

    public static class OnClickListenerImpl implements View.OnClickListener {
        private y80.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y80.a aVar = this.value;
            aVar.getClass();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_faq", null);
            }
            CoreUrlResponse coreUrlResponseG = y80.this.c.g();
            aVar.a(wv2.b(coreUrlResponseG.knowledgeWebview.booleanValue(), coreUrlResponseG.knowledgeUrl, y80.this.c.i()), coreUrlResponseG.knowledgeWebview.booleanValue());
        }

        public OnClickListenerImpl setValue(y80.a aVar) {
            this.value = aVar;
            if (aVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl1 implements View.OnClickListener {
        private y80.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y80.a aVar = this.value;
            aVar.getClass();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_callsupport", null);
            }
            Intent intent = new Intent("android.intent.action.DIAL");
            StringBuilder sbA = p12.a("tel:");
            sbA.append(Uri.encode(y80.this.p));
            intent.setData(Uri.parse(sbA.toString()));
            intent.setFlags(268435456);
            try {
                y80.this.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(y80.this.getActivity(), y80.this.getResources().getString(R.string.no_dial_app), 0).show();
            }
        }

        public OnClickListenerImpl1 setValue(y80.a aVar) {
            this.value = aVar;
            if (aVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl2 implements View.OnClickListener {
        private y80.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y80.a aVar = this.value;
            aVar.getClass();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_messagesupport", null);
            }
            CoreUrlResponse coreUrlResponseG = y80.this.c.g();
            aVar.a(wv2.b(coreUrlResponseG.messageBoxWebview.booleanValue(), coreUrlResponseG.messageBoxSendUrl, y80.this.c.i()), coreUrlResponseG.messageBoxWebview.booleanValue());
        }

        public OnClickListenerImpl2 setValue(y80.a aVar) {
            this.value = aVar;
            if (aVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl3 implements View.OnClickListener {
        private y80.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y80.a aVar = this.value;
            aVar.getClass();
            dl2 dl2Var = bl2.a;
            if (dl2Var != null) {
                dl2Var.c("pf_click_messagehistory", null);
            }
            CoreUrlResponse coreUrlResponseG = y80.this.c.g();
            aVar.a(wv2.b(coreUrlResponseG.messageBoxWebview.booleanValue(), coreUrlResponseG.messageBoxUrl, y80.this.c.i()), coreUrlResponseG.messageBoxWebview.booleanValue());
        }

        public OnClickListenerImpl3 setValue(y80.a aVar) {
            this.value = aVar;
            if (aVar == null) {
                return null;
            }
            return this;
        }
    }

    public static class OnClickListenerImpl4 implements View.OnClickListener {
        private y80.a value;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.value.b(view);
        }

        public OnClickListenerImpl4 setValue(y80.a aVar) {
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
        sparseIntArray.put(R.id.root_1, 6);
        sparseIntArray.put(R.id.taaghcheGuidIcon, 7);
        sparseIntArray.put(R.id.taaghcheGuidTitle, 8);
        sparseIntArray.put(R.id.taaghcheGuidSubtitle, 9);
        sparseIntArray.put(R.id.taaghcheGuidArrow, 10);
        sparseIntArray.put(R.id.callIcon, 11);
        sparseIntArray.put(R.id.callTitle, 12);
        sparseIntArray.put(R.id.callSubtitle, 13);
        sparseIntArray.put(R.id.callArrow, 14);
        sparseIntArray.put(R.id.bookSuggestionIcon, 15);
        sparseIntArray.put(R.id.bookSuggestionTitle, 16);
        sparseIntArray.put(R.id.bookSuggestionSubtitle, 17);
        sparseIntArray.put(R.id.bookSuggestionArrow, 18);
        sparseIntArray.put(R.id.sendMessageIcon, 19);
        sparseIntArray.put(R.id.sendMessageTitle, 20);
        sparseIntArray.put(R.id.sendMessageSubtitle, 21);
        sparseIntArray.put(R.id.sendMessageArrow, 22);
    }

    public FragmentContactUsNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        OnClickListenerImpl4 value;
        OnClickListenerImpl1 value2;
        OnClickListenerImpl2 value3;
        OnClickListenerImpl3 value4;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        y80.a aVar = this.mHandler;
        long j2 = j & 3;
        OnClickListenerImpl value5 = null;
        if (j2 == 0 || aVar == null) {
            value = null;
            value2 = null;
            value3 = null;
            value4 = null;
        } else {
            OnClickListenerImpl onClickListenerImpl = this.mHandlerOnTaaghcheGuildClickListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl == null) {
                onClickListenerImpl = new OnClickListenerImpl();
                this.mHandlerOnTaaghcheGuildClickListenerAndroidViewViewOnClickListener = onClickListenerImpl;
            }
            value5 = onClickListenerImpl.setValue(aVar);
            OnClickListenerImpl1 onClickListenerImpl1 = this.mHandlerCallClickListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl1 == null) {
                onClickListenerImpl1 = new OnClickListenerImpl1();
                this.mHandlerCallClickListenerAndroidViewViewOnClickListener = onClickListenerImpl1;
            }
            value2 = onClickListenerImpl1.setValue(aVar);
            OnClickListenerImpl2 onClickListenerImpl2 = this.mHandlerSendMessageBtnClickListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl2 == null) {
                onClickListenerImpl2 = new OnClickListenerImpl2();
                this.mHandlerSendMessageBtnClickListenerAndroidViewViewOnClickListener = onClickListenerImpl2;
            }
            value3 = onClickListenerImpl2.setValue(aVar);
            OnClickListenerImpl3 onClickListenerImpl3 = this.mHandlerMessageHistoryClickListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl3 == null) {
                onClickListenerImpl3 = new OnClickListenerImpl3();
                this.mHandlerMessageHistoryClickListenerAndroidViewViewOnClickListener = onClickListenerImpl3;
            }
            value4 = onClickListenerImpl3.setValue(aVar);
            OnClickListenerImpl4 onClickListenerImpl4 = this.mHandlerSendBookSuggestionBtnClickListenerAndroidViewViewOnClickListener;
            if (onClickListenerImpl4 == null) {
                onClickListenerImpl4 = new OnClickListenerImpl4();
                this.mHandlerSendBookSuggestionBtnClickListenerAndroidViewViewOnClickListener = onClickListenerImpl4;
            }
            value = onClickListenerImpl4.setValue(aVar);
        }
        if (j2 != 0) {
            this.card1.setOnClickListener(value5);
            this.card2.setOnClickListener(value2);
            this.card3.setOnClickListener(value);
            this.card4.setOnClickListener(value4);
            this.mboundView5.setOnClickListener(value3);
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

    @Override // ir.mservices.mybook.databinding.FragmentContactUsNewBinding
    public void setHandler(@Nullable y80.a aVar) {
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
        setHandler((y80.a) obj);
        return true;
    }

    private FragmentContactUsNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[18], (ImageView) objArr[15], (TextView) objArr[17], (TextView) objArr[16], (ImageView) objArr[14], (ImageView) objArr[11], (TextView) objArr[13], (TextView) objArr[12], (MaterialCardView) objArr[1], (MaterialCardView) objArr[2], (MaterialCardView) objArr[3], (MaterialCardView) objArr[4], (NestedScrollView) objArr[0], (LinearLayout) objArr[6], (ImageView) objArr[22], (ImageView) objArr[19], (TextView) objArr[21], (TextView) objArr[20], (ImageView) objArr[10], (ImageView) objArr[7], (TextView) objArr[9], (TextView) objArr[8]);
        this.mDirtyFlags = -1L;
        this.card1.setTag(null);
        this.card2.setTag(null);
        this.card3.setTag(null);
        this.card4.setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArr[5];
        this.mboundView5 = materialCardView;
        materialCardView.setTag(null);
        this.nested.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
