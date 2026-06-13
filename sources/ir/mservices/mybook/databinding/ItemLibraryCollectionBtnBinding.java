package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.ConstraintLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.SwitchButton;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryCollectionBtnBinding implements ViewBinding {

    @NonNull
    public final ImageView arrow;

    @NonNull
    public final View dividerLibCat;

    @NonNull
    public final ImageView libCatIcon;

    @NonNull
    public final AppCompatImageView libIcSort;

    @NonNull
    public final LinearLayout libraryCategoryPanel;

    @NonNull
    public final ConstraintLayout libraryListHeaderFilterPanel;

    @NonNull
    public final SwitchButton libraryListHeaderShowReadSwitch;

    @NonNull
    public final TextView libraryListHeaderShowReadTxt;

    @NonNull
    public final ConstraintLayout libraryListHeaderSortPanel;

    @NonNull
    public final TextView libraryListHeaderSortTxt;

    @NonNull
    public final LinearLayout loading;

    @NonNull
    public final LinearLayout rootLibItemCollection;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView txtLibCat;

    private ItemLibraryCollectionBtnBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull View view, @NonNull ImageView imageView2, @NonNull AppCompatImageView appCompatImageView, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull SwitchButton switchButton, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.arrow = imageView;
        this.dividerLibCat = view;
        this.libCatIcon = imageView2;
        this.libIcSort = appCompatImageView;
        this.libraryCategoryPanel = linearLayout2;
        this.libraryListHeaderFilterPanel = constraintLayout;
        this.libraryListHeaderShowReadSwitch = switchButton;
        this.libraryListHeaderShowReadTxt = textView;
        this.libraryListHeaderSortPanel = constraintLayout2;
        this.libraryListHeaderSortTxt = textView2;
        this.loading = linearLayout3;
        this.rootLibItemCollection = linearLayout4;
        this.txtLibCat = textView3;
    }

    @NonNull
    public static ItemLibraryCollectionBtnBinding bind(@NonNull View view) {
        int i = R.id.arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.arrow);
        if (imageView != null) {
            i = R.id.dividerLibCat;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.dividerLibCat);
            if (viewFindChildViewById != null) {
                i = R.id.libCatIcon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.libCatIcon);
                if (imageView2 != null) {
                    i = R.id.libIcSort;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.libIcSort);
                    if (appCompatImageView != null) {
                        i = R.id.libraryCategoryPanel;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.libraryCategoryPanel);
                        if (linearLayout != null) {
                            i = R.id.libraryListHeaderFilterPanel;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.libraryListHeaderFilterPanel);
                            if (constraintLayout != null) {
                                i = R.id.libraryListHeaderShowReadSwitch;
                                SwitchButton switchButton = (SwitchButton) ViewBindings.findChildViewById(view, R.id.libraryListHeaderShowReadSwitch);
                                if (switchButton != null) {
                                    i = R.id.libraryListHeaderShowReadTxt;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.libraryListHeaderShowReadTxt);
                                    if (textView != null) {
                                        i = R.id.libraryListHeaderSortPanel;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, R.id.libraryListHeaderSortPanel);
                                        if (constraintLayout2 != null) {
                                            i = R.id.libraryListHeaderSortTxt;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.libraryListHeaderSortTxt);
                                            if (textView2 != null) {
                                                i = R.id.loading;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.loading);
                                                if (linearLayout2 != null) {
                                                    LinearLayout linearLayout3 = (LinearLayout) view;
                                                    i = R.id.txtLibCat;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.txtLibCat);
                                                    if (textView3 != null) {
                                                        return new ItemLibraryCollectionBtnBinding(linearLayout3, imageView, viewFindChildViewById, imageView2, appCompatImageView, linearLayout, constraintLayout, switchButton, textView, constraintLayout2, textView2, linearLayout2, linearLayout3, textView3);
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
    public static ItemLibraryCollectionBtnBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryCollectionBtnBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_collection_btn, viewGroup, false);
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
