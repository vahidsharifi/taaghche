package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.StickyScrollView;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentAboutUsBinding implements ViewBinding {

    @NonNull
    public final LinearLayout AboutUsPopularQuestions;

    @NonNull
    public final FrameLayout btnCheckForUpdate;

    @NonNull
    public final LProgressWheel btnUpdateProgress;

    @NonNull
    public final TextView btnUpdateText;

    @NonNull
    public final View divider;

    @NonNull
    public final LinearLayout root;

    @NonNull
    private final StickyScrollView rootView;

    @NonNull
    public final TextView txtVersion;

    private FragmentAboutUsBinding(@NonNull StickyScrollView stickyScrollView, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull LProgressWheel lProgressWheel, @NonNull TextView textView, @NonNull View view, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.rootView = stickyScrollView;
        this.AboutUsPopularQuestions = linearLayout;
        this.btnCheckForUpdate = frameLayout;
        this.btnUpdateProgress = lProgressWheel;
        this.btnUpdateText = textView;
        this.divider = view;
        this.root = linearLayout2;
        this.txtVersion = textView2;
    }

    @NonNull
    public static FragmentAboutUsBinding bind(@NonNull View view) {
        int i = R.id.AboutUsPopularQuestions;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.AboutUsPopularQuestions);
        if (linearLayout != null) {
            i = R.id.btnCheckForUpdate;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.btnCheckForUpdate);
            if (frameLayout != null) {
                i = R.id.btnUpdateProgress;
                LProgressWheel lProgressWheel = (LProgressWheel) ViewBindings.findChildViewById(view, R.id.btnUpdateProgress);
                if (lProgressWheel != null) {
                    i = R.id.btnUpdateText;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.btnUpdateText);
                    if (textView != null) {
                        i = R.id.divider;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.divider);
                        if (viewFindChildViewById != null) {
                            i = R.id.root;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.root);
                            if (linearLayout2 != null) {
                                i = R.id.txtVersion;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.txtVersion);
                                if (textView2 != null) {
                                    return new FragmentAboutUsBinding((StickyScrollView) view, linearLayout, frameLayout, lProgressWheel, textView, viewFindChildViewById, linearLayout2, textView2);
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
    public static FragmentAboutUsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAboutUsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_about_us, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public StickyScrollView getRoot() {
        return this.rootView;
    }
}
