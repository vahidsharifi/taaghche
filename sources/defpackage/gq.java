package defpackage;

import android.view.View;
import defpackage.hq;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gq implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ pk0 d;
    public final /* synthetic */ hq.a e;

    public gq(hq.a aVar, ArrayList arrayList, int i, String str, pk0 pk0Var) {
        this.e = aVar;
        this.a = arrayList;
        this.b = i;
        this.c = str;
        this.d = pk0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jp jpVar = (jp) this.a.get(this.b);
        String str = jpVar.isAudioBook() ? "Audio" : jpVar.getHasPhysicalEdition() ? "Text physical" : "Text";
        ArrayList arrayList = new ArrayList();
        Iterator<hy> it = jpVar.getCategories().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().title);
        }
        t81.t(String.valueOf(jpVar.getId()), jpVar.getTitle(), arrayList, jpVar.getPublisher(), jpVar.getPrice(), str, this.c, "");
        ((MainActivity) hq.this.a).L0(this.a, this.b, this.d);
    }
}
