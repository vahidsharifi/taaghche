package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzeq;
import com.google.android.gms.internal.measurement.zzex;
import com.google.android.gms.internal.measurement.zzfm;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzgg;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzlf;
import com.google.firebase.crashlytics.CrashlyticsAnalyticsListener;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.go4;
import defpackage.p12;
import defpackage.s6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzkp extends go4 {
    public zzkp(zzkn zzknVar) {
        super(zzknVar);
    }

    public static boolean C(List<Long> list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
        }
        return false;
    }

    public static boolean E(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static final void c(zzfn zzfnVar, String str, Object obj) {
        List<com.google.android.gms.internal.measurement.zzfs> listZzp = zzfnVar.zzp();
        int i = 0;
        while (true) {
            if (i >= listZzp.size()) {
                i = -1;
                break;
            } else if (str.equals(listZzp.get(i).zzg())) {
                break;
            } else {
                i++;
            }
        }
        zzfr zzfrVarZze = com.google.android.gms.internal.measurement.zzfs.zze();
        zzfrVarZze.zzj(str);
        if (obj instanceof Long) {
            zzfrVarZze.zzi(((Long) obj).longValue());
        } else if (obj instanceof String) {
            zzfrVarZze.zzk((String) obj);
        } else if (obj instanceof Double) {
            zzfrVarZze.zzh(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            zzfrVarZze.zzb(w((Bundle[]) obj));
        }
        if (i >= 0) {
            zzfnVar.zzj(i, zzfrVarZze);
        } else {
            zzfnVar.zze(zzfrVarZze);
        }
    }

    @WorkerThread
    public static final boolean d(zzat zzatVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzatVar);
        Preconditions.checkNotNull(zzpVar);
        return (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true;
    }

    public static final com.google.android.gms.internal.measurement.zzfs e(zzfo zzfoVar, String str) {
        for (com.google.android.gms.internal.measurement.zzfs zzfsVar : zzfoVar.zzi()) {
            if (zzfsVar.zzg().equals(str)) {
                return zzfsVar;
            }
        }
        return null;
    }

    public static final Object f(zzfo zzfoVar, String str) {
        com.google.android.gms.internal.measurement.zzfs zzfsVarE = e(zzfoVar, str);
        if (zzfsVarE == null) {
            return null;
        }
        if (zzfsVarE.zzy()) {
            return zzfsVarE.zzh();
        }
        if (zzfsVarE.zzw()) {
            return Long.valueOf(zzfsVarE.zzd());
        }
        if (zzfsVarE.zzu()) {
            return Double.valueOf(zzfsVarE.zza());
        }
        if (zzfsVarE.zzc() <= 0) {
            return null;
        }
        List<com.google.android.gms.internal.measurement.zzfs> listZzi = zzfsVarE.zzi();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.internal.measurement.zzfs zzfsVar : listZzi) {
            if (zzfsVar != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.zzfs zzfsVar2 : zzfsVar.zzi()) {
                    if (zzfsVar2.zzy()) {
                        bundle.putString(zzfsVar2.zzg(), zzfsVar2.zzh());
                    } else if (zzfsVar2.zzw()) {
                        bundle.putLong(zzfsVar2.zzg(), zzfsVar2.zzd());
                    } else if (zzfsVar2.zzu()) {
                        bundle.putDouble(zzfsVar2.zzg(), zzfsVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final String j(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static final void k(StringBuilder sb, String str, zzgd zzgdVar) {
        if (zzgdVar == null) {
            return;
        }
        i(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (zzgdVar.zzb() != 0) {
            i(sb, 4);
            sb.append("results: ");
            int i = 0;
            for (Long l : zzgdVar.zzk()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (zzgdVar.zzd() != 0) {
            i(sb, 4);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : zzgdVar.zzn()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (zzgdVar.zza() != 0) {
            i(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (zzfm zzfmVar : zzgdVar.zzj()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(zzfmVar.zzh() ? Integer.valueOf(zzfmVar.zza()) : null);
                sb.append(":");
                sb.append(zzfmVar.zzg() ? Long.valueOf(zzfmVar.zzb()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (zzgdVar.zzc() != 0) {
            i(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (zzgf zzgfVar : zzgdVar.zzm()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(zzgfVar.zzi() ? Integer.valueOf(zzgfVar.zzb()) : null);
                sb.append(": [");
                Iterator<Long> it = zzgfVar.zzf().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append("]");
                i7 = i8;
            }
            sb.append("}\n");
        }
        i(sb, 3);
        sb.append("}\n");
    }

    public static final void l(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        i(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void m(StringBuilder sb, int i, String str, zzeq zzeqVar) {
        if (zzeqVar == null) {
            return;
        }
        i(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzeqVar.zzg()) {
            int iZzm = zzeqVar.zzm();
            l(sb, i, "comparison_type", iZzm != 1 ? iZzm != 2 ? iZzm != 3 ? iZzm != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (zzeqVar.zzi()) {
            l(sb, i, "match_as_float", Boolean.valueOf(zzeqVar.zzf()));
        }
        if (zzeqVar.zzh()) {
            l(sb, i, "comparison_value", zzeqVar.zzc());
        }
        if (zzeqVar.zzk()) {
            l(sb, i, "min_comparison_value", zzeqVar.zze());
        }
        if (zzeqVar.zzj()) {
            l(sb, i, "max_comparison_value", zzeqVar.zzd());
        }
        i(sb, i);
        sb.append("}\n");
    }

    public static int n(zzfx zzfxVar, String str) {
        for (int i = 0; i < zzfxVar.zzb(); i++) {
            if (str.equals(zzfxVar.zzak(i).zzf())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle p(Map<String, Object> map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(p((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArrayList(str, arrayList2);
            }
        }
        return bundle;
    }

    public static zzat r(com.google.android.gms.internal.measurement.zzaa zzaaVar) {
        Object obj;
        Bundle bundleP = p(zzaaVar.zze(), true);
        String string = (!bundleP.containsKey(CrashlyticsAnalyticsListener.EVENT_ORIGIN_KEY) || (obj = bundleP.get(CrashlyticsAnalyticsListener.EVENT_ORIGIN_KEY)) == null) ? SettingsJsonConstants.APP_KEY : obj.toString();
        String strZzb = zzgp.zzb(zzaaVar.zzd());
        if (strZzb == null) {
            strZzb = zzaaVar.zzd();
        }
        return new zzat(strZzb, new zzar(bundleP), string, zzaaVar.zza());
    }

    public static <Builder extends zzlf> Builder t(Builder builder, byte[] bArr) {
        com.google.android.gms.internal.measurement.zzjl zzjlVarZzb = com.google.android.gms.internal.measurement.zzjl.zzb();
        return zzjlVarZzb != null ? (Builder) builder.zzaw(bArr, zzjlVarZzb) : (Builder) builder.zzav(bArr);
    }

    public static List<com.google.android.gms.internal.measurement.zzfs> w(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                zzfr zzfrVarZze = com.google.android.gms.internal.measurement.zzfs.zze();
                for (String str : bundle.keySet()) {
                    zzfr zzfrVarZze2 = com.google.android.gms.internal.measurement.zzfs.zze();
                    zzfrVarZze2.zzj(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        zzfrVarZze2.zzi(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        zzfrVarZze2.zzk((String) obj);
                    } else if (obj instanceof Double) {
                        zzfrVarZze2.zzh(((Double) obj).doubleValue());
                    }
                    zzfrVarZze.zzc(zzfrVarZze2);
                }
                if (zzfrVarZze.zza() > 0) {
                    arrayList.add(zzfrVarZze.zzaA());
                }
            }
        }
        return arrayList;
    }

    public static List<Long> y(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static Map<String, Object> z(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if ((obj instanceof Bundle[]) || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (obj instanceof Parcelable[]) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(z((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(z((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(z((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public final void A(zzfr zzfrVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzfrVar.zzg();
        zzfrVar.zze();
        zzfrVar.zzd();
        zzfrVar.zzf();
        if (obj instanceof String) {
            zzfrVar.zzk((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzfrVar.zzi(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzfrVar.zzh(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            zzfrVar.zzb(w((Bundle[]) obj));
        } else {
            this.a.zzay().zzd().zzb("Ignoring invalid (type) event param value", obj);
        }
    }

    public final void B(zzgg zzggVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzggVar.zzc();
        zzggVar.zzb();
        zzggVar.zza();
        if (obj instanceof String) {
            zzggVar.zzh((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzggVar.zze(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzggVar.zzd(((Double) obj).doubleValue());
        } else {
            this.a.zzay().zzd().zzb("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final boolean D(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.a.zzav().currentTimeMillis() - j) > j2;
    }

    public final byte[] F(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.a.zzay().zzd().zzb("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // defpackage.go4
    public final void b() {
    }

    public final void g(StringBuilder sb, int i, List<com.google.android.gms.internal.measurement.zzfs> list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        for (com.google.android.gms.internal.measurement.zzfs zzfsVar : list) {
            if (zzfsVar != null) {
                i(sb, i2);
                sb.append("param {\n");
                l(sb, i2, "name", zzfsVar.zzx() ? this.a.zzj().h(zzfsVar.zzg()) : null);
                l(sb, i2, "string_value", zzfsVar.zzy() ? zzfsVar.zzh() : null);
                l(sb, i2, "int_value", zzfsVar.zzw() ? Long.valueOf(zzfsVar.zzd()) : null);
                l(sb, i2, "double_value", zzfsVar.zzu() ? Double.valueOf(zzfsVar.zza()) : null);
                if (zzfsVar.zzc() > 0) {
                    g(sb, i2, zzfsVar.zzi());
                }
                i(sb, i2);
                sb.append("}\n");
            }
        }
    }

    public final void h(StringBuilder sb, int i, com.google.android.gms.internal.measurement.zzel zzelVar) {
        String str;
        if (zzelVar == null) {
            return;
        }
        i(sb, i);
        sb.append("filter {\n");
        if (zzelVar.zzh()) {
            l(sb, i, "complement", Boolean.valueOf(zzelVar.zzg()));
        }
        if (zzelVar.zzj()) {
            l(sb, i, "param_name", this.a.zzj().h(zzelVar.zze()));
        }
        if (zzelVar.zzk()) {
            int i2 = i + 1;
            zzex zzexVarZzd = zzelVar.zzd();
            if (zzexVarZzd != null) {
                i(sb, i2);
                sb.append("string_filter {\n");
                if (zzexVarZzd.zzi()) {
                    switch (zzexVarZzd.zzj()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    l(sb, i2, "match_type", str);
                }
                if (zzexVarZzd.zzh()) {
                    l(sb, i2, "expression", zzexVarZzd.zzd());
                }
                if (zzexVarZzd.zzg()) {
                    l(sb, i2, "case_sensitive", Boolean.valueOf(zzexVarZzd.zzf()));
                }
                if (zzexVarZzd.zza() > 0) {
                    i(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str2 : zzexVarZzd.zze()) {
                        i(sb, i2 + 2);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                i(sb, i2);
                sb.append("}\n");
            }
        }
        if (zzelVar.zzi()) {
            m(sb, i + 1, "number_filter", zzelVar.zzc());
        }
        i(sb, i);
        sb.append("}\n");
    }

    @WorkerThread
    public final long o(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        this.a.zzv().zzg();
        MessageDigest messageDigestG = zzku.g();
        if (messageDigestG != null) {
            return zzku.Q(messageDigestG.digest(bArr));
        }
        s6.e(this.a, "Failed to get MD5");
        return 0L;
    }

    public final <T extends Parcelable> T q(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            this.a.zzay().zzd().zza("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final zzfo s(zzao zzaoVar) {
        zzfn zzfnVarZze = zzfo.zze();
        zzfnVarZze.zzl(zzaoVar.e);
        for (String str : zzaoVar.f.a.keySet()) {
            zzfr zzfrVarZze = com.google.android.gms.internal.measurement.zzfs.zze();
            zzfrVarZze.zzj(str);
            Object objB0 = zzaoVar.f.b0(str);
            Preconditions.checkNotNull(objB0);
            A(zzfrVarZze, objB0);
            zzfnVarZze.zze(zzfrVarZze);
        }
        return zzfnVarZze.zzaA();
    }

    public final String u(zzfw zzfwVar) {
        if (zzfwVar == null) {
            return "";
        }
        StringBuilder sbA = p12.a("\nbatch {\n");
        for (zzfy zzfyVar : zzfwVar.zzd()) {
            if (zzfyVar != null) {
                i(sbA, 1);
                sbA.append("bundle {\n");
                if (zzfyVar.zzbh()) {
                    l(sbA, 1, "protocol_version", Integer.valueOf(zzfyVar.zzd()));
                }
                l(sbA, 1, "platform", zzfyVar.zzK());
                if (zzfyVar.zzbd()) {
                    l(sbA, 1, "gmp_version", Long.valueOf(zzfyVar.zzn()));
                }
                if (zzfyVar.zzbn()) {
                    l(sbA, 1, "uploading_gmp_version", Long.valueOf(zzfyVar.zzs()));
                }
                if (zzfyVar.zzbb()) {
                    l(sbA, 1, "dynamite_version", Long.valueOf(zzfyVar.zzk()));
                }
                if (zzfyVar.zzaY()) {
                    l(sbA, 1, "config_version", Long.valueOf(zzfyVar.zzi()));
                }
                l(sbA, 1, "gmp_app_id", zzfyVar.zzH());
                l(sbA, 1, "admob_app_id", zzfyVar.zzx());
                l(sbA, 1, "app_id", zzfyVar.zzy());
                l(sbA, 1, "app_version", zzfyVar.zzB());
                if (zzfyVar.zzaW()) {
                    l(sbA, 1, "app_version_major", Integer.valueOf(zzfyVar.zza()));
                }
                l(sbA, 1, "firebase_instance_id", zzfyVar.zzF());
                if (zzfyVar.zzba()) {
                    l(sbA, 1, "dev_cert_hash", Long.valueOf(zzfyVar.zzj()));
                }
                l(sbA, 1, "app_store", zzfyVar.zzA());
                if (zzfyVar.zzbm()) {
                    l(sbA, 1, "upload_timestamp_millis", Long.valueOf(zzfyVar.zzr()));
                }
                if (zzfyVar.zzbk()) {
                    l(sbA, 1, "start_timestamp_millis", Long.valueOf(zzfyVar.zzq()));
                }
                if (zzfyVar.zzbc()) {
                    l(sbA, 1, "end_timestamp_millis", Long.valueOf(zzfyVar.zzm()));
                }
                if (zzfyVar.zzbg()) {
                    l(sbA, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzfyVar.zzp()));
                }
                if (zzfyVar.zzbf()) {
                    l(sbA, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzfyVar.zzo()));
                }
                l(sbA, 1, "app_instance_id", zzfyVar.zzz());
                l(sbA, 1, "resettable_device_id", zzfyVar.zzL());
                l(sbA, 1, "ds_id", zzfyVar.zzE());
                if (zzfyVar.zzbe()) {
                    l(sbA, 1, "limited_ad_tracking", Boolean.valueOf(zzfyVar.zzaT()));
                }
                l(sbA, 1, "os_version", zzfyVar.zzJ());
                l(sbA, 1, "device_model", zzfyVar.zzD());
                l(sbA, 1, "user_default_language", zzfyVar.zzM());
                if (zzfyVar.zzbl()) {
                    l(sbA, 1, "time_zone_offset_minutes", Integer.valueOf(zzfyVar.zzf()));
                }
                if (zzfyVar.zzaX()) {
                    l(sbA, 1, "bundle_sequential_index", Integer.valueOf(zzfyVar.zzb()));
                }
                if (zzfyVar.zzbj()) {
                    l(sbA, 1, "service_upload", Boolean.valueOf(zzfyVar.zzaU()));
                }
                l(sbA, 1, "health_monitor", zzfyVar.zzI());
                if (!this.a.zzf().zzs(null, zzdw.zzan) && zzfyVar.zzaV() && zzfyVar.zzh() != 0) {
                    l(sbA, 1, "android_id", Long.valueOf(zzfyVar.zzh()));
                }
                if (zzfyVar.zzbi()) {
                    l(sbA, 1, "retry_counter", Integer.valueOf(zzfyVar.zze()));
                }
                if (zzfyVar.zzaZ()) {
                    l(sbA, 1, "consent_signals", zzfyVar.zzC());
                }
                List<zzgh> listZzP = zzfyVar.zzP();
                if (listZzP != null) {
                    for (zzgh zzghVar : listZzP) {
                        if (zzghVar != null) {
                            i(sbA, 2);
                            sbA.append("user_property {\n");
                            l(sbA, 2, "set_timestamp_millis", zzghVar.zzs() ? Long.valueOf(zzghVar.zzc()) : null);
                            l(sbA, 2, "name", this.a.zzj().i(zzghVar.zzf()));
                            l(sbA, 2, "string_value", zzghVar.zzg());
                            l(sbA, 2, "int_value", zzghVar.zzr() ? Long.valueOf(zzghVar.zzb()) : null);
                            l(sbA, 2, "double_value", zzghVar.zzq() ? Double.valueOf(zzghVar.zza()) : null);
                            i(sbA, 2);
                            sbA.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.zzfk> listZzN = zzfyVar.zzN();
                if (listZzN != null) {
                    for (com.google.android.gms.internal.measurement.zzfk zzfkVar : listZzN) {
                        if (zzfkVar != null) {
                            i(sbA, 2);
                            sbA.append("audience_membership {\n");
                            if (zzfkVar.zzk()) {
                                l(sbA, 2, "audience_id", Integer.valueOf(zzfkVar.zza()));
                            }
                            if (zzfkVar.zzm()) {
                                l(sbA, 2, "new_audience", Boolean.valueOf(zzfkVar.zzj()));
                            }
                            k(sbA, "current_data", zzfkVar.zzd());
                            if (zzfkVar.zzn()) {
                                k(sbA, "previous_data", zzfkVar.zze());
                            }
                            i(sbA, 2);
                            sbA.append("}\n");
                        }
                    }
                }
                List<zzfo> listZzO = zzfyVar.zzO();
                if (listZzO != null) {
                    for (zzfo zzfoVar : listZzO) {
                        if (zzfoVar != null) {
                            i(sbA, 2);
                            sbA.append("event {\n");
                            l(sbA, 2, "name", this.a.zzj().g(zzfoVar.zzh()));
                            if (zzfoVar.zzu()) {
                                l(sbA, 2, "timestamp_millis", Long.valueOf(zzfoVar.zzd()));
                            }
                            if (zzfoVar.zzt()) {
                                l(sbA, 2, "previous_timestamp_millis", Long.valueOf(zzfoVar.zzc()));
                            }
                            if (zzfoVar.zzs()) {
                                l(sbA, 2, "count", Integer.valueOf(zzfoVar.zza()));
                            }
                            if (zzfoVar.zzb() != 0) {
                                g(sbA, 2, zzfoVar.zzi());
                            }
                            i(sbA, 2);
                            sbA.append("}\n");
                        }
                    }
                }
                i(sbA, 1);
                sbA.append("}\n");
            }
        }
        sbA.append("}\n");
        return sbA.toString();
    }

    public final String v(com.google.android.gms.internal.measurement.zzes zzesVar) {
        StringBuilder sbA = p12.a("\nproperty_filter {\n");
        if (zzesVar.zzj()) {
            l(sbA, 0, "filter_id", Integer.valueOf(zzesVar.zza()));
        }
        l(sbA, 0, "property_name", this.a.zzj().i(zzesVar.zze()));
        String strJ = j(zzesVar.zzg(), zzesVar.zzh(), zzesVar.zzi());
        if (!strJ.isEmpty()) {
            l(sbA, 0, "filter_type", strJ);
        }
        h(sbA, 1, zzesVar.zzb());
        sbA.append("}\n");
        return sbA.toString();
    }

    public final List<Long> x(List<Long> list, List<Integer> list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                this.a.zzay().zzk().zzb("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.a.zzay().zzk().zzc("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & ((1 << (num.intValue() % 64)) ^ (-1))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }
}
