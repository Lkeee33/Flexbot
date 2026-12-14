package com.amazon.lastmile.incidentreport.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionableContentInput.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;", "", "image", "Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;", "primaryText", "secondaryText", "secondaryTextModifier", "", "primaryButtonText", "secondaryButtonText", "<init>", "(Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Ljava/lang/String;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;)V", "getImage", "()Lcom/amazon/lastmile/incidentreport/models/ResourceIdentifier;", "getPrimaryText", "getSecondaryText", "getSecondaryTextModifier", "()Ljava/lang/String;", "getPrimaryButtonText", "getSecondaryButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "common-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActionableContentInput {
    public static final int $stable = 0;
    private final ResourceIdentifier image;
    private final ResourceIdentifier primaryButtonText;
    private final ResourceIdentifier primaryText;
    private final ResourceIdentifier secondaryButtonText;
    private final ResourceIdentifier secondaryText;
    private final String secondaryTextModifier;

    public ActionableContentInput(ResourceIdentifier image, ResourceIdentifier primaryText, ResourceIdentifier resourceIdentifier, String str, ResourceIdentifier primaryButtonText, ResourceIdentifier resourceIdentifier2) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        this.image = image;
        this.primaryText = primaryText;
        this.secondaryText = resourceIdentifier;
        this.secondaryTextModifier = str;
        this.primaryButtonText = primaryButtonText;
        this.secondaryButtonText = resourceIdentifier2;
    }

    public /* synthetic */ ActionableContentInput(ResourceIdentifier resourceIdentifier, ResourceIdentifier resourceIdentifier2, ResourceIdentifier resourceIdentifier3, String str, ResourceIdentifier resourceIdentifier4, ResourceIdentifier resourceIdentifier5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(resourceIdentifier, resourceIdentifier2, (i2 & 4) != 0 ? null : resourceIdentifier3, (i2 & 8) != 0 ? null : str, resourceIdentifier4, (i2 & 32) != 0 ? null : resourceIdentifier5);
    }

    public static /* synthetic */ ActionableContentInput copy$default(ActionableContentInput actionableContentInput, ResourceIdentifier resourceIdentifier, ResourceIdentifier resourceIdentifier2, ResourceIdentifier resourceIdentifier3, String str, ResourceIdentifier resourceIdentifier4, ResourceIdentifier resourceIdentifier5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            resourceIdentifier = actionableContentInput.image;
        }
        if ((i2 & 2) != 0) {
            resourceIdentifier2 = actionableContentInput.primaryText;
        }
        if ((i2 & 4) != 0) {
            resourceIdentifier3 = actionableContentInput.secondaryText;
        }
        if ((i2 & 8) != 0) {
            str = actionableContentInput.secondaryTextModifier;
        }
        if ((i2 & 16) != 0) {
            resourceIdentifier4 = actionableContentInput.primaryButtonText;
        }
        if ((i2 & 32) != 0) {
            resourceIdentifier5 = actionableContentInput.secondaryButtonText;
        }
        ResourceIdentifier resourceIdentifier6 = resourceIdentifier4;
        ResourceIdentifier resourceIdentifier7 = resourceIdentifier5;
        return actionableContentInput.copy(resourceIdentifier, resourceIdentifier2, resourceIdentifier3, str, resourceIdentifier6, resourceIdentifier7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResourceIdentifier getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourceIdentifier getPrimaryText() {
        return this.primaryText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResourceIdentifier getSecondaryText() {
        return this.secondaryText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondaryTextModifier() {
        return this.secondaryTextModifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResourceIdentifier getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ResourceIdentifier getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final ActionableContentInput copy(ResourceIdentifier image, ResourceIdentifier primaryText, ResourceIdentifier secondaryText, String secondaryTextModifier, ResourceIdentifier primaryButtonText, ResourceIdentifier secondaryButtonText) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new ActionableContentInput(image, primaryText, secondaryText, secondaryTextModifier, primaryButtonText, secondaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionableContentInput)) {
            return false;
        }
        ActionableContentInput actionableContentInput = (ActionableContentInput) other;
        return Intrinsics.areEqual(this.image, actionableContentInput.image) && Intrinsics.areEqual(this.primaryText, actionableContentInput.primaryText) && Intrinsics.areEqual(this.secondaryText, actionableContentInput.secondaryText) && Intrinsics.areEqual(this.secondaryTextModifier, actionableContentInput.secondaryTextModifier) && Intrinsics.areEqual(this.primaryButtonText, actionableContentInput.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, actionableContentInput.secondaryButtonText);
    }

    public final ResourceIdentifier getImage() {
        return this.image;
    }

    public final ResourceIdentifier getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final ResourceIdentifier getPrimaryText() {
        return this.primaryText;
    }

    public final ResourceIdentifier getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final ResourceIdentifier getSecondaryText() {
        return this.secondaryText;
    }

    public final String getSecondaryTextModifier() {
        return this.secondaryTextModifier;
    }

    public int hashCode() {
        int iHashCode = (this.primaryText.hashCode() + (this.image.hashCode() * 31)) * 31;
        ResourceIdentifier resourceIdentifier = this.secondaryText;
        int iHashCode2 = (iHashCode + (resourceIdentifier == null ? 0 : resourceIdentifier.hashCode())) * 31;
        String str = this.secondaryTextModifier;
        int iHashCode3 = (this.primaryButtonText.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        ResourceIdentifier resourceIdentifier2 = this.secondaryButtonText;
        return iHashCode3 + (resourceIdentifier2 != null ? resourceIdentifier2.hashCode() : 0);
    }

    public String toString() {
        return "ActionableContentInput(image=" + this.image + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", secondaryTextModifier=" + this.secondaryTextModifier + ", primaryButtonText=" + this.primaryButtonText + ", secondaryButtonText=" + this.secondaryButtonText + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
