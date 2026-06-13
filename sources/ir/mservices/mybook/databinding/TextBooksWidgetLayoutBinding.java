package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class TextBooksWidgetLayoutBinding implements ViewBinding {

    @NonNull
    public final TextView emptyView;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final GridView stackView;

    private TextBooksWidgetLayoutBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull GridView gridView) {
        this.rootView = frameLayout;
        this.emptyView = textView;
        this.stackView = gridView;
    }

    @NonNull
    public static TextBooksWidgetLayoutBinding bind(@NonNull View view) {
        int i = R.id.empty_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.empty_view);
        if (textView != null) {
            i = R.id.stack_view;
            GridView gridView = (GridView) ViewBindings.findChildViewById(view, R.id.stack_view);
            if (gridView != null) {
                return new TextBooksWidgetLayoutBinding((FrameLayout) view, textView, gridView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static TextBooksWidgetLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TextBooksWidgetLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.text_books_widget_layout, viewGroup, false);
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
