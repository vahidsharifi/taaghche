package com.yandex.metrica.impl.ob;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0586nm {

    @NonNull
    private final C0412gm a;

    public C0586nm(@NonNull C0412gm c0412gm) {
        this.a = c0412gm;
    }

    public int a(@NonNull TextView textView) {
        int i = 0;
        try {
            if (TextUtils.isEmpty(textView.getText()) || textView.getVisibility() != 0) {
                return 0;
            }
            String string = textView.getText().toString();
            Layout layout = textView.getLayout();
            int length = string.length();
            if (layout != null) {
                try {
                    int lineCount = textView.getLineCount() - 1;
                    TextUtils.TruncateAt ellipsize = textView.getEllipsize();
                    if (ellipsize != null && lineCount >= 0 && (lineCount == 0 || ellipsize == TextUtils.TruncateAt.END)) {
                        i = 1;
                    }
                    if (i != 0) {
                        return length - layout.getEllipsisCount(lineCount);
                    }
                } catch (Throwable th) {
                    th = th;
                    i = length;
                }
            }
            return length;
        } catch (Throwable th2) {
            th = th2;
        }
        this.a.a("ui_parsing_visibility", th);
        return i;
    }
}
