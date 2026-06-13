package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a61 extends p51 {
    private List<a> shelves = new ArrayList();

    public static class a {
        private int id;
        private boolean isChecked;
        private int order;
        private String title;

        public int getId() {
            return this.id;
        }

        public int getOrder() {
            return this.order;
        }

        public String getTitle() {
            return this.title;
        }

        public boolean isChecked() {
            return this.isChecked;
        }
    }

    public List<a> getShelves() {
        return this.shelves;
    }
}
