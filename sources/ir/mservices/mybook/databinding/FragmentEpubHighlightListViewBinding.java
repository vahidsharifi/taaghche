package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentEpubHighlightListViewBinding implements ViewBinding {

    @NonNull
    public final ListView listView;

    @NonNull
    public final TextView noteNotExist;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentEpubHighlightListViewBinding(@NonNull RelativeLayout relativeLayout, @NonNull ListView listView, @NonNull TextView textView) {
        this.rootView = relativeLayout;
        this.listView = listView;
        this.noteNotExist = textView;
    }

    @NonNull
    public static FragmentEpubHighlightListViewBinding bind(@NonNull View view) {
        int i = R.id.listView;
        ListView listView = (ListView) ViewBindings.findChildViewById(view, R.id.listView);
        if (listView != null) {
            i = R.id.note_not_exist;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.note_not_exist);
            if (textView != null) {
                return new FragmentEpubHighlightListViewBinding((RelativeLayout) view, listView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentEpubHighlightListViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentEpubHighlightListViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_epub_highlight_list_view, viewGroup, false);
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
