package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
public final class FragmentEpubTocBinding implements ViewBinding {

    @NonNull
    public final ImageView epubTocBack;

    @NonNull
    public final ViewPager epubTocList;

    @NonNull
    public final TextView epubTocTitle;

    @NonNull
    public final FrameLayout epubTocTopPanel;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final PagerSlidingTabStrip swipeListPagerIndicator;

    private FragmentEpubTocBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ViewPager viewPager, @NonNull TextView textView, @NonNull FrameLayout frameLayout, @NonNull PagerSlidingTabStrip pagerSlidingTabStrip) {
        this.rootView = linearLayout;
        this.epubTocBack = imageView;
        this.epubTocList = viewPager;
        this.epubTocTitle = textView;
        this.epubTocTopPanel = frameLayout;
        this.swipeListPagerIndicator = pagerSlidingTabStrip;
    }

    @NonNull
    public static FragmentEpubTocBinding bind(@NonNull View view) {
        int i = R.id.epubTocBack;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.epubTocBack);
        if (imageView != null) {
            i = R.id.epubTocList;
            ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, R.id.epubTocList);
            if (viewPager != null) {
                i = R.id.epubTocTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.epubTocTitle);
                if (textView != null) {
                    i = R.id.epubTocTopPanel;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.epubTocTopPanel);
                    if (frameLayout != null) {
                        i = R.id.swipe_list_pager_indicator;
                        PagerSlidingTabStrip pagerSlidingTabStrip = (PagerSlidingTabStrip) ViewBindings.findChildViewById(view, R.id.swipe_list_pager_indicator);
                        if (pagerSlidingTabStrip != null) {
                            return new FragmentEpubTocBinding((LinearLayout) view, imageView, viewPager, textView, frameLayout, pagerSlidingTabStrip);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentEpubTocBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentEpubTocBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_epub_toc, viewGroup, false);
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
