package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.internal.clearcut.zzcg.zza;
import defpackage.e94;
import defpackage.k84;
import defpackage.ke4;
import defpackage.te4;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcg<MessageType extends zzcg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzas<MessageType, BuilderType> {
    public static final /* synthetic */ int a = 0;
    private static Map<Object, zzcg<?, ?>> zzjr = new ConcurrentHashMap();
    public zzey zzjp = zzey.zzea();
    private int zzjq = -1;

    public static final class a implements zzca<a> {
        public final zzfl a;

        public a(zzfl zzflVar) {
            this.a = zzflVar;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            ((a) obj).getClass();
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzdp zza(zzdp zzdpVar, zzdo zzdoVar) {
            return ((zza) zzdpVar).b((zzcg) zzdoVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzdv zza(zzdv zzdvVar, zzdv zzdvVar2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzfl zzau() {
            return this.a;
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final zzfq zzav() {
            return this.a.zzek();
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final boolean zzaw() {
            return false;
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final boolean zzax() {
            return false;
        }

        @Override // com.google.android.gms.internal.clearcut.zzca
        public final int zzc() {
            return 66321687;
        }
    }

    public static abstract class zza<MessageType extends zzcg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzat<MessageType, BuilderType> {
        public final MessageType a;
        public MessageType b;
        public boolean c = false;

        public zza(MessageType messagetype) {
            this.a = messagetype;
            this.b = (MessageType) messagetype.c(zzg.zzkg, null);
        }

        public void c() {
            if (this.c) {
                MessageType messagetype = (MessageType) this.b.c(zzg.zzkg, null);
                MessageType messagetype2 = this.b;
                ke4 ke4Var = ke4.c;
                ke4Var.getClass();
                ke4Var.a(messagetype.getClass()).d(messagetype, messagetype2);
                this.b = messagetype;
                this.c = false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.clearcut.zzat
        public /* synthetic */ Object clone() {
            zza zzaVar = (zza) this.a.c(zzg.zzkh, null);
            zzaVar.b((zzcg) zzbi());
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.clearcut.zzdq
        public final boolean isInitialized() {
            MessageType messagetype = this.b;
            int i = zzcg.a;
            byte bByteValue = ((Byte) messagetype.c(zzg.zzkd, null)).byteValue();
            if (bByteValue == 1) {
                return true;
            }
            if (bByteValue == 0) {
                return false;
            }
            ke4 ke4Var = ke4.c;
            ke4Var.getClass();
            return ke4Var.a(messagetype.getClass()).i(messagetype);
        }

        @Override // com.google.android.gms.internal.clearcut.zzat
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public final BuilderType b(MessageType messagetype) {
            c();
            MessageType messagetype2 = this.b;
            ke4 ke4Var = ke4.c;
            ke4Var.getClass();
            ke4Var.a(messagetype2.getClass()).d(messagetype2, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.clearcut.zzdq
        public final /* synthetic */ zzdo zzbe() {
            return this.a;
        }

        @Override // com.google.android.gms.internal.clearcut.zzdp
        /* JADX INFO: renamed from: zzbg, reason: merged with bridge method [inline-methods] */
        public MessageType zzbi() {
            if (this.c) {
                return this.b;
            }
            MessageType messagetype = this.b;
            ke4.c.b(messagetype).e(messagetype);
            this.c = true;
            return this.b;
        }

        public final MessageType zzbh() {
            MessageType messagetype = (MessageType) zzbi();
            byte bByteValue = ((Byte) messagetype.c(zzg.zzkd, null)).byteValue();
            boolean zI = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zI = false;
                } else {
                    ke4 ke4Var = ke4.c;
                    ke4Var.getClass();
                    zI = ke4Var.a(messagetype.getClass()).i(messagetype);
                    messagetype.c(zzg.zzke, zI ? messagetype : null);
                }
            }
            if (zI) {
                return messagetype;
            }
            throw new zzew(messagetype);
        }

        @Override // com.google.android.gms.internal.clearcut.zzdp
        public final zzdo zzbj() {
            zzcg zzcgVar = (zzcg) zzbi();
            byte bByteValue = ((Byte) zzcgVar.c(zzg.zzkd, null)).byteValue();
            boolean zI = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zI = false;
                } else {
                    ke4 ke4Var = ke4.c;
                    ke4Var.getClass();
                    zI = ke4Var.a(zzcgVar.getClass()).i(zzcgVar);
                    zzcgVar.c(zzg.zzke, zI ? zzcgVar : null);
                }
            }
            if (zI) {
                return zzcgVar;
            }
            throw new zzew(zzcgVar);
        }

        @Override // com.google.android.gms.internal.clearcut.zzat
        /* JADX INFO: renamed from: zzt */
        public final /* synthetic */ zzat clone() {
            return (zza) clone();
        }
    }

    public static class zzb<T extends zzcg<T, ?>> extends zzau<T> {
        public zzb(T t) {
        }
    }

    public static abstract class zzc<MessageType extends zzd<MessageType, BuilderType>, BuilderType extends zzc<MessageType, BuilderType>> extends zza<MessageType, BuilderType> implements zzdq {
        public zzc(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.clearcut.zzcg.zza
        public final void c() {
            if (this.c) {
                super.c();
                MessageType messagetype = this.b;
                ((zzd) messagetype).zzjv = (e94) ((zzd) messagetype).zzjv.clone();
            }
        }

        @Override // com.google.android.gms.internal.clearcut.zzcg.zza
        /* JADX INFO: renamed from: zzbg */
        public final /* synthetic */ zzcg zzbi() {
            return (zzd) zzbi();
        }

        @Override // com.google.android.gms.internal.clearcut.zzcg.zza, com.google.android.gms.internal.clearcut.zzdp
        public final /* synthetic */ zzdo zzbi() {
            MessageType messagetype;
            if (this.c) {
                messagetype = this.b;
            } else {
                ((zzd) this.b).zzjv.m();
                messagetype = (MessageType) super.zzbi();
            }
            return messagetype;
        }
    }

    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType extends zzc<MessageType, BuilderType>> extends zzcg<MessageType, BuilderType> implements zzdq {
        public e94<a> zzjv = e94.d;
    }

    public static class zzf<ContainingType extends zzdo, Type> extends zzbr<ContainingType, Type> {
        public final ContainingType a;
        public final Type b;
        public final zzdo c;

        /* JADX WARN: Multi-variable type inference failed */
        public zzf(zzdo zzdoVar, Object obj, zzdo zzdoVar2, a aVar) {
            if (zzdoVar == 0) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (aVar.a == zzfl.zzqm && zzdoVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.a = zzdoVar;
            this.b = obj;
            this.c = zzdoVar2;
        }
    }

    public enum zzg {
        public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzkd = 1;
        public static final int zzke = 2;
        public static final int zzkf = 3;
        public static final int zzkg = 4;
        public static final int zzkh = 5;
        public static final int zzki = 6;
        public static final int zzkj = 7;
        public static final int zzkl = 1;
        public static final int zzkm = 2;
        public static final int zzko = 1;
        public static final int zzkp = 2;

        public static int[] values$50KLMJ33DTMIUPRFDTJMOP9FE1P6UT3FC9QMCBQ7CLN6ASJ1EHIM8JB5EDPM2PR59HKN8P949LIN8Q3FCHA6UIBEEPNMMP9R0() {
            return (int[]) a.clone();
        }
    }

    public static Object d(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <T extends zzcg<?, ?>> void e(Class<T> cls, T t) {
        zzjr.put(cls, t);
    }

    public static <T extends zzcg<?, ?>> T f(Class<T> cls) {
        T t = (T) zzjr.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        String name = cls.getName();
        throw new IllegalStateException(name.length() != 0 ? "Unable to get default instance for: ".concat(name) : new String("Unable to get default instance for: "));
    }

    public static <ContainingType extends zzdo, Type> zzf<ContainingType, Type> zza(ContainingType containingtype, Type type, zzdo zzdoVar, zzck<?> zzckVar, int i, zzfl zzflVar, Class cls) {
        return new zzf<>(containingtype, type, zzdoVar, new a(zzflVar));
    }

    @Override // com.google.android.gms.internal.clearcut.zzas
    public final void a(int i) {
        this.zzjq = i;
    }

    @Override // com.google.android.gms.internal.clearcut.zzas
    public final int b() {
        return this.zzjq;
    }

    public abstract Object c(int i, Object obj);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((zzcg) c(zzg.zzki, null)).getClass().isInstance(obj)) {
            return false;
        }
        ke4 ke4Var = ke4.c;
        ke4Var.getClass();
        return ke4Var.a(getClass()).a(this, (zzcg) obj);
    }

    public int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        ke4 ke4Var = ke4.c;
        ke4Var.getClass();
        int iC = ke4Var.a(getClass()).c(this);
        this.zzex = iC;
        return iC;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdq
    public final boolean isInitialized() {
        byte bByteValue = ((Byte) c(zzg.zzkd, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        ke4 ke4Var = ke4.c;
        ke4Var.getClass();
        boolean zI = ke4Var.a(getClass()).i(this);
        c(zzg.zzke, zI ? this : null);
        return zI;
    }

    public String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        d.a(this, sb, 0);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final int zzas() {
        if (this.zzjq == -1) {
            ke4 ke4Var = ke4.c;
            ke4Var.getClass();
            this.zzjq = ke4Var.a(getClass()).f(this);
        }
        return this.zzjq;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final void zzb(zzbn zzbnVar) {
        te4 te4VarA = ke4.c.a(getClass());
        k84 k84Var = zzbnVar.a;
        if (k84Var == null) {
            k84Var = new k84(zzbnVar);
        }
        te4VarA.h(this, k84Var);
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final /* synthetic */ zzdp zzbc() {
        zza zzaVar = (zza) c(zzg.zzkh, null);
        zzaVar.b(this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final /* synthetic */ zzdp zzbd() {
        return (zza) c(zzg.zzkh, null);
    }

    @Override // com.google.android.gms.internal.clearcut.zzdq
    public final /* synthetic */ zzdo zzbe() {
        return (zzcg) c(zzg.zzki, null);
    }
}
