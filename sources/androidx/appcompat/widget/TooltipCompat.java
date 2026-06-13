package androidx.appcompat.widget;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.bm3;

/* JADX INFO: loaded from: classes.dex */
public class TooltipCompat {
    private TooltipCompat() {
    }

    public static void setTooltipText(@NonNull View view, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        bm3 bm3Var = bm3.j;
        if (bm3Var != null && bm3Var.a == view) {
            bm3.c(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new bm3(view, charSequence);
            return;
        }
        bm3 bm3Var2 = bm3.k;
        if (bm3Var2 != null && bm3Var2.a == view) {
            bm3Var2.b();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
