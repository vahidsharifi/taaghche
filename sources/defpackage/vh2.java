package defpackage;

import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.purchase.AudioButtonView;

/* JADX INFO: loaded from: classes3.dex */
public final class vh2 extends pf {
    @Override // defpackage.pf
    public final void c(ViewBinding viewBinding, FragmentActivity fragmentActivity, boolean z) {
        super.c(viewBinding, fragmentActivity, z);
        if (Build.VERSION.SDK_INT >= 21) {
            View root = b().getRoot();
            AppCompatImageView appCompatImageView = (AppCompatImageView) root.findViewById(R.id.imgDrivingMode);
            if (appCompatImageView != null) {
                appCompatImageView.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) root.findViewById(R.id.imgIndex);
            if (appCompatImageView2 != null) {
                appCompatImageView2.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView3 = (AppCompatImageView) root.findViewById(R.id.imgPlaybackSpeed);
            if (appCompatImageView3 != null) {
                appCompatImageView3.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView4 = (AppCompatImageView) root.findViewById(R.id.imgAutoTurnOff);
            if (appCompatImageView4 != null) {
                appCompatImageView4.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView5 = (AppCompatImageView) root.findViewById(R.id.imgNext15Secs);
            if (appCompatImageView5 != null) {
                appCompatImageView5.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView6 = (AppCompatImageView) root.findViewById(R.id.imgPrev15Secs);
            if (appCompatImageView6 != null) {
                appCompatImageView6.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView7 = (AppCompatImageView) root.findViewById(R.id.imgArrowDown);
            if (appCompatImageView7 != null) {
                appCompatImageView7.setBackground(a().Z1(root.getContext()));
            }
            AppCompatImageView appCompatImageView8 = (AppCompatImageView) root.findViewById(R.id.imgToolbarMore);
            if (appCompatImageView8 != null) {
                appCompatImageView8.setBackground(a().Z1(root.getContext()));
            }
            if (this.e) {
                AudioButtonView audioButtonView = (AudioButtonView) root.findViewById(R.id.btnControlBuyFullVersion);
                if (audioButtonView != null) {
                    audioButtonView.setBackground(a().P(root.getContext()));
                }
            } else {
                AppCompatImageView appCompatImageView9 = (AppCompatImageView) root.findViewById(R.id.imgDownloadFile);
                if (appCompatImageView9 != null) {
                    appCompatImageView9.setBackground(a().Z1(root.getContext()));
                }
            }
        }
        View root2 = b().getRoot();
        ((LProgressWheel) root2.findViewById(R.id.prgControllerLoading)).setBarColor(a().H1(root2.getContext()));
        int iH1 = a().H1(root2.getContext());
        ImageView[] imageViewArr = {(AppCompatImageView) root2.findViewById(R.id.imgToolbarMore), (AppCompatImageView) root2.findViewById(R.id.imgArrowDown), (AppCompatImageView) root2.findViewById(R.id.imgPlayPause), (AppCompatImageView) root2.findViewById(R.id.imgNext15Secs), (AppCompatImageView) root2.findViewById(R.id.imgPrev15Secs)};
        int i = 0;
        for (int i2 = 5; i < i2; i2 = 5) {
            ImageView imageView = imageViewArr[i];
            if (imageView != null) {
                imageView.setColorFilter(iH1);
            }
            i++;
        }
        int iO1 = a().o1(root2.getContext());
        ImageView[] imageViewArr2 = {(AppCompatImageView) root2.findViewById(R.id.imgDrivingMode), (AppCompatImageView) root2.findViewById(R.id.imgIndex), (AppCompatImageView) root2.findViewById(R.id.imgPlaybackSpeed), (AppCompatImageView) root2.findViewById(R.id.imgAutoTurnOff)};
        for (int i3 = 0; i3 < 4; i3++) {
            ImageView imageView2 = imageViewArr2[i3];
            if (imageView2 != null) {
                imageView2.setColorFilter(iO1);
            }
        }
        if (!this.e) {
            int iO12 = a().o1(root2.getContext());
            ImageView[] imageViewArr3 = {(AppCompatImageView) root2.findViewById(R.id.imgDownloadFile)};
            for (int i4 = 0; i4 < 1; i4++) {
                ImageView imageView3 = imageViewArr3[i4];
                if (imageView3 != null) {
                    imageView3.setColorFilter(iO12);
                }
            }
        }
        View root3 = b().getRoot();
        int iH12 = a().H1(root3.getContext());
        for (TextView textView : new TextView[]{(AppCompatTextView) root3.findViewById(R.id.txtToolbarTitle), (AppCompatTextView) root3.findViewById(R.id.txtSectionTitle), (AppCompatTextView) root3.findViewById(R.id.txtAutoTurnOff), (AppCompatTextView) root3.findViewById(R.id.txtPlaybackSpeed)}) {
            if (textView != null) {
                textView.setTextColor(iH12);
            }
        }
        int iO13 = a().o1(root3.getContext());
        for (TextView textView2 : new TextView[]{(AppCompatTextView) root3.findViewById(R.id.txtTrackIndex), (AppCompatTextView) root3.findViewById(R.id.txtTrackListSize), (AppCompatTextView) root3.findViewById(R.id.txtPartsSlash)}) {
            if (textView2 != null) {
                textView2.setTextColor(iO13);
            }
        }
        int iO14 = a().o1(root3.getContext());
        for (TextView textView3 : new TextView[]{(AppCompatTextView) root3.findViewById(R.id.txtDrivingMode), (AppCompatTextView) root3.findViewById(R.id.txtIndex), (AppCompatTextView) root3.findViewById(R.id.txtSeekbarCurrentTime), (AppCompatTextView) root3.findViewById(R.id.txtSeekbarDurationTime), (AppCompatTextView) root3.findViewById(R.id.txtSeekbarRemainingTimeText), (AppCompatTextView) root3.findViewById(R.id.txtSeekbarRemainingTime), (AppCompatTextView) root3.findViewById(R.id.txtSeekbarRemainingTimeSpeed)}) {
            if (textView3 != null) {
                textView3.setTextColor(iO14);
            }
        }
        if (!this.e) {
            int iO15 = a().o1(root3.getContext());
            for (TextView textView4 : new TextView[]{(AppCompatTextView) root3.findViewById(R.id.txtDownloadFile)}) {
                if (textView4 != null) {
                    textView4.setTextColor(iO15);
                }
            }
        }
        View root4 = b().getRoot();
        root4.findViewById(R.id.toolbarLayout).setBackgroundColor(a().w1(root4.getContext()));
        ((ConstraintLayout) root4.findViewById(R.id.layoutPlayerControlContainer)).setBackgroundColor(a().w1(root4.getContext()));
    }
}
