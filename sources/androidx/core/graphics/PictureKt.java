package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class PictureKt {
    public static final Picture record(Picture picture, int i, int i2, y31<? super Canvas, jq3> y31Var) {
        kb.f(picture, "<this>");
        kb.f(y31Var, "block");
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        kb.e(canvasBeginRecording, "beginRecording(width, height)");
        try {
            y31Var.invoke(canvasBeginRecording);
            return picture;
        } finally {
            picture.endRecording();
        }
    }
}
