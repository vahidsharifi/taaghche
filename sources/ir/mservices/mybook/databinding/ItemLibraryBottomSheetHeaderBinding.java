package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryBottomSheetHeaderBinding implements ViewBinding {

    @NonNull
    public final LinearLayout libraryBottomSheetHeaderBookmarkBtn;

    @NonNull
    public final ImageView libraryBottomSheetHeaderBookmarkImg;

    @NonNull
    public final TextView libraryBottomSheetHeaderBookmarkTv;

    @NonNull
    public final LinearLayout libraryBottomSheetHeaderBtnPanel;

    @NonNull
    public final BookCoverImageView libraryBottomSheetHeaderCover;

    @NonNull
    public final TextView libraryBottomSheetHeaderDes;

    @NonNull
    public final TextView libraryBottomSheetHeaderFullVersionBtn;

    @NonNull
    public final TextView libraryBottomSheetHeaderTitle;

    @NonNull
    public final View libraryDivider;

    @NonNull
    private final LinearLayout rootView;

    private ItemLibraryBottomSheetHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull LinearLayout linearLayout3, @NonNull BookCoverImageView bookCoverImageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull View view) {
        this.rootView = linearLayout;
        this.libraryBottomSheetHeaderBookmarkBtn = linearLayout2;
        this.libraryBottomSheetHeaderBookmarkImg = imageView;
        this.libraryBottomSheetHeaderBookmarkTv = textView;
        this.libraryBottomSheetHeaderBtnPanel = linearLayout3;
        this.libraryBottomSheetHeaderCover = bookCoverImageView;
        this.libraryBottomSheetHeaderDes = textView2;
        this.libraryBottomSheetHeaderFullVersionBtn = textView3;
        this.libraryBottomSheetHeaderTitle = textView4;
        this.libraryDivider = view;
    }

    @NonNull
    public static ItemLibraryBottomSheetHeaderBinding bind(@NonNull View view) {
        int i = R.id.libraryBottomSheetHeaderBookmarkBtn;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderBookmarkBtn);
        if (linearLayout != null) {
            i = R.id.libraryBottomSheetHeaderBookmarkImg;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderBookmarkImg);
            if (imageView != null) {
                i = R.id.libraryBottomSheetHeaderBookmarkTv;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderBookmarkTv);
                if (textView != null) {
                    i = R.id.libraryBottomSheetHeaderBtnPanel;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderBtnPanel);
                    if (linearLayout2 != null) {
                        i = R.id.libraryBottomSheetHeaderCover;
                        BookCoverImageView bookCoverImageView = (BookCoverImageView) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderCover);
                        if (bookCoverImageView != null) {
                            i = R.id.libraryBottomSheetHeaderDes;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderDes);
                            if (textView2 != null) {
                                i = R.id.libraryBottomSheetHeaderFullVersionBtn;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderFullVersionBtn);
                                if (textView3 != null) {
                                    i = R.id.libraryBottomSheetHeaderTitle;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.libraryBottomSheetHeaderTitle);
                                    if (textView4 != null) {
                                        i = R.id.libraryDivider;
                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.libraryDivider);
                                        if (viewFindChildViewById != null) {
                                            return new ItemLibraryBottomSheetHeaderBinding((LinearLayout) view, linearLayout, imageView, textView, linearLayout2, bookCoverImageView, textView2, textView3, textView4, viewFindChildViewById);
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
    public static ItemLibraryBottomSheetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryBottomSheetHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_bottom_sheet_header, viewGroup, false);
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
