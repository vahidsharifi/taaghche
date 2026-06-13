package defpackage;

import android.view.View;
import com.soundcloud.android.crop.CropImageActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class yb0 implements View.OnClickListener {
    public final /* synthetic */ CropImageActivity a;

    public yb0(CropImageActivity cropImageActivity) {
        this.a = cropImageActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.setResult(0);
        this.a.finish();
    }
}
