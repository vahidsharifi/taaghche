package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogChooseDeviceBinding implements ViewBinding {

    @NonNull
    public final ListView list;

    @NonNull
    public final FrameLayout mainLayout;

    @NonNull
    private final FrameLayout rootView;

    private DialogChooseDeviceBinding(@NonNull FrameLayout frameLayout, @NonNull ListView listView, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.list = listView;
        this.mainLayout = frameLayout2;
    }

    @NonNull
    public static DialogChooseDeviceBinding bind(@NonNull View view) {
        ListView listView = (ListView) ViewBindings.findChildViewById(view, R.id.list);
        if (listView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.list)));
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new DialogChooseDeviceBinding(frameLayout, listView, frameLayout);
    }

    @NonNull
    public static DialogChooseDeviceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogChooseDeviceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_choose_device, viewGroup, false);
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
