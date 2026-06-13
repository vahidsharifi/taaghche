package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface t32<Model, Data> {

    public static class a<Data> {
        public final fo1 a;
        public final List<fo1> b;
        public final ed0<Data> c;

        public a(@NonNull fo1 fo1Var, @NonNull ed0<Data> ed0Var) {
            List<fo1> listEmptyList = Collections.emptyList();
            jk2.f(fo1Var);
            this.a = fo1Var;
            jk2.f(listEmptyList);
            this.b = listEmptyList;
            jk2.f(ed0Var);
            this.c = ed0Var;
        }
    }

    boolean a(@NonNull Model model);

    @Nullable
    a<Data> b(@NonNull Model model, int i, int i2, @NonNull sc2 sc2Var);
}
