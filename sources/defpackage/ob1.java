package defpackage;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import ir.mservices.mybook.slider.Hilt_IntroSliderActivity;
import ir.mservices.mybook.slider.IntroSliderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ob1 implements OnContextAvailableListener {
    public final /* synthetic */ Hilt_IntroSliderActivity a;

    public ob1(Hilt_IntroSliderActivity hilt_IntroSliderActivity) {
        this.a = hilt_IntroSliderActivity;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable(Context context) {
        Hilt_IntroSliderActivity hilt_IntroSliderActivity = this.a;
        if (hilt_IntroSliderActivity.c) {
            return;
        }
        hilt_IntroSliderActivity.c = true;
        ((zj1) hilt_IntroSliderActivity.i()).g((IntroSliderActivity) hilt_IntroSliderActivity);
    }
}
