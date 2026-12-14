package com.withpersona.sdk2.inquiry.steps.ui;

import android.view.View;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiStepUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ComponentView {
    public final UiComponent component;
    public final View view;

    public ComponentView(UiComponent component, View view) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(view, "view");
        this.component = component;
        this.view = view;
    }

    public static ComponentView copy$default(ComponentView componentView, UiComponent component, View view, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            component = componentView.component;
        }
        if ((i2 & 2) != 0) {
            view = componentView.view;
        }
        componentView.getClass();
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(view, "view");
        return new ComponentView(component, view);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentView)) {
            return false;
        }
        ComponentView componentView = (ComponentView) obj;
        return Intrinsics.areEqual(this.component, componentView.component) && Intrinsics.areEqual(this.view, componentView.view);
    }

    public final int hashCode() {
        return this.view.hashCode() + (this.component.hashCode() * 31);
    }

    public final String toString() {
        return "ComponentView(component=" + this.component + ", view=" + this.view + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
