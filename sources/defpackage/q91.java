package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes3.dex */
public final class q91 extends CharacterStyle implements UpdateAppearance {
    public int b;
    public int a = -1;
    public boolean c = false;
    public float d = 4.0f;

    public q91(int i) {
        this.b = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        try {
            if (this.c) {
                TextPaint.class.getMethod("setUnderlineText", Integer.TYPE, Float.TYPE).invoke(textPaint, Integer.valueOf(this.b), Float.valueOf(this.d));
            } else {
                textPaint.bgColor = this.b;
            }
        } catch (Exception unused) {
        }
    }
}
