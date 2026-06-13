package com.soundcloud.android.crop;

import com.soundcloud.android.crop.CropImageActivity.a;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {
    public final /* synthetic */ CropImageActivity a;

    public class a implements Runnable {
        public final /* synthetic */ CountDownLatch a;

        public a(CountDownLatch countDownLatch) {
            this.a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (c.this.a.m.getScale() == 1.0f) {
                c.this.a.m.a();
            }
            this.a.countDown();
        }
    }

    public c(CropImageActivity cropImageActivity) {
        this.a = cropImageActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a.b.post(new a(countDownLatch));
        try {
            countDownLatch.await();
            CropImageActivity cropImageActivity = this.a;
            cropImageActivity.b.post(new e(cropImageActivity.new a()));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
