package com.amazon.rabbit.widgets.homescreen.template;

import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreenLayoutTemplate.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/template/SectionLayout;", "", "identifier", "", "type", "Lcom/amazon/rabbit/widgets/homescreen/template/SectionType;", "widgets", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/widgets/homescreen/template/SectionType;Ljava/util/List;)V", "getIdentifier", "()Ljava/lang/String;", "getType", "()Lcom/amazon/rabbit/widgets/homescreen/template/SectionType;", "getWidgets", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SectionLayout {
    public static final int $stable = 8;
    private final String identifier;
    private final SectionType type;
    private final List<String> widgets;

    public SectionLayout(String identifier, SectionType type, List<String> widgets) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        this.identifier = identifier;
        this.type = type;
        this.widgets = widgets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SectionLayout copy$default(SectionLayout sectionLayout, String str, SectionType sectionType, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sectionLayout.identifier;
        }
        if ((i2 & 2) != 0) {
            sectionType = sectionLayout.type;
        }
        if ((i2 & 4) != 0) {
            list = sectionLayout.widgets;
        }
        return sectionLayout.copy(str, sectionType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SectionType getType() {
        return this.type;
    }

    public final List<String> component3() {
        return this.widgets;
    }

    public final SectionLayout copy(String identifier, SectionType type, List<String> widgets) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        return new SectionLayout(identifier, type, widgets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionLayout)) {
            return false;
        }
        SectionLayout sectionLayout = (SectionLayout) other;
        return Intrinsics.areEqual(this.identifier, sectionLayout.identifier) && this.type == sectionLayout.type && Intrinsics.areEqual(this.widgets, sectionLayout.widgets);
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final SectionType getType() {
        return this.type;
    }

    public final List<String> getWidgets() {
        return this.widgets;
    }

    public int hashCode() {
        return this.widgets.hashCode() + ((this.type.hashCode() + (this.identifier.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.identifier;
        SectionType sectionType = this.type;
        List<String> list = this.widgets;
        StringBuilder sb = new StringBuilder("SectionLayout(identifier=");
        sb.append(str);
        sb.append(", type=");
        sb.append(sectionType);
        sb.append(", widgets=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
