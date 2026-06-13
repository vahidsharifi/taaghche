package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemBookMarkBinding implements ViewBinding {

    @NonNull
    public final TextView itemBookMarkDate;

    @NonNull
    public final ImageView itemBookMarkIcon;

    @NonNull
    public final TextView itemBookMarkNote;

    @NonNull
    public final TextView itemBookMarkPageNum;

    @NonNull
    private final RelativeLayout rootView;

    private ItemBookMarkBinding(@NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = relativeLayout;
        this.itemBookMarkDate = textView;
        this.itemBookMarkIcon = imageView;
        this.itemBookMarkNote = textView2;
        this.itemBookMarkPageNum = textView3;
    }

    @NonNull
    public static ItemBookMarkBinding bind(@NonNull View view) {
        int i = R.id.itemBookMarkDate;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.itemBookMarkDate);
        if (textView != null) {
            i = R.id.itemBookMarkIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.itemBookMarkIcon);
            if (imageView != null) {
                i = R.id.itemBookMarkNote;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.itemBookMarkNote);
                if (textView2 != null) {
                    i = R.id.itemBookMarkPageNum;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.itemBookMarkPageNum);
                    if (textView3 != null) {
                        return new ItemBookMarkBinding((RelativeLayout) view, textView, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBookMarkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBookMarkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_book_mark, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
