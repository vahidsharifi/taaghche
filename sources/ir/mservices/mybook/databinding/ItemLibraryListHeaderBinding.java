package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.SwitchButton;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryListHeaderBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView icRemoveAll;

    @NonNull
    public final AppCompatImageView libIcSort;

    @NonNull
    public final LinearLayout libraryListHeaderDeletePanel;

    @NonNull
    public final LinearLayout libraryListHeaderFilterPanel;

    @NonNull
    public final SwitchButton libraryListHeaderFilterSwitch;

    @NonNull
    public final TextView libraryListHeaderFilterTxt;

    @NonNull
    public final LinearLayout libraryListHeaderSortPanel;

    @NonNull
    public final TextView libraryListHeaderSortTxt;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView txtRemoveAll;

    @NonNull
    public final View vHeaderBottomSeparator;

    private ItemLibraryListHeaderBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull SwitchButton switchButton, @NonNull TextView textView, @NonNull LinearLayout linearLayout3, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view) {
        this.rootView = constraintLayout;
        this.icRemoveAll = appCompatImageView;
        this.libIcSort = appCompatImageView2;
        this.libraryListHeaderDeletePanel = linearLayout;
        this.libraryListHeaderFilterPanel = linearLayout2;
        this.libraryListHeaderFilterSwitch = switchButton;
        this.libraryListHeaderFilterTxt = textView;
        this.libraryListHeaderSortPanel = linearLayout3;
        this.libraryListHeaderSortTxt = textView2;
        this.txtRemoveAll = textView3;
        this.vHeaderBottomSeparator = view;
    }

    @NonNull
    public static ItemLibraryListHeaderBinding bind(@NonNull View view) {
        int i = R.id.icRemoveAll;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.icRemoveAll);
        if (appCompatImageView != null) {
            i = R.id.libIcSort;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, R.id.libIcSort);
            if (appCompatImageView2 != null) {
                i = R.id.libraryListHeaderDeletePanel;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.libraryListHeaderDeletePanel);
                if (linearLayout != null) {
                    i = R.id.libraryListHeaderFilterPanel;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.libraryListHeaderFilterPanel);
                    if (linearLayout2 != null) {
                        i = R.id.libraryListHeaderFilterSwitch;
                        SwitchButton switchButton = (SwitchButton) ViewBindings.findChildViewById(view, R.id.libraryListHeaderFilterSwitch);
                        if (switchButton != null) {
                            i = R.id.libraryListHeaderFilterTxt;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.libraryListHeaderFilterTxt);
                            if (textView != null) {
                                i = R.id.libraryListHeaderSortPanel;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.libraryListHeaderSortPanel);
                                if (linearLayout3 != null) {
                                    i = R.id.libraryListHeaderSortTxt;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.libraryListHeaderSortTxt);
                                    if (textView2 != null) {
                                        i = R.id.txtRemoveAll;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.txtRemoveAll);
                                        if (textView3 != null) {
                                            i = R.id.vHeaderBottomSeparator;
                                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.vHeaderBottomSeparator);
                                            if (viewFindChildViewById != null) {
                                                return new ItemLibraryListHeaderBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, linearLayout, linearLayout2, switchButton, textView, linearLayout3, textView2, textView3, viewFindChildViewById);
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
    public static ItemLibraryListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryListHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_list_header, viewGroup, false);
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
