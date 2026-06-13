package defpackage;

import android.database.Cursor;
import androidx.paging.AccessorState;
import androidx.paging.LoadStates;
import defpackage.t03;
import defpackage.vg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements t03.a {
    public final Object a;
    public final Object b;
    public final Object c;

    public /* synthetic */ q0() {
        this.a = new ReentrantLock();
        this.b = ia3.c(LoadStates.Companion.getIDLE());
        this.c = new AccessorState();
    }

    public /* synthetic */ q0(t03 t03Var, List list, mo3 mo3Var) {
        this.a = t03Var;
        this.b = list;
        this.c = mo3Var;
    }

    public final Object a(y31 y31Var) {
        kb.f(y31Var, "block");
        ReentrantLock reentrantLock = (ReentrantLock) this.a;
        reentrantLock.lock();
        try {
            Object objInvoke = y31Var.invoke((AccessorState) this.c);
            ((w52) this.b).setValue(((AccessorState) this.c).b());
            return objInvoke;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // t03.a
    public final Object apply(Object obj) {
        t03 t03Var;
        t03 t03Var2 = (t03) this.a;
        List list = (List) this.b;
        mo3 mo3Var = (mo3) this.c;
        Cursor cursor = (Cursor) obj;
        nq0 nq0Var = t03.e;
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            vg.b bVar = new vg.b();
            bVar.f = new HashMap();
            bVar.g(cursor.getString(1));
            bVar.f(cursor.getLong(2));
            bVar.h(cursor.getLong(3));
            if (z) {
                String string = cursor.getString(4);
                bVar.e(new kq0(string == null ? t03.e : new nq0(string), cursor.getBlob(5)));
                t03Var = t03Var2;
            } else {
                String string2 = cursor.getString(4);
                nq0 nq0Var2 = string2 == null ? t03.e : new nq0(string2);
                Cursor cursorQuery = t03Var2.b().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                try {
                    ArrayList arrayList = new ArrayList();
                    int length = 0;
                    while (cursorQuery.moveToNext()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        arrayList.add(blob);
                        length += blob.length;
                    }
                    byte[] bArr = new byte[length];
                    int i = 0;
                    int length2 = 0;
                    while (i < arrayList.size()) {
                        byte[] bArr2 = (byte[]) arrayList.get(i);
                        t03 t03Var3 = t03Var2;
                        System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                        length2 += bArr2.length;
                        i++;
                        t03Var2 = t03Var3;
                    }
                    t03Var = t03Var2;
                    cursorQuery.close();
                    bVar.e(new kq0(nq0Var2, bArr));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!cursor.isNull(6)) {
                bVar.b = Integer.valueOf(cursor.getInt(6));
            }
            list.add(new bh(j, mo3Var, bVar.c()));
            t03Var2 = t03Var;
        }
        return null;
    }
}
