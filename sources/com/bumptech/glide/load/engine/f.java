package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.engine.e;
import defpackage.bx2;
import defpackage.cd0;
import defpackage.ex2;
import defpackage.fo1;
import defpackage.fv1;
import defpackage.gd0;
import defpackage.iq0;
import defpackage.ix2;
import defpackage.jk2;
import defpackage.l2;
import defpackage.p12;
import defpackage.sc2;
import defpackage.t32;
import defpackage.xw2;
import defpackage.yn3;
import defpackage.zw2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f<DataType, ResourceType, Transcode> {
    public final Class<DataType> a;
    public final List<? extends bx2<DataType, ResourceType>> b;
    public final ix2<ResourceType, Transcode> c;
    public final Pools.Pool<List<Throwable>> d;
    public final String e;

    public interface a<ResourceType> {
    }

    public f(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends bx2<DataType, ResourceType>> list, ix2<ResourceType, Transcode> ix2Var, Pools.Pool<List<Throwable>> pool) {
        this.a = cls;
        this.b = list;
        this.c = ix2Var;
        this.d = pool;
        StringBuilder sbA = p12.a("Failed DecodePath{");
        sbA.append(cls.getSimpleName());
        sbA.append("->");
        sbA.append(cls2.getSimpleName());
        sbA.append("->");
        sbA.append(cls3.getSimpleName());
        sbA.append("}");
        this.e = sbA.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final xw2<Transcode> a(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull sc2 sc2Var, a<ResourceType> aVar2) {
        xw2<ResourceType> xw2VarA;
        yn3 yn3Var;
        iq0 iq0VarD;
        fo1 cd0Var;
        List<Throwable> listAcquire = this.d.acquire();
        jk2.f(listAcquire);
        List<Throwable> list = listAcquire;
        try {
            xw2<ResourceType> xw2VarB = b(aVar, i, i2, sc2Var, list);
            this.d.release(list);
            e.b bVar = (e.b) aVar2;
            e eVar = e.this;
            gd0 gd0Var = bVar.a;
            eVar.getClass();
            Class<?> cls = xw2VarB.get().getClass();
            ex2 ex2VarA = null;
            if (gd0Var != gd0.RESOURCE_DISK_CACHE) {
                yn3 yn3VarF = eVar.a.f(cls);
                yn3Var = yn3VarF;
                xw2VarA = yn3VarF.a(eVar.h, xw2VarB, eVar.l, eVar.m);
            } else {
                xw2VarA = xw2VarB;
                yn3Var = null;
            }
            if (!xw2VarB.equals(xw2VarA)) {
                xw2VarB.recycle();
            }
            boolean z = false;
            if (eVar.a.c.b.d.a(xw2VarA.c()) != null) {
                ex2VarA = eVar.a.c.b.d.a(xw2VarA.c());
                if (ex2VarA == null) {
                    throw new Registry.NoResultEncoderAvailableException(xw2VarA.c());
                }
                iq0VarD = ex2VarA.d(eVar.o);
            } else {
                iq0VarD = iq0.NONE;
            }
            ex2 ex2Var = ex2VarA;
            d<R> dVar = eVar.a;
            fo1 fo1Var = eVar.C;
            ArrayList arrayList = (ArrayList) dVar.c();
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((t32.a) arrayList.get(i3)).a.equals(fo1Var)) {
                    z = true;
                    break;
                }
                i3++;
            }
            Object obj = xw2VarA;
            if (eVar.n.d(!z, gd0Var, iq0VarD)) {
                if (ex2Var == null) {
                    throw new Registry.NoResultEncoderAvailableException(xw2VarA.get().getClass());
                }
                int iOrdinal = iq0VarD.ordinal();
                if (iOrdinal == 0) {
                    cd0Var = new cd0(eVar.C, eVar.i);
                } else {
                    if (iOrdinal != 1) {
                        throw new IllegalArgumentException("Unknown strategy: " + iq0VarD);
                    }
                    cd0Var = new zw2(eVar.a.c.a, eVar.C, eVar.i, eVar.l, eVar.m, yn3Var, cls, eVar.o);
                }
                fv1<Z> fv1VarA = fv1.a(xw2VarA);
                e.c<?> cVar = eVar.f;
                cVar.a = cd0Var;
                cVar.b = ex2Var;
                cVar.c = fv1VarA;
                obj = fv1VarA;
            }
            return this.c.a(obj, sc2Var);
        } catch (Throwable th) {
            this.d.release(list);
            throw th;
        }
    }

    @NonNull
    public final xw2<ResourceType> b(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull sc2 sc2Var, List<Throwable> list) throws GlideException {
        int size = this.b.size();
        xw2<ResourceType> xw2VarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            bx2<DataType, ResourceType> bx2Var = this.b.get(i3);
            try {
                if (bx2Var.a(aVar.a(), sc2Var)) {
                    xw2VarB = bx2Var.b(aVar.a(), i, i2, sc2Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    l2.c(bx2Var);
                }
                list.add(e);
            }
            if (xw2VarB != null) {
                break;
            }
        }
        if (xw2VarB != null) {
            return xw2VarB;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DecodePath{ dataClass=");
        sbA.append(this.a);
        sbA.append(", decoders=");
        sbA.append(this.b);
        sbA.append(", transcoder=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }
}
