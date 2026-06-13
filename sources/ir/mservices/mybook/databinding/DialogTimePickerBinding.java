package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogTimePickerBinding implements ViewBinding {

    @NonNull
    public final TextView endOfChapter;

    @NonNull
    public final FrameLayout mainLayout;

    @NonNull
    public final TextView min15;

    @NonNull
    public final TextView min30;

    @NonNull
    public final TextView min45;

    @NonNull
    public final TextView min60;

    @NonNull
    public final TextView min90;

    @NonNull
    private final FrameLayout rootView;

    private DialogTimePickerBinding(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.rootView = frameLayout;
        this.endOfChapter = textView;
        this.mainLayout = frameLayout2;
        this.min15 = textView2;
        this.min30 = textView3;
        this.min45 = textView4;
        this.min60 = textView5;
        this.min90 = textView6;
    }

    @NonNull
    public static DialogTimePickerBinding bind(@NonNull View view) {
        int i = R.id.end_of_chapter;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.end_of_chapter);
        if (textView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = R.id.min_15;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.min_15);
            if (textView2 != null) {
                i = R.id.min_30;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.min_30);
                if (textView3 != null) {
                    i = R.id.min_45;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.min_45);
                    if (textView4 != null) {
                        i = R.id.min_60;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.min_60);
                        if (textView5 != null) {
                            i = R.id.min_90;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R.id.min_90);
                            if (textView6 != null) {
                                return new DialogTimePickerBinding(frameLayout, textView, frameLayout, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogTimePickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogTimePickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_time_picker, viewGroup, false);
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
