package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import defpackage.i74;
import defpackage.ke4;
import defpackage.ne4;
import defpackage.oe4;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgw {

    public static final class zza extends zzcg<zza, C0074zza> implements zzdq {
        private static volatile zzdz<zza> zzbg;
        private static final zza zzbir;
        private zzcn<zzb> zzbiq = ne4.c;

        /* JADX INFO: renamed from: com.google.android.gms.internal.clearcut.zzgw$zza$zza, reason: collision with other inner class name */
        public static final class C0074zza extends zzcg.zza<zza, C0074zza> implements zzdq {
            public C0074zza() {
                super(zza.zzbir);
            }
        }

        public static final class zzb extends zzcg<zzb, C0075zza> implements zzdq {
            private static volatile zzdz<zzb> zzbg;
            private static final zzb zzbiv;
            private int zzbb;
            private String zzbis = "";
            private long zzbit;
            private long zzbiu;
            private int zzya;

            /* JADX INFO: renamed from: com.google.android.gms.internal.clearcut.zzgw$zza$zzb$zza, reason: collision with other inner class name */
            public static final class C0075zza extends zzcg.zza<zzb, C0075zza> implements zzdq {
                public C0075zza() {
                    super(zzb.zzbiv);
                }

                public final C0075zza zzn(String str) {
                    c();
                    zzb.h((zzb) this.b, str);
                    return this;
                }

                public final C0075zza zzr(long j) {
                    c();
                    zzb.g((zzb) this.b, j);
                    return this;
                }

                public final C0075zza zzs(long j) {
                    c();
                    zzb.i((zzb) this.b, j);
                    return this;
                }
            }

            static {
                zzb zzbVar = new zzb();
                zzbiv = zzbVar;
                zzcg.e(zzb.class, zzbVar);
            }

            public static void g(zzb zzbVar, long j) {
                zzbVar.zzbb |= 4;
                zzbVar.zzbit = j;
            }

            public static void h(zzb zzbVar, String str) {
                zzbVar.getClass();
                str.getClass();
                zzbVar.zzbb |= 2;
                zzbVar.zzbis = str;
            }

            public static void i(zzb zzbVar, long j) {
                zzbVar.zzbb |= 8;
                zzbVar.zzbiu = j;
            }

            public static C0075zza zzfz() {
                return (C0075zza) ((zzcg.zza) zzbiv.c(zzcg.zzg.zzkh, null));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v12 */
            /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.clearcut.zzcg$zzb, com.google.android.gms.internal.clearcut.zzdz<com.google.android.gms.internal.clearcut.zzgw$zza$zzb>] */
            /* JADX WARN: Type inference failed for: r3v17 */
            /* JADX WARN: Type inference failed for: r3v18 */
            @Override // com.google.android.gms.internal.clearcut.zzcg
            public final Object c(int i, Object obj) {
                ?? r3;
                switch (a0.a[i - 1]) {
                    case 1:
                        return new zzb();
                    case 2:
                        return new C0075zza();
                    case 3:
                        return new oe4(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
                    case 4:
                        return zzbiv;
                    case 5:
                        zzdz<zzb> zzdzVar = zzbg;
                        Object obj2 = zzdzVar;
                        if (zzdzVar == null) {
                            synchronized (zzb.class) {
                                zzdz<zzb> zzdzVar2 = zzbg;
                                r3 = zzdzVar2;
                                if (zzdzVar2 == null) {
                                    ?? zzbVar = new zzcg.zzb(zzbiv);
                                    zzbg = zzbVar;
                                    r3 = zzbVar;
                                }
                                break;
                            }
                            obj2 = r3;
                        }
                        return obj2;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            public final int getEventCode() {
                return this.zzya;
            }

            public final boolean zzfv() {
                return (this.zzbb & 1) == 1;
            }

            public final String zzfw() {
                return this.zzbis;
            }

            public final long zzfx() {
                return this.zzbit;
            }

            public final long zzfy() {
                return this.zzbiu;
            }
        }

        static {
            zza zzaVar = new zza();
            zzbir = zzaVar;
            zzcg.e(zza.class, zzaVar);
        }

        public static zza zzft() {
            return zzbir;
        }

        public static zza zzi(byte[] bArr) throws zzco {
            zzcg zzcgVar = (zzcg) zzbir.c(zzcg.zzg.zzkg, null);
            try {
                ke4 ke4Var = ke4.c;
                ke4Var.b(zzcgVar).g(zzcgVar, bArr, 0, bArr.length, new i74());
                ke4Var.a(zzcgVar.getClass()).e(zzcgVar);
                if (zzcgVar.zzex != 0) {
                    throw new RuntimeException();
                }
                byte bByteValue = ((Byte) zzcgVar.c(zzcg.zzg.zzkd, null)).byteValue();
                boolean zI = true;
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        zI = false;
                    } else {
                        zI = ke4Var.a(zzcgVar.getClass()).i(zzcgVar);
                        zzcgVar.c(zzcg.zzg.zzke, zI ? zzcgVar : null);
                    }
                }
                if (zI) {
                    return (zza) zzcgVar;
                }
                throw new zzco(new zzew(zzcgVar).getMessage()).zzg(zzcgVar);
            } catch (IOException e) {
                if (e.getCause() instanceof zzco) {
                    throw ((zzco) e.getCause());
                }
                throw new zzco(e.getMessage()).zzg(zzcgVar);
            } catch (IndexOutOfBoundsException unused) {
                throw zzco.a().zzg(zzcgVar);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.clearcut.zzcg$zzb, com.google.android.gms.internal.clearcut.zzdz<com.google.android.gms.internal.clearcut.zzgw$zza>] */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18 */
        @Override // com.google.android.gms.internal.clearcut.zzcg
        public final Object c(int i, Object obj) {
            ?? r3;
            switch (a0.a[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0074zza();
                case 3:
                    return new oe4(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", zzb.class});
                case 4:
                    return zzbir;
                case 5:
                    zzdz<zza> zzdzVar = zzbg;
                    Object obj2 = zzdzVar;
                    if (zzdzVar == null) {
                        synchronized (zza.class) {
                            zzdz<zza> zzdzVar2 = zzbg;
                            r3 = zzdzVar2;
                            if (zzdzVar2 == null) {
                                ?? zzbVar = new zzcg.zzb(zzbir);
                                zzbg = zzbVar;
                                r3 = zzbVar;
                            }
                            break;
                        }
                        obj2 = r3;
                    }
                    return obj2;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final List<zzb> zzfs() {
            return this.zzbiq;
        }
    }
}
