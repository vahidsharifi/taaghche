package defpackage;

import android.graphics.Bitmap;
import ir.mservices.mybook.fragments.SendGiftFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class p73 extends n62 {
    public final /* synthetic */ SendGiftFragment d;

    public p73(SendGiftFragment sendGiftFragment) {
        this.d = sendGiftFragment;
    }

    @Override // defpackage.n62
    public final void b() {
        SendGiftFragment sendGiftFragment = this.d;
        sendGiftFragment.n = false;
        sendGiftFragment.o = false;
        sendGiftFragment.m = null;
        sendGiftFragment.g.setVisibility(0);
        this.d.giftImageView.setVisibility(8);
        this.d.u2();
    }

    @Override // defpackage.n62
    public final void c(Bitmap bitmap) {
        SendGiftFragment sendGiftFragment = this.d;
        sendGiftFragment.n = true;
        sendGiftFragment.o = true;
        sendGiftFragment.m = bitmap;
        sendGiftFragment.y2();
    }
}
