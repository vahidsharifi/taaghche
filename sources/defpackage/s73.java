package defpackage;

import android.view.animation.Animation;
import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.epub.ui.SendQuoteFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class s73 implements Animation.AnimationListener {
    public final /* synthetic */ SendQuoteFragment a;

    public s73(SendQuoteFragment sendQuoteFragment) {
        this.a = sendQuoteFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.sendButton.setVisibility(8);
        Toast.makeText(this.a.getContext(), this.a.getResources().getString(R.string.send_quote_successfully_done), 1).show();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
