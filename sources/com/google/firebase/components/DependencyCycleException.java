package com.google.firebase.components;

import defpackage.p12;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DependencyCycleException extends DependencyException {
    private final List<Component<?>> componentsInCycle;

    /* JADX WARN: Illegal instructions before constructor call */
    public DependencyCycleException(List<Component<?>> list) {
        StringBuilder sbA = p12.a("Dependency cycle detected: ");
        sbA.append(Arrays.toString(list.toArray()));
        super(sbA.toString());
        this.componentsInCycle = list;
    }

    public List<Component<?>> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
