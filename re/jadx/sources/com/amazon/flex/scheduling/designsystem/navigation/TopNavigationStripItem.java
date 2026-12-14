package com.amazon.flex.scheduling.designsystem.navigation;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import androidx.annotation.DrawableRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TopNavigationStripItem.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0015\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JF\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006!"}, d2 = {"Lcom/amazon/flex/scheduling/designsystem/navigation/TopNavigationStripItem;", "ID", "", "id", "label", "", "iconRes", "", "testTag", "contentDescription", "<init>", "(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLabel", "()Ljava/lang/String;", "getIconRes", "()I", "getTestTag", "getContentDescription", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/amazon/flex/scheduling/designsystem/navigation/TopNavigationStripItem;", "equals", "", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TopNavigationStripItem<ID> {
    public static final int $stable = 0;
    private final String contentDescription;
    private final int iconRes;
    private final ID id;
    private final String label;
    private final String testTag;

    public TopNavigationStripItem(ID id, String label, @DrawableRes int i2, String testTag, String contentDescription) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.id = id;
        this.label = label;
        this.iconRes = i2;
        this.testTag = testTag;
        this.contentDescription = contentDescription;
    }

    public /* synthetic */ TopNavigationStripItem(Object obj, String str, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, i2, str2, (i3 & 16) != 0 ? str : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TopNavigationStripItem copy$default(TopNavigationStripItem topNavigationStripItem, Object obj, String str, int i2, String str2, String str3, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = topNavigationStripItem.id;
        }
        if ((i3 & 2) != 0) {
            str = topNavigationStripItem.label;
        }
        if ((i3 & 4) != 0) {
            i2 = topNavigationStripItem.iconRes;
        }
        if ((i3 & 8) != 0) {
            str2 = topNavigationStripItem.testTag;
        }
        if ((i3 & 16) != 0) {
            str3 = topNavigationStripItem.contentDescription;
        }
        String str4 = str3;
        int i4 = i2;
        return topNavigationStripItem.copy(obj, str, i4, str2, str4);
    }

    public final ID component1() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTestTag() {
        return this.testTag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final TopNavigationStripItem<ID> copy(ID id, String label, @DrawableRes int iconRes, String testTag, String contentDescription) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new TopNavigationStripItem<>(id, label, iconRes, testTag, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopNavigationStripItem)) {
            return false;
        }
        TopNavigationStripItem topNavigationStripItem = (TopNavigationStripItem) other;
        return Intrinsics.areEqual(this.id, topNavigationStripItem.id) && Intrinsics.areEqual(this.label, topNavigationStripItem.label) && this.iconRes == topNavigationStripItem.iconRes && Intrinsics.areEqual(this.testTag, topNavigationStripItem.testTag) && Intrinsics.areEqual(this.contentDescription, topNavigationStripItem.contentDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final ID getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    public int hashCode() {
        return this.contentDescription.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.iconRes, c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.label), 31), 31, this.testTag);
    }

    public String toString() {
        ID id = this.id;
        String str = this.label;
        int i2 = this.iconRes;
        String str2 = this.testTag;
        String str3 = this.contentDescription;
        StringBuilder sb = new StringBuilder("TopNavigationStripItem(id=");
        sb.append(id);
        sb.append(", label=");
        sb.append(str);
        sb.append(", iconRes=");
        g$$ExternalSyntheticOutline1.m(i2, ", testTag=", str2, ", contentDescription=", sb);
        return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
