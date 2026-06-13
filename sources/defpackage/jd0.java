package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jd0 extends id0 {
    static {
        f72.b("DatabaseHelperNullObject");
    }

    public jd0(Context context) {
        super(context, null);
    }

    @Override // defpackage.id0
    public final long E(xm0 xm0Var) {
        return xm0Var.a;
    }

    @Override // defpackage.id0
    public final int N(xm0 xm0Var) {
        return 1;
    }

    @Override // defpackage.id0
    public final void a() {
    }

    @Override // defpackage.id0
    public final int b(xm0 xm0Var) {
        return 1;
    }

    @Override // defpackage.id0, android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // defpackage.id0, android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // defpackage.id0
    public final String toString() {
        return "Null Object DatabaseHelper\n";
    }

    @Override // defpackage.id0
    public final List<xm0> y() {
        return Collections.emptyList();
    }
}
