package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class wx extends ch0 {
    @Override // defpackage.ch0
    public final void c(Context context) {
        this.c.setText(context.getString(R.string.empty_library_category_book));
        String string = context.getString(R.string.refer_library_category_part1);
        String string2 = context.getString(R.string.refer_library_category_part2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ze.d(string, "   ", string2), 0, string2.length() + string.length() + 3);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.ic_more_horizontal);
        drawable.setBounds(0, 0, qk2.c(20.0f, context), qk2.c(12.0f, context));
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawableWrap, qk3.b().F1(context));
        spannableStringBuilder.setSpan(new ImageSpan(drawableWrap, 1), string.length() + 1, string.length() + 2, 17);
        this.d.setSpannableStringBuilder(spannableStringBuilder);
    }
}
