package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.Constants;
import defpackage.t03;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r03 implements t03.a {
    public Object a;
    public Object b;
    public Object c;

    public /* synthetic */ r03() {
        this.a = "#065c6f";
        this.b = "#065c6f";
        this.c = "#065c6f";
    }

    public /* synthetic */ r03(t03 t03Var, mo3 mo3Var, vt0 vt0Var) {
        this.a = t03Var;
        this.b = mo3Var;
        this.c = vt0Var;
    }

    @Override // t03.a
    public final Object apply(Object obj) {
        long jInsert;
        t03 t03Var = (t03) this.a;
        mo3 mo3Var = (mo3) this.b;
        vt0 vt0Var = (vt0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        nq0 nq0Var = t03.e;
        if (t03Var.b().compileStatement("PRAGMA page_size").simpleQueryForLong() * t03Var.b().compileStatement("PRAGMA page_count").simpleQueryForLong() >= t03Var.d.e()) {
            return -1L;
        }
        Long lG = t03Var.g(sQLiteDatabase, mo3Var);
        if (lG != null) {
            jInsert = lG.longValue();
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("backend_name", mo3Var.b());
            contentValues.put(Constants.FirelogAnalytics.PARAM_PRIORITY, Integer.valueOf(wk2.a(mo3Var.d())));
            contentValues.put("next_request_ms", (Integer) 0);
            if (mo3Var.c() != null) {
                contentValues.put(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE, Base64.encodeToString(mo3Var.c(), 0));
            }
            jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        int iD = t03Var.d.d();
        byte[] bArr = vt0Var.d().b;
        boolean z = bArr.length <= iD;
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("context_id", Long.valueOf(jInsert));
        contentValues2.put("transport_name", vt0Var.g());
        contentValues2.put("timestamp_ms", Long.valueOf(vt0Var.e()));
        contentValues2.put("uptime_ms", Long.valueOf(vt0Var.h()));
        contentValues2.put("payload_encoding", vt0Var.d().a.a);
        contentValues2.put("code", vt0Var.c());
        contentValues2.put("num_attempts", (Integer) 0);
        contentValues2.put("inline", Boolean.valueOf(z));
        contentValues2.put("payload", z ? bArr : new byte[0]);
        long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
        if (!z) {
            double length = bArr.length;
            double d = iD;
            Double.isNaN(length);
            Double.isNaN(d);
            Double.isNaN(length);
            Double.isNaN(d);
            int iCeil = (int) Math.ceil(length / d);
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (i - 1) * iD, Math.min(i * iD, bArr.length));
                ContentValues contentValues3 = new ContentValues();
                contentValues3.put("event_id", Long.valueOf(jInsert2));
                contentValues3.put("sequence_num", Integer.valueOf(i));
                contentValues3.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues3);
            }
        }
        for (Map.Entry entry : Collections.unmodifiableMap(vt0Var.b()).entrySet()) {
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("event_id", Long.valueOf(jInsert2));
            contentValues4.put("name", (String) entry.getKey());
            contentValues4.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues4);
        }
        return Long.valueOf(jInsert2);
    }
}
