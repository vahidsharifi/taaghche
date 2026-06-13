package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzoq;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzab;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzei;
import com.google.android.gms.measurement.internal.zzkn;
import com.google.android.gms.measurement.internal.zzkp;
import com.google.android.gms.measurement.internal.zzku;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k54 extends go4 {
    public static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"};
    public static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public final g54 d;
    public final xn4 e;

    public k54(zzkn zzknVar) {
        super(zzknVar);
        this.e = new xn4(this.a.zzav());
        this.a.zzf();
        this.d = new g54(this, this.a.zzau());
    }

    @WorkerThread
    public static final void n(ContentValues contentValues, Object obj) {
        Preconditions.checkNotEmpty("value");
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00a8: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:28:0x00a8 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.mo4 A(java.lang.String r20, java.lang.String r21) {
        /*
            r19 = this;
            r1 = r19
            r9 = r21
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r20)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r21)
            r19.zzg()
            r19.a()
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r19.t()     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            r0 = 3
            java.lang.String[] r13 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            java.lang.String r0 = "set_timestamp"
            r2 = 0
            r13[r2] = r0     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            java.lang.String r0 = "value"
            r3 = 1
            r13[r3] = r0     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            java.lang.String r0 = "origin"
            r4 = 2
            r13[r4] = r0     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            java.lang.String[] r15 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            r15[r2] = r20     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            r15[r3] = r9     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            java.lang.String r12 = "user_attributes"
            java.lang.String r14 = "app_id=? and name=?"
            r16 = 0
            r17 = 0
            r18 = 0
            android.database.Cursor r11 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteException -> L82
            boolean r0 = r11.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            if (r0 != 0) goto L45
            r11.close()
            return r10
        L45:
            long r6 = r11.getLong(r2)     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            java.lang.Object r8 = r1.B(r11, r3)     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            if (r8 != 0) goto L53
            r11.close()
            return r10
        L53:
            java.lang.String r4 = r11.getString(r4)     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            mo4 r0 = new mo4     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            r2 = r0
            r3 = r20
            r5 = r21
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            boolean r2 = r11.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            if (r2 == 0) goto L7a
            com.google.android.gms.measurement.internal.zzfs r2 = r1.a     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            com.google.android.gms.measurement.internal.zzei r2 = r2.zzay()     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            com.google.android.gms.measurement.internal.zzeg r2 = r2.zzd()     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            java.lang.String r3 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzei.e(r20)     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
            r2.zzb(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L7e java.lang.Throwable -> La7
        L7a:
            r11.close()
            return r0
        L7e:
            r0 = move-exception
            goto L84
        L80:
            r0 = move-exception
            goto La9
        L82:
            r0 = move-exception
            r11 = r10
        L84:
            com.google.android.gms.measurement.internal.zzfs r2 = r1.a     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.measurement.internal.zzei r2 = r2.zzay()     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.measurement.internal.zzeg r2 = r2.zzd()     // Catch: java.lang.Throwable -> La7
            java.lang.String r3 = "Error querying user property. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzei.e(r20)     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.measurement.internal.zzfs r5 = r1.a     // Catch: java.lang.Throwable -> La7
            com.google.android.gms.measurement.internal.zzed r5 = r5.zzj()     // Catch: java.lang.Throwable -> La7
            java.lang.String r5 = r5.i(r9)     // Catch: java.lang.Throwable -> La7
            r2.zzd(r3, r4, r5, r0)     // Catch: java.lang.Throwable -> La7
            if (r11 == 0) goto La6
            r11.close()
        La6:
            return r10
        La7:
            r0 = move-exception
            r10 = r11
        La9:
            if (r10 == 0) goto Lae
            r10.close()
        Lae:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.A(java.lang.String, java.lang.String):mo4");
    }

    @VisibleForTesting
    @WorkerThread
    public final Object B(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            s6.e(this.a, "Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            this.a.zzay().zzd().zzb("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        s6.e(this.a, "Loaded invalid blob type value, ignoring it");
        return null;
    }

    @WorkerThread
    public final List<zzab> C(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzg();
        a();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat(ProxyConfig.MATCH_ALL_SCHEMES));
            sb.append(" and name glob ?");
        }
        return D(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x008f, code lost:
    
        r3 = r41.a.zzay().zzd();
        r41.a.zzf();
        r3.zzb("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzab> D(java.lang.String r42, java.lang.String[] r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.D(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<defpackage.mo4> E(java.lang.String r24) {
        /*
            r23 = this;
            r1 = r23
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r24)
            r23.zzg()
            r23.a()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r10 = "1000"
            r11 = 0
            android.database.sqlite.SQLiteDatabase r2 = r23.t()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r3 = "user_attributes"
            r4 = 4
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r5 = "name"
            r12 = 0
            r4[r12] = r5     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r5 = "origin"
            r13 = 1
            r4[r13] = r5     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r5 = "set_timestamp"
            r14 = 2
            r4[r14] = r5     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r5 = "value"
            r15 = 3
            r4[r15] = r5     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[r13]     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r6[r12] = r24     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r9 = "rowid"
            com.google.android.gms.measurement.internal.zzfs r7 = r1.a     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r7.zzf()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r7 = 0
            r8 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            boolean r2 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            if (r2 == 0) goto L8b
        L49:
            java.lang.String r19 = r11.getString(r12)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r2 = r11.getString(r13)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            if (r2 != 0) goto L55
            java.lang.String r2 = ""
        L55:
            r18 = r2
            long r20 = r11.getLong(r14)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.Object r22 = r1.B(r11, r15)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            if (r22 != 0) goto L75
            com.google.android.gms.measurement.internal.zzfs r2 = r1.a     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            com.google.android.gms.measurement.internal.zzei r2 = r2.zzay()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            com.google.android.gms.measurement.internal.zzeg r2 = r2.zzd()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r3 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzei.e(r24)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r2.zzb(r3, r4)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            goto L81
        L75:
            mo4 r2 = new mo4     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r16 = r2
            r17 = r24
            r16.<init>(r17, r18, r19, r20, r22)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r0.add(r2)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
        L81:
            boolean r2 = r11.moveToNext()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            if (r2 != 0) goto L49
            r11.close()
            return r0
        L8b:
            r11.close()
            return r0
        L8f:
            r0 = move-exception
            goto Laf
        L91:
            r0 = move-exception
            com.google.android.gms.measurement.internal.zzfs r2 = r1.a     // Catch: java.lang.Throwable -> L8f
            com.google.android.gms.measurement.internal.zzei r2 = r2.zzay()     // Catch: java.lang.Throwable -> L8f
            com.google.android.gms.measurement.internal.zzeg r2 = r2.zzd()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = "Error querying user properties. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzei.e(r24)     // Catch: java.lang.Throwable -> L8f
            r2.zzc(r3, r4, r0)     // Catch: java.lang.Throwable -> L8f
            java.util.List r0 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L8f
            if (r11 == 0) goto Lae
            r11.close()
        Lae:
            return r0
        Laf:
            if (r11 == 0) goto Lb4
            r11.close()
        Lb4:
            goto Lb6
        Lb5:
            throw r0
        Lb6:
            goto Lb5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.E(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ad, code lost:
    
        r3 = r19.a.zzay().zzd();
        r19.a.zzf();
        r3.zzb("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013b  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<defpackage.mo4> F(java.lang.String r20, java.lang.String r21, java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.F(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @WorkerThread
    public final void G() {
        a();
        t().endTransaction();
    }

    @VisibleForTesting
    @WorkerThread
    public final void H(List<Long> list) {
        zzg();
        a();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (i()) {
            String strJoin = TextUtils.join(",", list);
            String strG = th.g(new StringBuilder(String.valueOf(strJoin).length() + 2), "(", strJoin, ")");
            if (p(th.g(new StringBuilder(String.valueOf(strG).length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", strG, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                b7.c(this.a, "The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseT = t();
                StringBuilder sb = new StringBuilder(String.valueOf(strG).length() + 127);
                sb.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb.append(strG);
                sb.append(" AND (retry_count IS NULL OR retry_count < ");
                sb.append(Integer.MAX_VALUE);
                sb.append(")");
                sQLiteDatabaseT.execSQL(sb.toString());
            } catch (SQLiteException e) {
                this.a.zzay().zzd().zzb("Error incrementing retry count. error", e);
            }
        }
    }

    @WorkerThread
    public final void I() {
        zzg();
        a();
        if (i()) {
            long jZza = this.b.zzs().zza.zza();
            long jElapsedRealtime = this.a.zzav().elapsedRealtime();
            long jAbs = Math.abs(jElapsedRealtime - jZza);
            this.a.zzf();
            if (jAbs > zzdw.zzx.zza(null).longValue()) {
                this.b.zzs().zza.zzb(jElapsedRealtime);
                zzg();
                a();
                if (i()) {
                    SQLiteDatabase sQLiteDatabaseT = t();
                    this.a.zzf();
                    int iDelete = sQLiteDatabaseT.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.a.zzav().currentTimeMillis()), String.valueOf(zzaf.zzA())});
                    if (iDelete > 0) {
                        this.a.zzay().zzj().zzb("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @Override // defpackage.go4
    public final void b() {
    }

    @WorkerThread
    public final void c(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        a();
        try {
            t().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzd("Error deleting user property. appId", zzei.e(str), this.a.zzj().i(str2), e);
        }
    }

    @WorkerThread
    public final void d() {
        a();
        t().setTransactionSuccessful();
    }

    @WorkerThread
    public final void e(ii4 ii4Var) {
        Preconditions.checkNotNull(ii4Var);
        zzg();
        a();
        String strM = ii4Var.M();
        Preconditions.checkNotNull(strM);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strM);
        contentValues.put("app_instance_id", ii4Var.N());
        contentValues.put("gmp_app_id", ii4Var.S());
        ii4Var.a.zzaz().zzg();
        contentValues.put("resettable_device_id_hash", ii4Var.e);
        contentValues.put("last_bundle_index", Long.valueOf(ii4Var.I()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(ii4Var.J()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(ii4Var.H()));
        contentValues.put("app_version", ii4Var.P());
        contentValues.put("app_store", ii4Var.O());
        contentValues.put("gmp_version", Long.valueOf(ii4Var.G()));
        contentValues.put("dev_cert_hash", Long.valueOf(ii4Var.D()));
        contentValues.put("measurement_enabled", Boolean.valueOf(ii4Var.A()));
        ii4Var.a.zzaz().zzg();
        contentValues.put("day", Long.valueOf(ii4Var.w));
        ii4Var.a.zzaz().zzg();
        contentValues.put("daily_public_events_count", Long.valueOf(ii4Var.x));
        ii4Var.a.zzaz().zzg();
        contentValues.put("daily_events_count", Long.valueOf(ii4Var.y));
        ii4Var.a.zzaz().zzg();
        contentValues.put("daily_conversions_count", Long.valueOf(ii4Var.z));
        ii4Var.a.zzaz().zzg();
        contentValues.put("config_fetched_time", Long.valueOf(ii4Var.E));
        ii4Var.a.zzaz().zzg();
        contentValues.put("failed_config_fetch_time", Long.valueOf(ii4Var.F));
        contentValues.put("app_version_int", Long.valueOf(ii4Var.B()));
        contentValues.put("firebase_instance_id", ii4Var.Q());
        ii4Var.a.zzaz().zzg();
        contentValues.put("daily_error_events_count", Long.valueOf(ii4Var.A));
        ii4Var.a.zzaz().zzg();
        contentValues.put("daily_realtime_events_count", Long.valueOf(ii4Var.B));
        ii4Var.a.zzaz().zzg();
        contentValues.put("health_monitor_sample", ii4Var.C);
        contentValues.put("android_id", Long.valueOf(ii4Var.r()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(ii4Var.z()));
        contentValues.put("admob_app_id", ii4Var.K());
        contentValues.put("dynamite_version", Long.valueOf(ii4Var.E()));
        List<String> listA = ii4Var.a();
        if (listA != null) {
            if (listA.size() == 0) {
                this.a.zzay().zzk().zzb("Safelisted events should not be an empty list. appId", strM);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listA));
            }
        }
        zzoq.zzc();
        if (this.a.zzf().zzs(strM, zzdw.zzad)) {
            contentValues.put("ga_app_id", ii4Var.R());
        }
        try {
            SQLiteDatabase sQLiteDatabaseT = t();
            if (sQLiteDatabaseT.update("apps", contentValues, "app_id = ?", new String[]{strM}) == 0 && sQLiteDatabaseT.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.a.zzay().zzd().zzb("Failed to insert/update app (got -1). appId", zzei.e(strM));
            }
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzc("Error storing app. appId", zzei.e(strM), e);
        }
    }

    @WorkerThread
    public final void f(d64 d64Var) {
        Preconditions.checkNotNull(d64Var);
        zzg();
        a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", d64Var.a);
        contentValues.put("name", d64Var.b);
        contentValues.put("lifetime_count", Long.valueOf(d64Var.c));
        contentValues.put("current_bundle_count", Long.valueOf(d64Var.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(d64Var.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(d64Var.g));
        contentValues.put("last_bundled_day", d64Var.h);
        contentValues.put("last_sampled_complex_event_id", d64Var.i);
        contentValues.put("last_sampling_rate", d64Var.j);
        contentValues.put("current_session_count", Long.valueOf(d64Var.e));
        Boolean bool = d64Var.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (t().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.a.zzay().zzd().zzb("Failed to insert/update event aggregates (got -1). appId", zzei.e(d64Var.a));
            }
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzc("Error storing event aggregates. appId", zzei.e(d64Var.a), e);
        }
    }

    @WorkerThread
    public final void g(String str, byte[] bArr, String str2) {
        Preconditions.checkNotEmpty(str);
        zzg();
        a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        try {
            if (t().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                this.a.zzay().zzd().zzb("Failed to update remote config (got 0). appId", zzei.e(str));
            }
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzc("Error storing remote config. appId", zzei.e(str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0049  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(com.google.android.gms.internal.measurement.zzfy r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.h(com.google.android.gms.internal.measurement.zzfy, boolean):boolean");
    }

    @VisibleForTesting
    public final boolean i() {
        Context contextZzau = this.a.zzau();
        this.a.zzf();
        return contextZzau.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean j(String str, Long l2, long j2, zzfo zzfoVar) {
        zzg();
        a();
        Preconditions.checkNotNull(zzfoVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l2);
        byte[] bArrZzbs = zzfoVar.zzbs();
        this.a.zzay().zzj().zzc("Saving complex main event, appId, data size", this.a.zzj().g(str), Integer.valueOf(bArrZzbs.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrZzbs);
        try {
            if (t().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.zzay().zzd().zzb("Failed to insert complex main event (got -1). appId", zzei.e(str));
            return false;
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzc("Error storing complex main event. appId", zzei.e(str), e);
            return false;
        }
    }

    @WorkerThread
    public final boolean k(zzab zzabVar) {
        Preconditions.checkNotNull(zzabVar);
        zzg();
        a();
        String str = zzabVar.zza;
        Preconditions.checkNotNull(str);
        if (A(str, zzabVar.zzc.zzb) == null) {
            long jP = p("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.a.zzf();
            if (jP >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzabVar.zzb);
        contentValues.put("name", zzabVar.zzc.zzb);
        n(contentValues, Preconditions.checkNotNull(zzabVar.zzc.zza()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(zzabVar.zze));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzabVar.zzf);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzabVar.zzh));
        contentValues.put("timed_out_event", this.a.zzv().G(zzabVar.zzg));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzabVar.zzd));
        contentValues.put("triggered_event", this.a.zzv().G(zzabVar.zzi));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzabVar.zzc.zzc));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzabVar.zzj));
        contentValues.put("expired_event", this.a.zzv().G(zzabVar.zzk));
        try {
            if (t().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                this.a.zzay().zzd().zzb("Failed to insert/update conditional user property (got -1)", zzei.e(str));
            }
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzc("Error storing conditional user property", zzei.e(str), e);
        }
        return true;
    }

    @WorkerThread
    public final boolean l(mo4 mo4Var) {
        Preconditions.checkNotNull(mo4Var);
        zzg();
        a();
        if (A(mo4Var.a, mo4Var.c) == null) {
            if (zzku.B(mo4Var.c)) {
                if (p("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{mo4Var.a}) >= this.a.zzf().zzf(mo4Var.a, zzdw.zzF, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(mo4Var.c)) {
                long jP = p("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{mo4Var.a, mo4Var.b});
                this.a.zzf();
                if (jP >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", mo4Var.a);
        contentValues.put("origin", mo4Var.b);
        contentValues.put("name", mo4Var.c);
        contentValues.put("set_timestamp", Long.valueOf(mo4Var.d));
        n(contentValues, mo4Var.e);
        try {
            if (t().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                this.a.zzay().zzd().zzb("Failed to insert/update user property (got -1). appId", zzei.e(mo4Var.a));
            }
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzc("Error storing user property. appId", zzei.e(mo4Var.a), e);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    public final void m(long j2, long j3, ko4 ko4Var) throws Throwable {
        ?? IsEmpty;
        String str;
        String string;
        int i2;
        char c;
        String str2;
        String[] strArr;
        Preconditions.checkNotNull(ko4Var);
        zzg();
        a();
        ?? r3 = 0;
        String string2 = null;
         = 0;
        ?? r32 = 0;
        try {
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseT = t();
                    IsEmpty = TextUtils.isEmpty(null);
                    try {
                        if (IsEmpty != 0) {
                            String[] strArr2 = j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)};
                            str = j3 != -1 ? "rowid <= ? and " : "";
                            StringBuilder sb = new StringBuilder(str.length() + 148);
                            sb.append("select app_id, metadata_fingerprint from raw_events where ");
                            sb.append(str);
                            sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                            Cursor cursorRawQuery = sQLiteDatabaseT.rawQuery(sb.toString(), strArr2);
                            if (!cursorRawQuery.moveToFirst()) {
                                cursorRawQuery.close();
                                return;
                            }
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                            IsEmpty = cursorRawQuery;
                        } else {
                            String[] strArr3 = j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null};
                            str = j3 != -1 ? " and rowid <= ?" : "";
                            StringBuilder sb2 = new StringBuilder(str.length() + 84);
                            sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                            sb2.append(str);
                            sb2.append(" order by rowid limit 1;");
                            Cursor cursorRawQuery2 = sQLiteDatabaseT.rawQuery(sb2.toString(), strArr3);
                            if (!cursorRawQuery2.moveToFirst()) {
                                cursorRawQuery2.close();
                                return;
                            } else {
                                string = cursorRawQuery2.getString(0);
                                cursorRawQuery2.close();
                                IsEmpty = cursorRawQuery2;
                            }
                        }
                        String str3 = string2;
                        r32 = IsEmpty;
                        String str4 = string;
                        try {
                            Cursor cursorQuery = sQLiteDatabaseT.query("raw_events_metadata", new String[]{TtmlNode.TAG_METADATA}, "app_id = ? and metadata_fingerprint = ?", new String[]{str3, str4}, null, null, "rowid", ExifInterface.GPS_MEASUREMENT_2D);
                            if (!cursorQuery.moveToFirst()) {
                                this.a.zzay().zzd().zzb("Raw event metadata record is missing. appId", zzei.e(str3));
                                cursorQuery.close();
                                return;
                            }
                            try {
                                zzfy zzfyVarZzaA = ((zzfx) zzkp.t(zzfy.zzu(), cursorQuery.getBlob(0))).zzaA();
                                if (cursorQuery.moveToNext()) {
                                    this.a.zzay().zzk().zzb("Get multiple raw event metadata records, expected one. appId", zzei.e(str3));
                                }
                                cursorQuery.close();
                                Preconditions.checkNotNull(zzfyVarZzaA);
                                ko4Var.a = zzfyVarZzaA;
                                if (j3 != -1) {
                                    str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    i2 = 1;
                                    c = 2;
                                    strArr = new String[]{str3, str4, String.valueOf(j3)};
                                } else {
                                    i2 = 1;
                                    c = 2;
                                    str2 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr = new String[]{str3, str4};
                                }
                                String[] strArr4 = new String[4];
                                strArr4[0] = "rowid";
                                strArr4[i2] = "name";
                                strArr4[c] = CrashlyticsController.FIREBASE_TIMESTAMP;
                                strArr4[3] = "data";
                                Cursor cursorQuery2 = sQLiteDatabaseT.query("raw_events", strArr4, str2, strArr, null, null, "rowid", null);
                                if (!cursorQuery2.moveToFirst()) {
                                    this.a.zzay().zzk().zzb("Raw event data disappeared while in transaction. appId", zzei.e(str3));
                                    cursorQuery2.close();
                                    return;
                                }
                                do {
                                    long j4 = cursorQuery2.getLong(0);
                                    try {
                                        zzfn zzfnVar = (zzfn) zzkp.t(zzfo.zze(), cursorQuery2.getBlob(3));
                                        zzfnVar.zzi(cursorQuery2.getString(i2));
                                        zzfnVar.zzm(cursorQuery2.getLong(2));
                                        if (!ko4Var.a(j4, zzfnVar.zzaA())) {
                                            cursorQuery2.close();
                                            return;
                                        }
                                    } catch (IOException e) {
                                        this.a.zzay().zzd().zzc("Data loss. Failed to merge raw event. appId", zzei.e(str3), e);
                                    }
                                } while (cursorQuery2.moveToNext());
                                cursorQuery2.close();
                            } catch (IOException e2) {
                                this.a.zzay().zzd().zzc("Data loss. Failed to merge raw event metadata. appId", zzei.e(str3), e2);
                                cursorQuery.close();
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            IsEmpty = r32;
                            r32 = str3;
                            this.a.zzay().zzd().zzc("Data loss. Error selecting raw event. appId", zzei.e(r32), e);
                            if (IsEmpty != 0) {
                                IsEmpty.close();
                            }
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                    }
                } catch (SQLiteException e5) {
                    e = e5;
                    IsEmpty = 0;
                }
            } catch (Throwable th) {
                th = th;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r3 = IsEmpty;
        }
    }

    @WorkerThread
    public final int o(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        a();
        try {
            return t().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.zzay().zzd().zzd("Error deleting conditional property", zzei.e(str), this.a.zzj().i(str2), e);
            return 0;
        }
    }

    @WorkerThread
    public final long p(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = t().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                this.a.zzay().zzd().zzc("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    public final long q(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = t().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                this.a.zzay().zzd().zzc("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final long r(String str) {
        long jQ;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty("first_open_count");
        zzg();
        a();
        SQLiteDatabase sQLiteDatabaseT = t();
        sQLiteDatabaseT.beginTransaction();
        long j2 = 0;
        try {
            try {
                jQ = q("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
            } finally {
                sQLiteDatabaseT.endTransaction();
            }
        } catch (SQLiteException e) {
            e = e;
        }
        if (jQ == -1) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("first_open_count", (Integer) 0);
            contentValues.put("previous_install_count", (Integer) 0);
            if (sQLiteDatabaseT.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                this.a.zzay().zzd().zzc("Failed to insert column (got -1). appId", zzei.e(str), "first_open_count");
                return -1L;
            }
            jQ = 0;
            this.a.zzay().zzd().zzd("Error inserting column. appId", zzei.e(str), "first_open_count", e);
            sQLiteDatabaseT.endTransaction();
            return j2;
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str);
            contentValues2.put("first_open_count", Long.valueOf(1 + jQ));
            if (sQLiteDatabaseT.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                this.a.zzay().zzd().zzc("Failed to update column (got 0). appId", zzei.e(str), "first_open_count");
                return -1L;
            }
            sQLiteDatabaseT.setTransactionSuccessful();
            return jQ;
        } catch (SQLiteException e2) {
            e = e2;
            j2 = jQ;
        }
    }

    public final long s(String str) {
        Preconditions.checkNotEmpty(str);
        return q("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    @VisibleForTesting
    @WorkerThread
    public final SQLiteDatabase t() {
        zzg();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e) {
            this.a.zzay().zzk().zzb("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00d6: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:44:0x00d6 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle u(java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.u(java.lang.String):android.os.Bundle");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x030c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:82:0x030c */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030f  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.ii4 v(java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.v(java.lang.String):ii4");
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0151: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:28:0x0151 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0154  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzab w(java.lang.String r34, java.lang.String r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.w(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzab");
    }

    @WorkerThread
    public final zzah x(long j2, String str, boolean z, boolean z2) {
        return y(j2, str, 1L, false, false, z, false, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0133  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzah y(long r23, java.lang.String r25, long r26, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.y(long, java.lang.String, long, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.measurement.internal.zzah");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.d64 z(java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.z(java.lang.String, java.lang.String):d64");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zzr() throws java.lang.Throwable {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.t()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            boolean r2 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L3a
            if (r2 == 0) goto L1a
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L3a
            r0.close()
            return r1
        L1a:
            r0.close()
            return r1
        L1e:
            r2 = move-exception
            goto L25
        L20:
            r0 = move-exception
            goto L3e
        L22:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L25:
            com.google.android.gms.measurement.internal.zzfs r3 = r6.a     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.measurement.internal.zzei r3 = r3.zzay()     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.measurement.internal.zzeg r3 = r3.zzd()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.zzb(r4, r2)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L39
            r0.close()
        L39:
            return r1
        L3a:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L3e:
            if (r1 == 0) goto L43
            r1.close()
        L43:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k54.zzr():java.lang.String");
    }

    @WorkerThread
    public final void zzw() {
        a();
        t().beginTransaction();
    }
}
