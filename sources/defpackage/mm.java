package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.load.engine.GlideException;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class mm implements nw2<Drawable> {
    public final /* synthetic */ BookCoverImageView a;

    public mm(BookCoverImageView bookCoverImageView) {
        this.a = bookCoverImageView;
    }

    @Override // defpackage.nw2
    public final void b(Object obj) {
        BookCoverImageView bookCoverImageView = this.a;
        bookCoverImageView.d0.setBackground(ContextCompat.getDrawable(bookCoverImageView.U, R.drawable.bg_play_bottom_icon));
        this.a.d0.setVisibility(0);
    }

    /* JADX WARN: Incorrect return type in method signature: (Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lmj3<Landroid/graphics/drawable/Drawable;>;Z)Z */
    @Override // defpackage.nw2
    public final void c(@Nullable GlideException glideException) {
    }
}
