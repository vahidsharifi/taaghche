package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h73 extends r51 {
    public int bookId;
    public String comment;
    public int parentId;
    public float rate;
    public List<po2> rateDetails;
    public int recommendation;

    public h73(String str, int i, String str2, float f) {
        super(str);
        this.recommendation = 0;
        this.rateDetails = new ArrayList();
        this.bookId = i;
        this.comment = str2;
        this.rate = f;
    }

    public h73(String str, int i, String str2, float f, int i2, List<po2> list) {
        super(str);
        this.recommendation = 0;
        new ArrayList();
        this.bookId = i;
        this.comment = str2;
        this.rate = f;
        this.recommendation = i2;
        this.rateDetails = list;
    }

    public h73(String str, String str2, int i) {
        super(str);
        this.recommendation = 0;
        this.rateDetails = new ArrayList();
        this.parentId = i;
        this.comment = str2;
    }
}
