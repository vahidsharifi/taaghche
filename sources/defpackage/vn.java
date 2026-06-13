package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vn {
    public String color;
    public String description;
    public String icon;
    private boolean isExpanded = false;
    public String title;

    public vn(String str) {
        this.description = str;
    }

    public boolean isCollapsed() {
        return !this.isExpanded;
    }

    public void setExpanded() {
        this.isExpanded = true;
    }
}
