package carbon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.qt1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TableView extends RecyclerView {
    public Map<Class, c> f0;

    public static abstract class a extends qt1<Object, List<?>> {
    }

    public static class b implements c<Boolean, FrameLayout> {
    }

    public interface c<T, V extends View> {
    }

    public static class d implements c<Float, TextView> {
    }

    public static class e implements c<Integer, TextView> {
    }

    public static class f implements c<String, TextView> {
    }

    public TableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f0 = new HashMap();
        o(context);
    }

    public final void o(Context context) {
        setLayoutManager(new LinearLayoutManager(context));
        p(String.class, new f());
        p(Integer.class, new e());
        p(Float.class, new d());
        p(Boolean.class, new b());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class, carbon.widget.TableView$c>] */
    public final void p(Class cls, c cVar) {
        this.f0.put(cls, cVar);
    }

    public TableView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f0 = new HashMap();
        o(context);
    }
}
