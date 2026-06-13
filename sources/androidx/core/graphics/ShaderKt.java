package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ShaderKt {
    public static final void transform(Shader shader, y31<? super Matrix, jq3> y31Var) {
        kb.f(shader, "<this>");
        kb.f(y31Var, "block");
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        y31Var.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}
