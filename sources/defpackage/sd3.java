package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class sd3 extends p51 implements Serializable {
    public String enterToAppText;
    public String genresText;
    public String ignoreText;
    public String nextText;
    public boolean showGenresButton;
    public List<a> slides = new ArrayList();

    public static class a {
        public String description;
        public String imageUrl;
        public String title;
    }
}
