package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemLibraryReadingStatusBinding implements ViewBinding {

    @NonNull
    public final TextView headerContentTitle;

    @NonNull
    public final RecyclerView rcvLayout;

    @NonNull
    private final LinearLayout rootView;

    private ItemLibraryReadingStatusBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.headerContentTitle = textView;
        this.rcvLayout = recyclerView;
    }

    @NonNull
    public static ItemLibraryReadingStatusBinding bind(@NonNull View view) {
        int i = R.id.headerContentTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.headerContentTitle);
        if (textView != null) {
            i = R.id.rcvLayout;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.rcvLayout);
            if (recyclerView != null) {
                return new ItemLibraryReadingStatusBinding((LinearLayout) view, textView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemLibraryReadingStatusBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemLibraryReadingStatusBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_library_reading_status, viewGroup, false);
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
