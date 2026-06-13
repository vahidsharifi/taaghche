package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public interface du<R, T> {

    public static abstract class a {
        public abstract du a(Type type, Annotation[] annotationArr);
    }

    Type a();

    T b(cu<R> cuVar);
}
