package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import ir.mservices.mybook.fragments.VideoViewFragment;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zc2 extends OrientationEventListener {
    public volatile int a;
    public int b;
    public Context c;
    public ReentrantLock d;

    public zc2(Context context) {
        super(context);
        this.a = 0;
        this.b = -1;
        this.d = new ReentrantLock(true);
        this.c = context;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        int i2 = (i >= 330 || i < 30) ? 0 : (i < 60 || i >= 120) ? (i < 150 || i >= 210) ? (i < 240 || i >= 300) ? -1 : 3 : 2 : 1;
        if (this.b == i2 || i == -1) {
            return;
        }
        this.b = i2;
        if (i2 != -1) {
            if (this.a == 0) {
                this.d.lock();
                Context context = this.c;
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Configuration configuration = context.getResources().getConfiguration();
                int rotation = windowManager.getDefaultDisplay().getRotation();
                boolean z = configuration.orientation == 2;
                boolean z2 = rotation == 0 || rotation == 2;
                this.a = (!(z2 && z) && (z2 || z)) ? 1 : 2;
                this.d.unlock();
            }
            int i3 = this.a;
            int i4 = i3 == 2 ? 1 : 2;
            if (i2 != 0 && i2 != 2) {
                i3 = i4;
            }
            VideoViewFragment.a aVar = (VideoViewFragment.a) this;
            if (i3 == 2) {
                VideoViewFragment videoViewFragment = VideoViewFragment.this;
                int i5 = VideoViewFragment.m;
                videoViewFragment.a.setRequestedOrientation(6);
            } else if (i3 == 1) {
                VideoViewFragment videoViewFragment2 = VideoViewFragment.this;
                int i6 = VideoViewFragment.m;
                videoViewFragment2.a.setRequestedOrientation(7);
            }
        }
    }
}
