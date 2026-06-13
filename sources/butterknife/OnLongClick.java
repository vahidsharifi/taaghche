package butterknife;

import butterknife.internal.ButterKnifeProcessor;
import butterknife.internal.ListenerClass;
import butterknife.internal.ListenerMethod;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
@ListenerClass(method = {@ListenerMethod(defaultReturn = "false", name = "onLongClick", parameters = {ButterKnifeProcessor.VIEW_TYPE}, returnType = "boolean")}, setter = "setOnLongClickListener", targetType = ButterKnifeProcessor.VIEW_TYPE, type = "android.view.View.OnLongClickListener")
public @interface OnLongClick {
    int[] value();
}
