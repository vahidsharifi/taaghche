package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import defpackage.a42;
import defpackage.ax0;
import defpackage.bx0;
import defpackage.bx2;
import defpackage.cu1;
import defpackage.cx0;
import defpackage.cx2;
import defpackage.ex2;
import defpackage.fx2;
import defpackage.ix2;
import defpackage.mq0;
import defpackage.p12;
import defpackage.t32;
import defpackage.u32;
import defpackage.v32;
import defpackage.vn3;
import defpackage.yg1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Registry {
    public final v32 a;
    public final mq0 b;
    public final cx2 c;
    public final fx2 d;
    public final com.bumptech.glide.load.data.b e;
    public final vn3 f;
    public final yg1 g;
    public final a42 h = new a42();
    public final cu1 i = new cu1();
    public final Pools.Pool<List<Throwable>> j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    public Registry() {
        ax0.c cVar = new ax0.c(new Pools.SynchronizedPool(20), new bx0(), new cx0());
        this.j = cVar;
        this.a = new v32(cVar);
        this.b = new mq0();
        cx2 cx2Var = new cx2();
        this.c = cx2Var;
        this.d = new fx2();
        this.e = new com.bumptech.glide.load.data.b();
        this.f = new vn3();
        this.g = new yg1();
        List listAsList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.addAll(listAsList);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (cx2Var) {
            ArrayList<String> arrayList2 = new ArrayList(cx2Var.a);
            cx2Var.a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                cx2Var.a.add((String) it.next());
            }
            for (String str : arrayList2) {
                if (!arrayList.contains(str)) {
                    cx2Var.a.add(str);
                }
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final <TResource> Registry a(@NonNull Class<TResource> cls, @NonNull ex2<TResource> ex2Var) {
        fx2 fx2Var = this.d;
        synchronized (fx2Var) {
            fx2Var.a.add(new fx2.a<>(cls, ex2Var));
        }
        return this;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, v32$a$a<?>>] */
    @NonNull
    public final <Model, Data> Registry b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull u32<Model, Data> u32Var) {
        v32 v32Var = this.a;
        synchronized (v32Var) {
            v32Var.a.a(cls, cls2, u32Var);
            v32Var.b.a.clear();
        }
        return this;
    }

    @NonNull
    public final <Data, TResource> Registry c(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull bx2<Data, TResource> bx2Var) {
        d("legacy_append", cls, cls2, bx2Var);
        return this;
    }

    @NonNull
    public final <Data, TResource> Registry d(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull bx2<Data, TResource> bx2Var) {
        cx2 cx2Var = this.c;
        synchronized (cx2Var) {
            cx2Var.a(str).add(new cx2.a<>(cls, cls2, bx2Var));
        }
        return this;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<com.bumptech.glide.load.ImageHeaderParser>] */
    @NonNull
    public final List<ImageHeaderParser> e() {
        ?? r1;
        yg1 yg1Var = this.g;
        synchronized (yg1Var) {
            r1 = yg1Var.a;
        }
        if (r1.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return r1;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, v32$a$a<?>>] */
    @NonNull
    public final <Model> List<t32<Model, ?>> f(@NonNull Model model) {
        List<t32<Model, ?>> listUnmodifiableList;
        v32 v32Var = this.a;
        v32Var.getClass();
        Class<?> cls = model.getClass();
        synchronized (v32Var) {
            v32.a.C0195a c0195a = (v32.a.C0195a) v32Var.b.a.get(cls);
            listUnmodifiableList = c0195a == null ? null : c0195a.a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(v32Var.a.c(cls));
                v32Var.b.a(cls, listUnmodifiableList);
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new NoModelLoaderAvailableException(model);
        }
        int size = listUnmodifiableList.size();
        List<t32<Model, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            t32<Model, ?> t32Var = listUnmodifiableList.get(i);
            if (t32Var.a(model)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(t32Var);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new NoModelLoaderAvailableException(model, listUnmodifiableList);
        }
        return listEmptyList;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.data.a$a<?>>] */
    @NonNull
    public final Registry g(@NonNull a.InterfaceC0063a<?> interfaceC0063a) {
        com.bumptech.glide.load.data.b bVar = this.e;
        synchronized (bVar) {
            bVar.a.put(interfaceC0063a.a(), interfaceC0063a);
        }
        return this;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final <TResource, Transcode> Registry h(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull ix2<TResource, Transcode> ix2Var) {
        vn3 vn3Var = this.f;
        synchronized (vn3Var) {
            vn3Var.a.add(new vn3.a<>(cls, cls2, ix2Var));
        }
        return this;
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        /* JADX WARN: Illegal instructions before constructor call */
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            StringBuilder sbA = p12.a("Failed to find any ModelLoaders registered for model class: ");
            sbA.append(obj.getClass());
            super(sbA.toString());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<t32<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }
}
