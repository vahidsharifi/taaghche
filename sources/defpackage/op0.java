package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class op0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        float translationZ;
        KeyEvent.Callback callback = (View) obj;
        KeyEvent.Callback callback2 = (View) obj2;
        float translationZ2 = 0.0f;
        if (callback instanceof e93) {
            e93 e93Var = (e93) callback;
            translationZ = e93Var.getTranslationZ() + e93Var.getElevation();
        } else {
            translationZ = 0.0f;
        }
        if (callback2 instanceof e93) {
            e93 e93Var2 = (e93) callback2;
            translationZ2 = e93Var2.getTranslationZ() + e93Var2.getElevation();
        }
        return (int) Math.signum(translationZ - translationZ2);
    }
}
