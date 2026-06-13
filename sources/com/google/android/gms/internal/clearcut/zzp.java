package com.google.android.gms.internal.clearcut;

import android.content.Context;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.clearcut.zzgw;
import com.google.android.gms.phenotype.Phenotype;
import defpackage.d50;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp implements ClearcutLogger.zza {
    public static final Charset b = Charset.forName("UTF-8");
    public static final zzao c;
    public static final zzao d;
    public static final ConcurrentHashMap<String, zzae<zzgw.zza>> e;
    public static final HashMap<String, zzae<String>> f;

    @VisibleForTesting
    public static Boolean g;

    @VisibleForTesting
    public static Long h;

    @VisibleForTesting
    public static final zzae<Boolean> i;
    public final Context a;

    static {
        zzao zzaoVarZzd = new zzao(Phenotype.getContentProviderUri("com.google.android.gms.clearcut.public")).zzc("gms:playlog:service:samplingrules_").zzd("LogSamplingRules__");
        c = zzaoVarZzd;
        d = new zzao(Phenotype.getContentProviderUri("com.google.android.gms.clearcut.public")).zzc("gms:playlog:service:sampling_").zzd("LogSampling__");
        e = new ConcurrentHashMap<>();
        f = new HashMap<>();
        g = null;
        h = null;
        i = zzaoVarZzd.zzc("enable_log_sampling_rules", false);
    }

    public zzp(Context context) {
        this.a = context;
        if (context != null) {
            zzae.maybeInit(context);
        }
    }

    @VisibleForTesting
    public static long a(String str, long j) {
        if (str == null || str.isEmpty()) {
            return zzk.zza(ByteBuffer.allocate(8).putLong(j).array());
        }
        byte[] bytes = str.getBytes(b);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 8);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.putLong(j);
        return zzk.zza(byteBufferAllocate.array());
    }

    @VisibleForTesting
    public static boolean b(long j, long j2, long j3) {
        if (j2 < 0 || j3 <= 0) {
            return true;
        }
        if (j < 0) {
            j = ((j & Long.MAX_VALUE) % j3) + (Long.MAX_VALUE % j3) + 1;
        }
        return j % j3 < j2;
    }

    public static boolean c(Context context) {
        if (g == null) {
            g = Boolean.valueOf(Wrappers.packageManager(context).checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return g.booleanValue();
    }

    @VisibleForTesting
    public static long d(Context context) {
        if (h == null) {
            if (context == null) {
                return 0L;
            }
            h = Long.valueOf(c(context) ? zzy.getLong(context.getContentResolver(), "android_id", 0L) : 0L);
        }
        return h.longValue();
    }

    @Override // com.google.android.gms.clearcut.ClearcutLogger.zza
    public final boolean zza(com.google.android.gms.clearcut.zze zzeVar) {
        List<zzgw.zza.zzb> listZzfs;
        zzae<zzgw.zza> zzaeVarPutIfAbsent;
        String str;
        String strSubstring;
        String str2;
        zzr zzrVar = zzeVar.zzag;
        String strValueOf = zzrVar.zzj;
        int i2 = zzrVar.zzk;
        zzha zzhaVar = zzeVar.zzaa;
        int i3 = 0;
        int i4 = zzhaVar != null ? zzhaVar.zzbji : 0;
        zzgw.zza.zzb zzbVarZzbh = null;
        if (i.get().booleanValue()) {
            if (strValueOf == null || strValueOf.isEmpty()) {
                strValueOf = i2 >= 0 ? String.valueOf(i2) : null;
            }
            if (strValueOf != null) {
                if (this.a == null) {
                    listZzfs = Collections.emptyList();
                } else {
                    ConcurrentHashMap<String, zzae<zzgw.zza>> concurrentHashMap = e;
                    zzae<zzgw.zza> zzaeVarZza = concurrentHashMap.get(strValueOf);
                    if (zzaeVarZza == null && (zzaeVarPutIfAbsent = concurrentHashMap.putIfAbsent(strValueOf, (zzaeVarZza = c.zza(strValueOf, zzgw.zza.zzft(), d50.c)))) != null) {
                        zzaeVarZza = zzaeVarPutIfAbsent;
                    }
                    listZzfs = zzaeVarZza.get().zzfs();
                }
                for (zzgw.zza.zzb zzbVar : listZzfs) {
                    if (!zzbVar.zzfv() || zzbVar.getEventCode() == 0 || zzbVar.getEventCode() == i4) {
                        if (!b(a(zzbVar.zzfw(), d(this.a)), zzbVar.zzfx(), zzbVar.zzfy())) {
                            return false;
                        }
                    }
                }
            }
        } else {
            if (strValueOf == null || strValueOf.isEmpty()) {
                strValueOf = i2 >= 0 ? String.valueOf(i2) : null;
            }
            if (strValueOf != null) {
                Context context = this.a;
                if (context == null || !c(context)) {
                    str = null;
                } else {
                    HashMap<String, zzae<String>> map = f;
                    zzae<String> zzaeVarZza2 = map.get(strValueOf);
                    if (zzaeVarZza2 == null) {
                        zzaeVarZza2 = d.zza(strValueOf, null);
                        map.put(strValueOf, zzaeVarZza2);
                    }
                    str = zzaeVarZza2.get();
                }
                if (str != null) {
                    int iIndexOf = str.indexOf(44);
                    if (iIndexOf >= 0) {
                        strSubstring = str.substring(0, iIndexOf);
                        i3 = iIndexOf + 1;
                    } else {
                        strSubstring = "";
                    }
                    int iIndexOf2 = str.indexOf(47, i3);
                    if (iIndexOf2 > 0) {
                        try {
                            long j = Long.parseLong(str.substring(i3, iIndexOf2));
                            long j2 = Long.parseLong(str.substring(iIndexOf2 + 1));
                            if (j >= 0 && j2 >= 0) {
                                zzbVarZzbh = zzgw.zza.zzb.zzfz().zzn(strSubstring).zzr(j).zzs(j2).zzbh();
                            }
                        } catch (NumberFormatException unused) {
                            if (str.length() != 0) {
                                str2 = "parseLong() failed while parsing: ";
                                str2.concat(str);
                            }
                        }
                    } else if (str.length() != 0) {
                        str2 = "Failed to parse the rule: ";
                        str2.concat(str);
                    }
                }
                if (zzbVarZzbh != null) {
                    return b(a(zzbVarZzbh.zzfw(), d(this.a)), zzbVarZzbh.zzfx(), zzbVarZzbh.zzfy());
                }
            }
        }
        return true;
    }
}
