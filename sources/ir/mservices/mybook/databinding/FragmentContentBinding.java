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
import androidx.viewpager.widget.ViewPager;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.PagerSlidingTabStrip;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentContentBinding implements ViewBinding {

    @NonNull
    public final FrameLayout contentFragmentBack;

    @NonNull
    public final TextView contentFragmentTitle;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ViewPager swipeListPager;

    @NonNull
    public final PagerSlidingTabStrip swipeListPagerIndicator;

    private FragmentContentBinding(@NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull ViewPager viewPager, @NonNull PagerSlidingTabStrip pagerSlidingTabStrip) {
        this.rootView = linearLayout;
        this.contentFragmentBack = frameLayout;
        this.contentFragmentTitle = textView;
        this.swipeListPager = viewPager;
        this.swipeListPagerIndicator = pagerSlidingTabStrip;
    }

    @NonNull
    public static FragmentContentBinding bind(@NonNull View view) {
        int i = R.id.contentFragmentBack;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.contentFragmentBack);
        if (frameLayout != null) {
            i = R.id.contentFragmentTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.contentFragmentTitle);
            if (textView != null) {
                i = R.id.swipe_list_pager;
                ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, R.id.swipe_list_pager);
                if (viewPager != null) {
                    i = R.id.swipe_list_pager_indicator;
                    PagerSlidingTabStrip pagerSlidingTabStrip = (PagerSlidingTabStrip) ViewBindings.findChildViewById(view, R.id.swipe_list_pager_indicator);
                    if (pagerSlidingTabStrip != null) {
                        return new FragmentContentBinding((LinearLayout) view, frameLayout, textView, viewPager, pagerSlidingTabStrip);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
