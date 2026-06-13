package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TGSwitchButton;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogEpubShareBinding implements ViewBinding {

    @NonNull
    public final TextView allowComments;

    @NonNull
    public final View divider;

    @NonNull
    public final View dividerActionQoute;

    @NonNull
    public final FrameLayout quoteDialogActionBar;

    @NonNull
    public final TextView quoteDialogActionBarTitle;

    @NonNull
    public final FrameLayout quoteDialogContainer;

    @NonNull
    public final ImageView quoteDialogLeftArrow;

    @NonNull
    public final ImageView quoteDialogShareBtn;

    @NonNull
    public final FrameLayout quoteRootView;

    @NonNull
    public final FrameLayout quoteShareBtn;

    @NonNull
    public final TextView quoteShareBtnText;

    @NonNull
    public final EditText quoteShareDesc;

    @NonNull
    public final LProgressWheel quoteShareProgress;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final ScrollView scrollView;

    @NonNull
    public final TGSwitchButton sendQuoteSwitchButton;

    @NonNull
    public final LinearLayout sendQuoteSwitchButtonPanel;

    private DialogEpubShareBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull View view, @NonNull View view2, @NonNull FrameLayout frameLayout2, @NonNull TextView textView2, @NonNull FrameLayout frameLayout3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5, @NonNull TextView textView3, @NonNull EditText editText, @NonNull LProgressWheel lProgressWheel, @NonNull ScrollView scrollView, @NonNull TGSwitchButton tGSwitchButton, @NonNull LinearLayout linearLayout) {
        this.rootView = frameLayout;
        this.allowComments = textView;
        this.divider = view;
        this.dividerActionQoute = view2;
        this.quoteDialogActionBar = frameLayout2;
        this.quoteDialogActionBarTitle = textView2;
        this.quoteDialogContainer = frameLayout3;
        this.quoteDialogLeftArrow = imageView;
        this.quoteDialogShareBtn = imageView2;
        this.quoteRootView = frameLayout4;
        this.quoteShareBtn = frameLayout5;
        this.quoteShareBtnText = textView3;
        this.quoteShareDesc = editText;
        this.quoteShareProgress = lProgressWheel;
        this.scrollView = scrollView;
        this.sendQuoteSwitchButton = tGSwitchButton;
        this.sendQuoteSwitchButtonPanel = linearLayout;
    }

    @NonNull
    public static DialogEpubShareBinding bind(@NonNull View view) {
        int i = R.id.allow_comments;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.allow_comments);
        if (textView != null) {
            i = R.id.divider;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider);
            if (viewFindChildViewById != null) {
                i = R.id.dividerActionQoute;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.dividerActionQoute);
                if (viewFindChildViewById2 != null) {
                    i = R.id.quoteDialogActionBar;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.quoteDialogActionBar);
                    if (frameLayout != null) {
                        i = R.id.quoteDialogActionBarTitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.quoteDialogActionBarTitle);
                        if (textView2 != null) {
                            FrameLayout frameLayout2 = (FrameLayout) view;
                            i = R.id.quoteDialogLeftArrow;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.quoteDialogLeftArrow);
                            if (imageView != null) {
                                i = R.id.quoteDialogShareBtn;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.quoteDialogShareBtn);
                                if (imageView2 != null) {
                                    i = R.id.quoteRootView;
                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.quoteRootView);
                                    if (frameLayout3 != null) {
                                        i = R.id.quoteShareBtn;
                                        FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.quoteShareBtn);
                                        if (frameLayout4 != null) {
                                            i = R.id.quoteShareBtnText;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.quoteShareBtnText);
                                            if (textView3 != null) {
                                                i = R.id.quoteShareDesc;
                                                EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.quoteShareDesc);
                                                if (editText != null) {
                                                    i = R.id.quoteShareProgress;
                                                    LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.quoteShareProgress);
                                                    if (lProgressWheel != null) {
                                                        i = R.id.scrollView;
                                                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, R.id.scrollView);
                                                        if (scrollView != null) {
                                                            i = R.id.sendQuoteSwitchButton;
                                                            TGSwitchButton tGSwitchButton = (TGSwitchButton) ViewBindings.findChildViewById(view, R.id.sendQuoteSwitchButton);
                                                            if (tGSwitchButton != null) {
                                                                i = R.id.sendQuoteSwitchButtonPanel;
                                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.sendQuoteSwitchButtonPanel);
                                                                if (linearLayout != null) {
                                                                    return new DialogEpubShareBinding(frameLayout2, textView, viewFindChildViewById, viewFindChildViewById2, frameLayout, textView2, frameLayout2, imageView, imageView2, frameLayout3, frameLayout4, textView3, editText, lProgressWheel, scrollView, tGSwitchButton, linearLayout);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogEpubShareBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogEpubShareBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_epub_share, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
