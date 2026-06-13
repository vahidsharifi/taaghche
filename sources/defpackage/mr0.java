package defpackage;

import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class mr0 implements Animation.AnimationListener {
    public final /* synthetic */ EpubNoteDialogFragment a;

    public mr0(EpubNoteDialogFragment epubNoteDialogFragment) {
        this.a = epubNoteDialogFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.txtNote.setEnabled(true);
        this.a.txtNote.requestFocus();
        ((InputMethodManager) this.a.getActivity().getSystemService("input_method")).showSoftInput(this.a.txtNote, 0);
        this.a.s = true;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.a.r = true;
    }
}
