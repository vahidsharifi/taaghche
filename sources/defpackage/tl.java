package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class tl<DataType> implements bx2<DataType, BitmapDrawable> {
    public final bx2<DataType, Bitmap> a;
    public final Resources b;

    public tl(@NonNull Resources resources, @NonNull bx2<DataType, Bitmap> bx2Var) {
        this.b = resources;
        this.a = bx2Var;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull DataType datatype, @NonNull sc2 sc2Var) {
        return this.a.a(datatype, sc2Var);
    }

    @Override // defpackage.bx2
    public final xw2<BitmapDrawable> b(@NonNull DataType datatype, int i, int i2, @NonNull sc2 sc2Var) {
        return dq1.b(this.b, this.a.b(datatype, i, i2, sc2Var));
    }
}
