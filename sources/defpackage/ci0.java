package defpackage;

import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import defpackage.yc2;
import io.realm.l;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ci0 implements dr2 {
    public l a;

    public class a implements l.a {
        @Override // io.realm.l.a
        public final void e(l lVar) {
            lVar.m0(w61.class).m().a();
            lVar.m0(zn.class).m().a();
            lVar.m0(np.class).m().a();
            lVar.m0(jp.class).m().a();
        }
    }

    public ci0(Application application, int i, String str) {
        Boolean bool = Boolean.FALSE;
        bool.getClass();
        Integer numValueOf = Integer.valueOf(i);
        numValueOf.getClass();
        str.getClass();
        this.a = new uc0(new t81(), new kr2(), application, bool, numValueOf, str).j.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dr2
    public final void a() {
        l lVarB = b();
        try {
            try {
                lVarB.beginTransaction();
                yc2.a aVar = new yc2.a();
                while (aVar.hasNext()) {
                    ((zn) aVar.next()).setDownloadId(-2);
                }
                lVarB.g();
            } catch (Exception unused) {
                lVarB.a();
            }
        } finally {
            lVarB.close();
        }
    }

    @Override // defpackage.dr2
    public final synchronized l b() {
        return l.g0();
    }

    @Override // defpackage.dr2
    public final void c(Context context) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(context.getDatabasePath("MyBook.db").getAbsolutePath(), null, 1);
        } catch (SQLiteException unused) {
        }
        if (sQLiteDatabaseOpenDatabase == null) {
            return;
        }
        l lVarB = b();
        lVarB.e0(new a());
        try {
            try {
                g(lVarB, sQLiteDatabaseOpenDatabase);
                e(lVarB, sQLiteDatabaseOpenDatabase);
                f(lVarB, sQLiteDatabaseOpenDatabase);
                h(lVarB, sQLiteDatabaseOpenDatabase);
                context.deleteDatabase("MyBook.db");
            } finally {
                sQLiteDatabaseOpenDatabase.close();
                lVarB.close();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dr2
    public final void d(Context context) {
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(context.getDatabasePath("books.db").getAbsolutePath(), null, 1);
        } catch (Exception unused) {
        }
        if (sQLiteDatabaseOpenDatabase == null) {
            return;
        }
        l lVarB = b();
        try {
            try {
                lVarB.beginTransaction();
                vr2 vr2VarM0 = lVarB.m0(zn.class);
                vr2VarM0.h("type", 3);
                vr2VarM0.y();
                vr2VarM0.h("type", 4);
                yc2.a aVar = new yc2.a();
                while (aVar.hasNext()) {
                    zn znVar = (zn) aVar.next();
                    Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("select BookState.paragraph from BookState inner join Books on BookState.book_id = Books.book_id where Books.wrappedKeyBase64 = ?", new String[]{znVar.getWrappedKeyBase64()});
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                znVar.getBook().setEpubLastReadPage(String.valueOf(cursorRawQuery.getInt(0)));
                            }
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    cursorRawQuery.close();
                }
                lVarB.g();
                context.deleteDatabase("books.db");
            } catch (Exception unused2) {
                lVarB.a();
            }
        } finally {
            lVarB.close();
        }
    }

    public final List<zn> e(l lVar, SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM BookFile", null);
        if (cursorRawQuery.moveToFirst()) {
            do {
                zn znVar = new zn();
                znVar.setSize(cursorRawQuery.getLong(0));
                znVar.setType(cursorRawQuery.getInt(1));
                znVar.setDownloadId(cursorRawQuery.getInt(3));
                znVar.setStoragePath(cursorRawQuery.getString(4));
                znVar.setWrappedKeyBase64(cursorRawQuery.getString(5));
                vr2 vr2VarM0 = lVar.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(cursorRawQuery.getInt(6)));
                jp jpVar = (jp) lVar.Z((jp) vr2VarM0.p());
                if (jpVar != null) {
                    jpVar.addFile(lVar, znVar, true);
                }
                arrayList.add(znVar);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }

    public final List<np> f(l lVar, SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM Bookmark", null);
        if (cursorRawQuery.moveToFirst()) {
            do {
                np npVar = new np();
                npVar.setPageNo(cursorRawQuery.getInt(1));
                npVar.setPercentage(cursorRawQuery.getDouble(2));
                npVar.setNote(cursorRawQuery.getString(3));
                try {
                    npVar.setCreationDate(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(cursorRawQuery.getString(4)));
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                vr2 vr2VarM0 = lVar.m0(zn.class);
                vr2VarM0.h("id", Integer.valueOf(cursorRawQuery.getInt(5)));
                zn znVar = (zn) lVar.Z((zn) vr2VarM0.p());
                if (znVar != null) {
                    znVar.addBookmark(lVar, npVar.getPageNo(), npVar.getNote());
                }
                arrayList.add(npVar);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }

    public final List<jp> g(l lVar, SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM BookWrapper", null);
        if (cursorRawQuery.moveToFirst()) {
            lVar.beginTransaction();
            do {
                jp jpVar = new jp();
                jpVar.setId(cursorRawQuery.getInt(0));
                jpVar.setTitle(cursorRawQuery.getString(1));
                jpVar.setDescription(cursorRawQuery.getString(2));
                jpVar.setPublisher(cursorRawQuery.getString(3));
                jpVar.setPublisherID(cursorRawQuery.getInt(4));
                jpVar.setRtl(cursorRawQuery.getInt(5) > 0);
                jpVar.setNumberOfPages(cursorRawQuery.getInt(6));
                jpVar.setRealPrice(cursorRawQuery.getInt(7));
                jpVar.setPhysicalPrice(cursorRawQuery.getInt(8));
                jpVar.setRating(cursorRawQuery.getFloat(10));
                jpVar.setISBN(cursorRawQuery.getString(11));
                jpVar.setFirstPublishDate(cursorRawQuery.getString(12));
                jpVar.setPublishDate(cursorRawQuery.getString(13));
                cursorRawQuery.getString(15);
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                jpVar.setReadPortion(cursorRawQuery.getDouble(16));
                jpVar.setLastReadPage(cursorRawQuery.getInt(17));
                jpVar.setPresentFileFilter(cursorRawQuery.getInt(18));
                jpVar.setRatesJSON(cursorRawQuery.getString(19));
                jpVar.setAuthorsJSON(cursorRawQuery.getString(20));
                lVar.c0(jpVar);
                arrayList.add(jpVar);
            } while (cursorRawQuery.moveToNext());
            lVar.g();
        }
        cursorRawQuery.close();
        return arrayList;
    }

    public final List<w61> h(l lVar, SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM GlobalTag", null);
        if (cursorRawQuery.moveToFirst()) {
            do {
                w61 w61Var = new w61();
                w61Var.setId(cursorRawQuery.getInt(0));
                w61Var.setType(cursorRawQuery.getInt(1));
                w61Var.setTagID(cursorRawQuery.getInt(2));
                w61Var.setTag(cursorRawQuery.getString(3));
                vr2 vr2VarM0 = lVar.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(cursorRawQuery.getInt(4)));
                jp jpVar = (jp) lVar.Z((jp) vr2VarM0.p());
                if (jpVar != null) {
                    jpVar.addTag(lVar, w61Var);
                }
                arrayList.add(w61Var);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return arrayList;
    }
}
