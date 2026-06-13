package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentSharedTextBinding implements ViewBinding {

    @NonNull
    public final MaterialButton btnShare;

    @NonNull
    public final ConstraintLayout clLayout;

    @NonNull
    public final ConstraintLayout clQuoteRoot;

    @NonNull
    public final ImageView ivBack;

    @NonNull
    public final ImageView ivBackground;

    @NonNull
    public final ImageView ivCardRoot;

    @NonNull
    public final ImageView ivQuoteCardPreview;

    @NonNull
    public final ImageView ivQuoteRoot;

    @NonNull
    public final ImageView ivTaaghcheRoot;

    @NonNull
    public final ImageView ivToggleExpand;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvColors;

    @NonNull
    public final Toolbar toolbar;

    @NonNull
    public final TextView tvAuthor;

    @NonNull
    public final TextView tvBookName;

    @NonNull
    public final TextView tvChoseColor;

    @NonNull
    public final TextView tvDivider;

    @NonNull
    public final ir.mservices.presentation.TextView tvPageTitle;

    @NonNull
    public final TextView tvPublisher;

    @NonNull
    public final TextView tvSelectedCharactersRoot;

    @NonNull
    public final View viewRoot;

    private FragmentSharedTextBinding(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialButton materialButton, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull ImageView imageView6, @NonNull ImageView imageView7, @NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull Toolbar toolbar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ir.mservices.presentation.TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull View view) {
        this.rootView = constraintLayout;
        this.btnShare = materialButton;
        this.clLayout = constraintLayout2;
        this.clQuoteRoot = constraintLayout3;
        this.ivBack = imageView;
        this.ivBackground = imageView2;
        this.ivCardRoot = imageView3;
        this.ivQuoteCardPreview = imageView4;
        this.ivQuoteRoot = imageView5;
        this.ivTaaghcheRoot = imageView6;
        this.ivToggleExpand = imageView7;
        this.linearLayout = linearLayout;
        this.rvColors = recyclerView;
        this.toolbar = toolbar;
        this.tvAuthor = textView;
        this.tvBookName = textView2;
        this.tvChoseColor = textView3;
        this.tvDivider = textView4;
        this.tvPageTitle = textView5;
        this.tvPublisher = textView6;
        this.tvSelectedCharactersRoot = textView7;
        this.viewRoot = view;
    }

    @NonNull
    public static FragmentSharedTextBinding bind(@NonNull View view) {
        int i = R.id.btnShare;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view, R.id.btnShare);
        if (materialButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.clQuoteRoot;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.clQuoteRoot);
            if (constraintLayout2 != null) {
                i = R.id.ivBack;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.ivBack);
                if (imageView != null) {
                    i = R.id.ivBackground;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivBackground);
                    if (imageView2 != null) {
                        i = R.id.ivCardRoot;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivCardRoot);
                        if (imageView3 != null) {
                            i = R.id.ivQuoteCardPreview;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivQuoteCardPreview);
                            if (imageView4 != null) {
                                i = R.id.ivQuoteRoot;
                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivQuoteRoot);
                                if (imageView5 != null) {
                                    i = R.id.ivTaaghcheRoot;
                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivTaaghcheRoot);
                                    if (imageView6 != null) {
                                        i = R.id.ivToggleExpand;
                                        ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, R.id.ivToggleExpand);
                                        if (imageView7 != null) {
                                            i = R.id.linearLayout;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.linearLayout);
                                            if (linearLayout != null) {
                                                i = R.id.rvColors;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.rvColors);
                                                if (recyclerView != null) {
                                                    i = R.id.toolbar;
                                                    Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, R.id.toolbar);
                                                    if (toolbar != null) {
                                                        i = R.id.tvAuthor;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvAuthor);
                                                        if (textView != null) {
                                                            i = R.id.tvBookName;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tvBookName);
                                                            if (textView2 != null) {
                                                                i = R.id.tvChoseColor;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tvChoseColor);
                                                                if (textView3 != null) {
                                                                    i = R.id.tvDivider;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.tvDivider);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tvPageTitle;
                                                                        ir.mservices.presentation.TextView textView5 = (ir.mservices.presentation.TextView) ViewBindings.findChildViewById(view, R.id.tvPageTitle);
                                                                        if (textView5 != null) {
                                                                            i = R.id.tvPublisher;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R.id.tvPublisher);
                                                                            if (textView6 != null) {
                                                                                i = R.id.tvSelectedCharactersRoot;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R.id.tvSelectedCharactersRoot);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.viewRoot;
                                                                                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewRoot);
                                                                                    if (viewFindChildViewById != null) {
                                                                                        return new FragmentSharedTextBinding(constraintLayout, materialButton, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, linearLayout, recyclerView, toolbar, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewFindChildViewById);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentSharedTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentSharedTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_shared_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
