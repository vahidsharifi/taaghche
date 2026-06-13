package androidx.work;

import androidx.work.Data;
import defpackage.kb;
import defpackage.qe2;

/* JADX INFO: loaded from: classes.dex */
public final class DataKt {
    public static final /* synthetic */ <T> boolean hasKeyWithValueOfType(Data data, String str) {
        kb.f(data, "<this>");
        kb.f(str, "key");
        kb.j();
        throw null;
    }

    public static final Data workDataOf(qe2<String, ? extends Object>... qe2VarArr) throws Throwable {
        kb.f(qe2VarArr, "pairs");
        Data.Builder builder = new Data.Builder();
        int length = qe2VarArr.length;
        int i = 0;
        while (i < length) {
            qe2<String, ? extends Object> qe2Var = qe2VarArr[i];
            i++;
            builder.put(qe2Var.a, qe2Var.b);
        }
        Data dataBuild = builder.build();
        kb.e(dataBuild, "dataBuilder.build()");
        return dataBuild;
    }
}
