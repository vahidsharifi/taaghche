package com.webengage.sdk.android.actions.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.webengage.sdk.android.utils.DataType;
import defpackage.p12;
import defpackage.uh3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class y extends com.webengage.sdk.android.utils.b implements n {
    private static y a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o.values().length];
            a = iArr;
            try {
                iArr[o.FORCE_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o.INCREMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private y(Context context) {
        super(context, "user_data.db", 3);
    }

    private void a(String str, String str2, f fVar) {
        a("user", "user_attribute_name = ? AND cuid = ? AND user_attribute_container = ?", new String[]{str2, str, fVar.toString()});
    }

    private void a(String str, String str2, Object obj, f fVar, o oVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("cuid", str);
        contentValues.put("user_attribute_name", str2);
        contentValues.put("user_attribute_value", com.webengage.sdk.android.utils.l.a(obj));
        contentValues.put("operation", oVar.toString());
        DataType dataTypeDetect = DataType.detect(obj);
        if (dataTypeDetect != null) {
            contentValues.put("use_attribute_data_type", dataTypeDetect.toString());
            contentValues.put("user_attribute_container", fVar.toString());
            if (a("user", contentValues, "user_attribute_name = ? AND cuid = ? AND user_attribute_container = ?", new String[]{str2, str, fVar.toString()}) <= 0) {
                a("user", contentValues);
            }
        }
    }

    public static boolean a(Context context) {
        return context.deleteDatabase("user_data.db");
    }

    public static y b(Context context) {
        if (a == null) {
            synchronized (y.class) {
                if (a == null) {
                    a = new y(context);
                }
            }
        }
        return a;
    }

    public Map<String, Object> a(String str) {
        f fVarA;
        HashMap map = new HashMap();
        for (f fVar : f.values()) {
            if (fVar.a()) {
                map.put(fVar.toString(), new HashMap());
            }
        }
        Cursor cursorA = a("SELECT  * FROM user WHERE cuid = \"" + str + "\"", (String[]) null);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                do {
                    String string = cursorA.getString(cursorA.getColumnIndex("user_attribute_name"));
                    String string2 = cursorA.getString(cursorA.getColumnIndex("user_attribute_container"));
                    Object objA = com.webengage.sdk.android.utils.l.a(cursorA.getBlob(cursorA.getColumnIndex("user_attribute_value")));
                    if (objA != null && (fVarA = f.a(string2)) != null && map.get(fVarA.toString()) != null) {
                        ((Map) map.get(fVarA.toString())).put(string, objA);
                    }
                } while (cursorA.moveToNext());
            }
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
        }
        return map;
    }

    @Override // com.webengage.sdk.android.utils.b
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(String.format("CREATE TABLE %S (%s INTEGER PRIMARY KEY AUTOINCREMENT,%s TEXT, %s TEXT, %s BLOB,%s TEXT,%s TEXT,%s TEXT)", "user", "id", "cuid", "user_attribute_name", "user_attribute_value", "operation", "use_attribute_data_type", "user_attribute_container"));
    }

    @Override // com.webengage.sdk.android.utils.b
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "user"));
        a(sQLiteDatabase);
    }

    public void a(String str, String str2) {
        Object objA;
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = a("select * from user where cuid =\"" + str + "\" and user_attribute_name in(select user_attribute_name from user where cuid =\"" + str2 + "\")", (String[]) null);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                do {
                    StringBuilder sbA = uh3.a("select * from user where cuid =\"", str2, "\" and user_attribute_name =\"");
                    sbA.append(cursorA.getString(cursorA.getColumnIndex("user_attribute_name")));
                    sbA.append("\" and user_attribute_container =\"");
                    sbA.append(cursorA.getString(cursorA.getColumnIndex("user_attribute_container")));
                    sbA.append("\"");
                    Cursor cursorA2 = a(sbA.toString(), (String[]) null);
                    if (cursorA2 != null) {
                        if (cursorA2.moveToFirst()) {
                            if (cursorA2.getString(cursorA2.getColumnIndex("operation")).equalsIgnoreCase(o.INCREMENT.toString()) && (objA = com.webengage.sdk.android.utils.l.a(cursorA2.getBlob(cursorA2.getColumnIndex("user_attribute_value")))) != null && DataType.isNumber(DataType.valueByString(cursorA.getString(cursorA.getColumnIndex("use_attribute_data_type"))))) {
                                Number numberValueOf = (Number) objA;
                                Object objA2 = com.webengage.sdk.android.utils.l.a(cursorA.getBlob(cursorA.getColumnIndex("user_attribute_value")));
                                if (objA2 != null) {
                                    numberValueOf = Double.valueOf(((Number) objA2).doubleValue() + numberValueOf.doubleValue());
                                }
                                ContentValues contentValues = new ContentValues();
                                try {
                                    contentValues.put("user_attribute_value", com.webengage.sdk.android.utils.l.a(DataType.convert(numberValueOf, DataType.detect(objA2), false)));
                                } catch (Exception unused) {
                                    contentValues.put("user_attribute_value", com.webengage.sdk.android.utils.l.a(numberValueOf));
                                }
                                a("user", contentValues, "id = ?", new String[]{Integer.toString(cursorA2.getInt(cursorA2.getColumnIndex("id")))});
                            }
                            arrayList.add(String.valueOf(cursorA.getInt(cursorA.getColumnIndex("id"))));
                        }
                        cursorA2.close();
                    }
                } while (cursorA.moveToNext());
            }
            cursorA.close();
        }
        if (arrayList.size() > 0) {
            StringBuilder sbA2 = p12.a("id in (");
            sbA2.append(new String(new char[arrayList.size() - 1]).replaceAll("\u0000", "?,"));
            sbA2.append("?)");
            a("user", sbA2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("cuid", str);
        a("user", contentValues2, "cuid = ?", new String[]{str2});
    }

    @Override // com.webengage.sdk.android.actions.database.n
    public void a(List<Object> list, Object obj, String str, o oVar) {
        f fVarA;
        o oVar2;
        if (list == null || list.size() <= 1 || str == null || str.isEmpty() || (fVarA = f.a(list.get(0).toString())) == null || !fVarA.a()) {
            return;
        }
        if (oVar == null) {
            oVar = o.FORCE_UPDATE;
        }
        String string = list.get(1).toString();
        int i = a.a[oVar.ordinal()];
        if (i != 1) {
            if (i != 2 || obj == null) {
                return;
            } else {
                oVar2 = o.INCREMENT;
            }
        } else {
            if (obj == null) {
                a(str, string, fVarA);
                return;
            }
            oVar2 = o.FORCE_UPDATE;
        }
        a(str, string, obj, fVarA, oVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // com.webengage.sdk.android.utils.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.database.sqlite.SQLiteDatabase r8, int r9, int r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.y.b(android.database.sqlite.SQLiteDatabase, int, int):void");
    }

    public Map<String, Set<String>> d() {
        StringBuilder sbA = p12.a("SELECT  * FROM user WHERE user_attribute_container = \"");
        sbA.append(f.EVENT_CRITERIA.toString());
        sbA.append("\"");
        String string = sbA.toString();
        HashMap map = new HashMap();
        Cursor cursorA = a(string, (String[]) null);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                do {
                    String string2 = cursorA.getString(cursorA.getColumnIndex("user_attribute_name"));
                    String string3 = cursorA.getString(cursorA.getColumnIndex("cuid"));
                    if (map.get(string3) == null) {
                        map.put(string3, new HashSet());
                    }
                    ((Set) map.get(string3)).add(string2);
                } while (cursorA.moveToNext());
            }
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
        }
        return map;
    }

    public Map<String, Set<String>> e() {
        StringBuilder sbA = p12.a("SELECT  * FROM user WHERE user_attribute_container = \"");
        sbA.append(f.SCOPES.toString());
        sbA.append("\"");
        String string = sbA.toString();
        HashMap map = new HashMap();
        Cursor cursorA = a(string, (String[]) null);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                do {
                    String string2 = cursorA.getString(cursorA.getColumnIndex("user_attribute_name"));
                    String string3 = cursorA.getString(cursorA.getColumnIndex("cuid"));
                    if (map.get(string3) == null) {
                        map.put(string3, new HashSet());
                    }
                    ((Set) map.get(string3)).add(string2);
                } while (cursorA.moveToNext());
            }
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
        }
        return map;
    }
}
