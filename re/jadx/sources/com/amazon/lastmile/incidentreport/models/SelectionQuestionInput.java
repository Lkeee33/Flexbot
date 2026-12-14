package com.amazon.lastmile.incidentreport.models;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geospatial.poi.LoadCdaPoiRequest$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectionQuestionModels.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JW\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0014\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;", "", "primaryText", "Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;", "secondaryText", "buttonText", ExtendedNewsfeedRow.ICON, "progress", "", "multiSelectEnabled", "", "options", "", "Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionOption;", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;IZLjava/util/List;)V", "getPrimaryText", "()Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;", "getSecondaryText", "getButtonText", "getIcon", "getProgress", "()I", "getMultiSelectEnabled", "()Z", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectionQuestionInput {
    public static final int $stable = 8;
    private final ResourceIdentifier buttonText;
    private final ResourceIdentifier icon;
    private final boolean multiSelectEnabled;
    private final List<SelectionQuestionOption> options;
    private final ResourceIdentifier primaryText;
    private final int progress;
    private final ResourceIdentifier secondaryText;

    public SelectionQuestionInput(ResourceIdentifier primaryText, ResourceIdentifier resourceIdentifier, ResourceIdentifier buttonText, ResourceIdentifier icon, int i2, boolean z2, List<SelectionQuestionOption> options) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(options, "options");
        this.primaryText = primaryText;
        this.secondaryText = resourceIdentifier;
        this.buttonText = buttonText;
        this.icon = icon;
        this.progress = i2;
        this.multiSelectEnabled = z2;
        this.options = options;
    }

    public /* synthetic */ SelectionQuestionInput(ResourceIdentifier resourceIdentifier, ResourceIdentifier resourceIdentifier2, ResourceIdentifier resourceIdentifier3, ResourceIdentifier resourceIdentifier4, int i2, boolean z2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(resourceIdentifier, (i3 & 2) != 0 ? null : resourceIdentifier2, resourceIdentifier3, resourceIdentifier4, i2, z2, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectionQuestionInput copy$default(SelectionQuestionInput selectionQuestionInput, ResourceIdentifier resourceIdentifier, ResourceIdentifier resourceIdentifier2, ResourceIdentifier resourceIdentifier3, ResourceIdentifier resourceIdentifier4, int i2, boolean z2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            resourceIdentifier = selectionQuestionInput.primaryText;
        }
        if ((i3 & 2) != 0) {
            resourceIdentifier2 = selectionQuestionInput.secondaryText;
        }
        if ((i3 & 4) != 0) {
            resourceIdentifier3 = selectionQuestionInput.buttonText;
        }
        if ((i3 & 8) != 0) {
            resourceIdentifier4 = selectionQuestionInput.icon;
        }
        if ((i3 & 16) != 0) {
            i2 = selectionQuestionInput.progress;
        }
        if ((i3 & 32) != 0) {
            z2 = selectionQuestionInput.multiSelectEnabled;
        }
        if ((i3 & 64) != 0) {
            list = selectionQuestionInput.options;
        }
        boolean z3 = z2;
        List list2 = list;
        int i4 = i2;
        ResourceIdentifier resourceIdentifier5 = resourceIdentifier3;
        return selectionQuestionInput.copy(resourceIdentifier, resourceIdentifier2, resourceIdentifier5, resourceIdentifier4, i4, z3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResourceIdentifier getPrimaryText() {
        return this.primaryText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourceIdentifier getSecondaryText() {
        return this.secondaryText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResourceIdentifier getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ResourceIdentifier getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getMultiSelectEnabled() {
        return this.multiSelectEnabled;
    }

    public final List<SelectionQuestionOption> component7() {
        return this.options;
    }

    public final SelectionQuestionInput copy(ResourceIdentifier primaryText, ResourceIdentifier secondaryText, ResourceIdentifier buttonText, ResourceIdentifier icon, int progress, boolean multiSelectEnabled, List<SelectionQuestionOption> options) {
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(options, "options");
        return new SelectionQuestionInput(primaryText, secondaryText, buttonText, icon, progress, multiSelectEnabled, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectionQuestionInput)) {
            return false;
        }
        SelectionQuestionInput selectionQuestionInput = (SelectionQuestionInput) other;
        return Intrinsics.areEqual(this.primaryText, selectionQuestionInput.primaryText) && Intrinsics.areEqual(this.secondaryText, selectionQuestionInput.secondaryText) && Intrinsics.areEqual(this.buttonText, selectionQuestionInput.buttonText) && Intrinsics.areEqual(this.icon, selectionQuestionInput.icon) && this.progress == selectionQuestionInput.progress && this.multiSelectEnabled == selectionQuestionInput.multiSelectEnabled && Intrinsics.areEqual(this.options, selectionQuestionInput.options);
    }

    public final ResourceIdentifier getButtonText() {
        return this.buttonText;
    }

    public final ResourceIdentifier getIcon() {
        return this.icon;
    }

    public final boolean getMultiSelectEnabled() {
        return this.multiSelectEnabled;
    }

    public final List<SelectionQuestionOption> getOptions() {
        return this.options;
    }

    public final ResourceIdentifier getPrimaryText() {
        return this.primaryText;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final ResourceIdentifier getSecondaryText() {
        return this.secondaryText;
    }

    public int hashCode() {
        int iHashCode = this.primaryText.hashCode() * 31;
        ResourceIdentifier resourceIdentifier = this.secondaryText;
        return this.options.hashCode() + J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.progress, (this.icon.hashCode() + ((this.buttonText.hashCode() + ((iHashCode + (resourceIdentifier == null ? 0 : resourceIdentifier.hashCode())) * 31)) * 31)) * 31, 31), 31, this.multiSelectEnabled);
    }

    public String toString() {
        ResourceIdentifier resourceIdentifier = this.primaryText;
        ResourceIdentifier resourceIdentifier2 = this.secondaryText;
        ResourceIdentifier resourceIdentifier3 = this.buttonText;
        ResourceIdentifier resourceIdentifier4 = this.icon;
        int i2 = this.progress;
        boolean z2 = this.multiSelectEnabled;
        List<SelectionQuestionOption> list = this.options;
        StringBuilder sb = new StringBuilder("SelectionQuestionInput(primaryText=");
        sb.append(resourceIdentifier);
        sb.append(", secondaryText=");
        sb.append(resourceIdentifier2);
        sb.append(", buttonText=");
        sb.append(resourceIdentifier3);
        sb.append(", icon=");
        sb.append(resourceIdentifier4);
        sb.append(", progress=");
        LoadCdaPoiRequest$$ExternalSyntheticOutline0.m(i2, ", multiSelectEnabled=", ", options=", sb, z2);
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
