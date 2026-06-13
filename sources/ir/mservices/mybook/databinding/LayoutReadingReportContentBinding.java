package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutReadingReportContentBinding implements ViewBinding {

    @NonNull
    private final LinearLayoutCompat rootView;

    private LayoutReadingReportContentBinding(@NonNull LinearLayoutCompat linearLayoutCompat) {
        this.rootView = linearLayoutCompat;
    }

    @NonNull
    public static LayoutReadingReportContentBinding bind(@NonNull View view) {
        if (view != null) {
            return new LayoutReadingReportContentBinding((LinearLayoutCompat) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static LayoutReadingReportContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutReadingReportContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_reading_report_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
