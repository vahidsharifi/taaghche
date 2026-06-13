package defpackage;

import android.content.Context;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class uj0 extends ch0 {
    @Override // defpackage.ch0
    public final void c(Context context) {
        kb.f(context, "context");
        this.c.setText(context.getString(R.string.here_is_reading_desk));
        this.d.setText(context.getString(R.string.no_books_in_desk_go_to_library));
    }
}
