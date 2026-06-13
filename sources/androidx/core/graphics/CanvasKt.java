package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasKt {
    public static final void withClip(Canvas canvas, Rect rect, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(rect, "clipRect");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withMatrix(Canvas canvas, Matrix matrix, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(matrix, "matrix");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            matrix = new Matrix();
        }
        kb.f(canvas, "<this>");
        kb.f(matrix, "matrix");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withRotation(Canvas canvas, float f, float f2, float f3, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f, float f2, float f3, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withSave(Canvas canvas, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withScale(Canvas canvas, float f, float f2, float f3, float f4, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f, float f2, float f3, float f4, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withSkew(Canvas canvas, float f, float f2, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f, float f2, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withTranslation(Canvas canvas, float f, float f2, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f, float f2, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withClip(Canvas canvas, RectF rectF, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(rectF, "clipRect");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withClip(Canvas canvas, int i, int i2, int i3, int i4, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(i, i2, i3, i4);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withClip(Canvas canvas, float f, float f2, float f3, float f4, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void withClip(Canvas canvas, Path path, y31<? super Canvas, jq3> y31Var) {
        kb.f(canvas, "<this>");
        kb.f(path, "clipPath");
        kb.f(y31Var, "block");
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            y31Var.invoke(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
