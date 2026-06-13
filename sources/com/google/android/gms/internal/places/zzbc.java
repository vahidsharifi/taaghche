package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;
import com.google.android.gms.internal.places.zzbc.zzb;
import defpackage.sb4;
import defpackage.w54;
import defpackage.xa4;
import defpackage.y64;
import defpackage.zd4;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbc<MessageType extends zzbc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzm<MessageType, BuilderType> {
    private static Map<Object, zzbc<?, ?>> zzij = new ConcurrentHashMap();
    public zzdr zzih = zzdr.zzdh();
    private int zzii = -1;

    public static abstract class zzb<MessageType extends zzbc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzo<MessageType, BuilderType> {
        public final MessageType a;
        public MessageType b;
        public boolean c = false;

        public zzb(MessageType messagetype) {
            this.a = messagetype;
            this.b = (MessageType) messagetype.c(zze.zzio);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.places.zzo
        public /* synthetic */ Object clone() {
            zzb zzbVar = (zzb) this.a.c(zze.zzip);
            zzbVar.b((zzbc) zzbe());
            return zzbVar;
        }

        @Override // com.google.android.gms.internal.places.zzcm
        public final boolean isInitialized() {
            return zzbc.f(this.b, false);
        }

        @Override // com.google.android.gms.internal.places.zzo
        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
        public final BuilderType b(MessageType messagetype) {
            if (this.c) {
                MessageType messagetype2 = (MessageType) this.b.c(zze.zzio);
                MessageType messagetype3 = this.b;
                xa4 xa4Var = xa4.c;
                xa4Var.getClass();
                xa4Var.a(messagetype2.getClass()).e(messagetype2, messagetype3);
                this.b = messagetype2;
                this.c = false;
            }
            MessageType messagetype4 = this.b;
            xa4 xa4Var2 = xa4.c;
            xa4Var2.getClass();
            xa4Var2.a(messagetype4.getClass()).e(messagetype4, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.places.zzcj
        /* JADX INFO: renamed from: zzbc, reason: merged with bridge method [inline-methods] */
        public MessageType zzbe() {
            if (this.c) {
                return this.b;
            }
            MessageType messagetype = this.b;
            messagetype.getClass();
            xa4 xa4Var = xa4.c;
            xa4Var.getClass();
            xa4Var.a(messagetype.getClass()).f(messagetype);
            this.c = true;
            return this.b;
        }

        @Override // com.google.android.gms.internal.places.zzcj
        /* JADX INFO: renamed from: zzbd, reason: merged with bridge method [inline-methods] */
        public final MessageType zzbf() {
            MessageType messagetype = (MessageType) zzbe();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw new zzdp(messagetype);
        }

        @Override // com.google.android.gms.internal.places.zzcm
        public final /* synthetic */ zzck zzbg() {
            return this.a;
        }

        @Override // com.google.android.gms.internal.places.zzo
        /* JADX INFO: renamed from: zzx */
        public final /* synthetic */ zzo clone() {
            return (zzb) clone();
        }
    }

    public static abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType> extends zzbc<MessageType, BuilderType> implements zzcm {
        public y64<Object> zzik = y64.d;

        public final y64<Object> h() {
            y64<Object> y64Var = this.zzik;
            if (y64Var.b) {
                this.zzik = (y64) y64Var.clone();
            }
            return this.zzik;
        }
    }

    public static class zzd<T extends zzbc<T, ?>> extends zzn<T> {
        public zzd(T t) {
        }
    }

    public enum zze {
        public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzil = 1;
        public static final int zzim = 2;
        public static final int zzin = 3;
        public static final int zzio = 4;
        public static final int zzip = 5;
        public static final int zziq = 6;
        public static final int zzir = 7;
        public static final int zzit = 1;
        public static final int zziu = 2;
        public static final int zziw = 1;
        public static final int zzix = 2;

        public static int[] zzbn() {
            return (int[]) a.clone();
        }
    }

    public static class zzf<ContainingType extends zzck, Type> extends zzan<ContainingType, Type> {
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

    public static void e(zzbc zzbcVar) {
        zzij.put(zzl.class, zzbcVar);
    }

    public static final <T extends zzbc<T, ?>> boolean f(T t, boolean z) {
        byte bByteValue = ((Byte) t.c(zze.zzil)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        xa4 xa4Var = xa4.c;
        xa4Var.getClass();
        boolean zH = xa4Var.a(t.getClass()).h(t);
        if (z) {
            t.c(zze.zzim);
        }
        return zH;
    }

    public static <T extends zzbc<?, ?>> T g(Class<T> cls) {
        zzbc<?, ?> zzbcVar = zzij.get(cls);
        if (zzbcVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzbcVar = zzij.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzbcVar == null) {
            zzbcVar = (T) ((zzbc) zd4.m(cls)).c(zze.zziq);
            if (zzbcVar == null) {
                throw new IllegalStateException();
            }
            zzij.put(cls, zzbcVar);
        }
        return (T) zzbcVar;
    }

    @Override // com.google.android.gms.internal.places.zzm
    final void a(int i) {
        this.zzii = i;
    }

    @Override // com.google.android.gms.internal.places.zzm
    public final int b() {
        return this.zzii;
    }

    public abstract Object c(int i);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((zzbc) c(zze.zziq)).getClass().isInstance(obj)) {
            return false;
        }
        xa4 xa4Var = xa4.c;
        xa4Var.getClass();
        return xa4Var.a(getClass()).a(this, (zzbc) obj);
    }

    public int hashCode() {
        int i = this.zzdt;
        if (i != 0) {
            return i;
        }
        xa4 xa4Var = xa4.c;
        xa4Var.getClass();
        int iC = xa4Var.a(getClass()).c(this);
        this.zzdt = iC;
        return iC;
    }

    @Override // com.google.android.gms.internal.places.zzcm
    public final boolean isInitialized() {
        return f(this, true);
    }

    public String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        b.a(this, sb, 0);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.places.zzcm
    public final /* synthetic */ zzck zzbg() {
        return (zzbc) c(zze.zziq);
    }

    @Override // com.google.android.gms.internal.places.zzck
    public final int zzbh() {
        if (this.zzii == -1) {
            xa4 xa4Var = xa4.c;
            xa4Var.getClass();
            this.zzii = xa4Var.a(getClass()).d(this);
        }
        return this.zzii;
    }

    @Override // com.google.android.gms.internal.places.zzck
    public final /* synthetic */ zzcj zzbk() {
        zzb zzbVar = (zzb) c(zze.zzip);
        zzbVar.b(this);
        return zzbVar;
    }

    @Override // com.google.android.gms.internal.places.zzck
    public final /* synthetic */ zzcj zzbl() {
        return (zzb) c(zze.zzip);
    }

    @Override // com.google.android.gms.internal.places.zzck
    public final void zzc(zzaj zzajVar) {
        sb4 sb4VarA = xa4.c.a(getClass());
        w54 w54Var = zzajVar.a;
        if (w54Var == null) {
            w54Var = new w54(zzajVar);
        }
        sb4VarA.i(this, w54Var);
    }
}
