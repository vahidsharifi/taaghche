package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.t03;
import defpackage.vt0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p03 implements t03.a {
    public Object a;
    public Object b;

    public /* synthetic */ p03() {
    }

    public /* synthetic */ p03(t03 t03Var, mo3 mo3Var) {
        this.a = t03Var;
        this.b = mo3Var;
    }

    public final synchronized void a(yf2 yf2Var) {
        Object obj = this.b;
        if (((yf2) obj) != null) {
            ((yf2) obj).c = yf2Var;
            this.b = yf2Var;
        } else {
            if (((yf2) this.a) != null) {
                throw new IllegalStateException("Head present, but no tail");
            }
            this.b = yf2Var;
            this.a = yf2Var;
        }
        notifyAll();
    }

    @Override // t03.a
    public final Object apply(Object obj) {
        char c;
        t03 t03Var = (t03) this.a;
        mo3 mo3Var = (mo3) this.b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        nq0 nq0Var = t03.e;
        t03Var.getClass();
        ArrayList arrayList = new ArrayList();
        Long lG = t03Var.g(sQLiteDatabase, mo3Var);
        if (lG == null) {
            c = 1;
        } else {
            c = 1;
            t03.E(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lG.toString()}, null, null, null, String.valueOf(t03Var.d.c())), new q0(t03Var, arrayList, mo3Var));
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(((fg2) arrayList.get(i)).b());
            if (i < arrayList.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        String[] strArr = new String[3];
        strArr[0] = "event_id";
        strArr[c] = "name";
        strArr[2] = "value";
        t03.E(sQLiteDatabase.query("event_metadata", strArr, sb.toString(), null, null, null, null), new f02(map));
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            fg2 fg2Var = (fg2) listIterator.next();
            if (map.containsKey(Long.valueOf(fg2Var.b()))) {
                vt0.a aVarI = fg2Var.a().i();
                for (t03.b bVar : (Set) map.get(Long.valueOf(fg2Var.b()))) {
                    aVarI.b(bVar.a, bVar.b);
                }
                listIterator.set(new bh(fg2Var.b(), fg2Var.c(), aVarI.c()));
            }
        }
        return arrayList;
    }

    public final synchronized yf2 b() {
        yf2 yf2Var;
        Object obj = this.a;
        yf2Var = (yf2) obj;
        if (((yf2) obj) != null) {
            yf2 yf2Var2 = ((yf2) obj).c;
            this.a = yf2Var2;
            if (yf2Var2 == null) {
                this.b = null;
            }
        }
        return yf2Var;
    }

    public final synchronized yf2 c() {
        if (((yf2) this.a) == null) {
            wait(1000);
        }
        return b();
    }
}
