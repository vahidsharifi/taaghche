package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.util.TypedValue;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public class jj3 {
    public final CharSequence a;

    @Nullable
    public final CharSequence b;
    public Rect e;
    public BitmapDrawable f;
    public Typeface g;
    public Typeface h;
    public float c = 0.96f;
    public int d = 44;

    @ColorRes
    public int i = -1;

    @ColorRes
    public int j = -1;

    @ColorRes
    public int k = -1;

    @ColorRes
    public int l = -1;

    @ColorRes
    public int m = -1;
    public int n = 20;
    public int o = 18;
    public boolean p = false;
    public boolean q = true;
    public boolean r = true;
    public boolean s = false;

    public jj3(CharSequence charSequence, @Nullable CharSequence charSequence2) {
        this.a = charSequence;
        this.b = charSequence2;
    }

    @Nullable
    public final Integer a(Context context, @ColorRes int i) {
        if (i != -1) {
            return Integer.valueOf(ContextCompat.getColor(context, i));
        }
        return null;
    }

    public final int b(Context context, int i) {
        return (int) TypedValue.applyDimension(2, i, context.getResources().getDisplayMetrics());
    }

    public final jj3 c() {
        this.c = 0.96f;
        return this;
    }

    public final jj3 d(Typeface typeface) {
        if (typeface == null) {
            throw new IllegalArgumentException("Cannot use a null typeface");
        }
        this.g = typeface;
        this.h = typeface;
        return this;
    }
}
