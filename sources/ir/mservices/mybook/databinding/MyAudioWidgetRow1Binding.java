package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class MyAudioWidgetRow1Binding implements ViewBinding {

    @NonNull
    public final TextView empty;

    @NonNull
    public final LinearLayout playerWidget;

    @NonNull
    public final ImageView playerWidgetCover;

    @NonNull
    public final ProgressBar playerWidgetLoadingProgress;

    @NonNull
    public final ImageView playerWidgetNextButton;

    @NonNull
    public final ImageView playerWidgetPlayPauseButton;

    @NonNull
    public final ImageView playerWidgetPreviousButton;

    @NonNull
    public final ImageView playerWidgetSeekFurtherButton;

    @NonNull
    public final ImageView playerWidgetSeekLaterButton;

    @NonNull
    public final TextView playerWidgetSubtitleText;

    @NonNull
    public final LinearLayout playerWidgetTextContainer;

    @NonNull
    public final TextView playerWidgetTitleText;

    @NonNull
    private final LinearLayout rootView;

    private MyAudioWidgetRow1Binding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull ProgressBar progressBar, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5, @NonNull ImageView imageView6, @NonNull TextView textView2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.empty = textView;
        this.playerWidget = linearLayout2;
        this.playerWidgetCover = imageView;
        this.playerWidgetLoadingProgress = progressBar;
        this.playerWidgetNextButton = imageView2;
        this.playerWidgetPlayPauseButton = imageView3;
        this.playerWidgetPreviousButton = imageView4;
        this.playerWidgetSeekFurtherButton = imageView5;
        this.playerWidgetSeekLaterButton = imageView6;
        this.playerWidgetSubtitleText = textView2;
        this.playerWidgetTextContainer = linearLayout3;
        this.playerWidgetTitleText = textView3;
    }

    @NonNull
    public static MyAudioWidgetRow1Binding bind(@NonNull View view) {
        int i = R.id.empty;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.empty);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.playerWidgetCover;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.playerWidgetCover);
            if (imageView != null) {
                i = R.id.playerWidgetLoadingProgress;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R.id.playerWidgetLoadingProgress);
                if (progressBar != null) {
                    i = R.id.playerWidgetNextButton;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.playerWidgetNextButton);
                    if (imageView2 != null) {
                        i = R.id.playerWidgetPlayPauseButton;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.playerWidgetPlayPauseButton);
                        if (imageView3 != null) {
                            i = R.id.playerWidgetPreviousButton;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R.id.playerWidgetPreviousButton);
                            if (imageView4 != null) {
                                i = R.id.playerWidgetSeekFurtherButton;
                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R.id.playerWidgetSeekFurtherButton);
                                if (imageView5 != null) {
                                    i = R.id.playerWidgetSeekLaterButton;
                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, R.id.playerWidgetSeekLaterButton);
                                    if (imageView6 != null) {
                                        i = R.id.playerWidgetSubtitleText;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.playerWidgetSubtitleText);
                                        if (textView2 != null) {
                                            i = R.id.playerWidgetTextContainer;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.playerWidgetTextContainer);
                                            if (linearLayout2 != null) {
                                                i = R.id.playerWidgetTitleText;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.playerWidgetTitleText);
                                                if (textView3 != null) {
                                                    return new MyAudioWidgetRow1Binding(linearLayout, textView, linearLayout, imageView, progressBar, imageView2, imageView3, imageView4, imageView5, imageView6, textView2, linearLayout2, textView3);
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
    public static MyAudioWidgetRow1Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MyAudioWidgetRow1Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.my_audio_widget_row_1, viewGroup, false);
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
