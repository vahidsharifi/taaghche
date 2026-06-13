package androidx.navigation;

import androidx.navigation.NavArgument;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
@NavDestinationDsl
public final class NavArgumentBuilder {
    private NavType<?> _type;
    private final NavArgument.Builder builder = new NavArgument.Builder();
    private Object defaultValue;
    private boolean nullable;

    public final NavArgument build() {
        NavArgument navArgumentBuild = this.builder.build();
        kb.b(navArgumentBuild, "builder.build()");
        return navArgumentBuild;
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final boolean getNullable() {
        return this.nullable;
    }

    public final NavType<?> getType() {
        NavType<?> navType = this._type;
        if (navType != null) {
            return navType;
        }
        throw new IllegalStateException("NavType has not been set on this builder.");
    }

    public final void setDefaultValue(Object obj) {
        this.defaultValue = obj;
        this.builder.setDefaultValue(obj);
    }

    public final void setNullable(boolean z) {
        this.nullable = z;
        this.builder.setIsNullable(z);
    }

    public final void setType(NavType<?> navType) {
        kb.g(navType, "value");
        this._type = navType;
        this.builder.setType(navType);
    }
}
