package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.f;
import defpackage.jk2;
import defpackage.p12;
import defpackage.sc2;
import defpackage.xw2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j<Data, ResourceType, Transcode> {
    public final Pools.Pool<List<Throwable>> a;
    public final List<? extends f<Data, ResourceType, Transcode>> b;
    public final String c;

    public j(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<f<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.a = pool;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.b = list;
        StringBuilder sbA = p12.a("Failed LoadPath{");
        sbA.append(cls.getSimpleName());
        sbA.append("->");
        sbA.append(cls2.getSimpleName());
        sbA.append("->");
        sbA.append(cls3.getSimpleName());
        sbA.append("}");
        this.c = sbA.toString();
    }

    public final xw2<Transcode> a(com.bumptech.glide.load.data.a<Data> aVar, @NonNull sc2 sc2Var, int i, int i2, f.a<ResourceType> aVar2) {
        List<Throwable> listAcquire = this.a.acquire();
        jk2.f(listAcquire);
        List<Throwable> list = listAcquire;
        try {
            int size = this.b.size();
            xw2<Transcode> xw2VarA = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    xw2VarA = this.b.get(i3).a(aVar, i, i2, sc2Var, aVar2);
                } catch (GlideException e) {
                    list.add(e);
                }
                if (xw2VarA != null) {
                    break;
                }
            }
            if (xw2VarA != null) {
                return xw2VarA;
            }
            throw new GlideException(this.c, new ArrayList(list));
        } finally {
            this.a.release(list);
        }
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LoadPath{decodePaths=");
        sbA.append(Arrays.toString(this.b.toArray()));
        sbA.append('}');
        return sbA.toString();
    }
}
