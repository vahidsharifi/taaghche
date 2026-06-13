package defpackage;

import defpackage.wo3;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class ao implements nn1<zn> {
    @Override // defpackage.nn1
    public hn1 serialize(zn znVar, Type type, mn1 mn1Var) {
        jn1 jn1Var = new jn1();
        jn1Var.h(zn.COL_SIZE, Long.valueOf(znVar.getSize()));
        jn1Var.h("type", Integer.valueOf(znVar.getType()));
        jn1Var.h("id", Integer.valueOf(znVar.getId()));
        jn1Var.i(zn.COL_STORAGE_PATH, znVar.getStoragePath());
        jn1Var.h(zn.COL_DOWNLOAD_ID, Integer.valueOf(znVar.getDownloadId()));
        jn1Var.i("title", znVar.getTitle());
        jn1Var.h(zn.COL_DURATION, Long.valueOf(znVar.getDuration()));
        jn1Var.h(zn.COL_SEQUENCE_NO, Integer.valueOf(znVar.getSequenceNo()));
        jn1Var.i(zn.COL_WRAPPED_KEY_BASE_64, znVar.getWrappedKeyBase64());
        jn1Var.f("book", ((wo3.a) mn1Var).a(znVar.getBook()));
        return jn1Var;
    }
}
