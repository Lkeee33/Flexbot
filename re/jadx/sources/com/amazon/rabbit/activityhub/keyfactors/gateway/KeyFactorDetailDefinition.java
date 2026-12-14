package com.amazon.rabbit.activityhub.keyfactors.gateway;

import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.keyfactors.model.KeyFactorDetailType;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyFactorDetailDefinitionsGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/activityhub/keyfactors/gateway/KeyFactorDetailDefinition;", "", "keyFactorDetailType", "Lcom/amazon/rabbit/activityhub/keyfactors/model/KeyFactorDetailType;", "titleId", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "parentTitleId", "iconId", "", "headerImage", "colourId", "bodyTextId", "<init>", "(Lcom/amazon/rabbit/activityhub/keyfactors/model/KeyFactorDetailType;Lcom/amazon/rabbit/activityhub/resources/StringKey;Lcom/amazon/rabbit/activityhub/resources/StringKey;IIILcom/amazon/rabbit/activityhub/resources/StringKey;)V", "getKeyFactorDetailType", "()Lcom/amazon/rabbit/activityhub/keyfactors/model/KeyFactorDetailType;", "getTitleId", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getParentTitleId", "getIconId", "()I", "getHeaderImage", "getColourId", "getBodyTextId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class KeyFactorDetailDefinition {
    public static final int $stable = 0;
    private final StringKey bodyTextId;
    private final int colourId;
    private final int headerImage;
    private final int iconId;
    private final KeyFactorDetailType keyFactorDetailType;
    private final StringKey parentTitleId;
    private final StringKey titleId;

    public KeyFactorDetailDefinition(KeyFactorDetailType keyFactorDetailType, StringKey titleId, StringKey parentTitleId, int i2, int i3, int i4, StringKey bodyTextId) {
        Intrinsics.checkNotNullParameter(keyFactorDetailType, "keyFactorDetailType");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(parentTitleId, "parentTitleId");
        Intrinsics.checkNotNullParameter(bodyTextId, "bodyTextId");
        this.keyFactorDetailType = keyFactorDetailType;
        this.titleId = titleId;
        this.parentTitleId = parentTitleId;
        this.iconId = i2;
        this.headerImage = i3;
        this.colourId = i4;
        this.bodyTextId = bodyTextId;
    }

    public static /* synthetic */ KeyFactorDetailDefinition copy$default(KeyFactorDetailDefinition keyFactorDetailDefinition, KeyFactorDetailType keyFactorDetailType, StringKey stringKey, StringKey stringKey2, int i2, int i3, int i4, StringKey stringKey3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            keyFactorDetailType = keyFactorDetailDefinition.keyFactorDetailType;
        }
        if ((i5 & 2) != 0) {
            stringKey = keyFactorDetailDefinition.titleId;
        }
        if ((i5 & 4) != 0) {
            stringKey2 = keyFactorDetailDefinition.parentTitleId;
        }
        if ((i5 & 8) != 0) {
            i2 = keyFactorDetailDefinition.iconId;
        }
        if ((i5 & 16) != 0) {
            i3 = keyFactorDetailDefinition.headerImage;
        }
        if ((i5 & 32) != 0) {
            i4 = keyFactorDetailDefinition.colourId;
        }
        if ((i5 & 64) != 0) {
            stringKey3 = keyFactorDetailDefinition.bodyTextId;
        }
        int i6 = i4;
        StringKey stringKey4 = stringKey3;
        int i7 = i3;
        StringKey stringKey5 = stringKey2;
        return keyFactorDetailDefinition.copy(keyFactorDetailType, stringKey, stringKey5, i2, i7, i6, stringKey4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final KeyFactorDetailType getKeyFactorDetailType() {
        return this.keyFactorDetailType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StringKey getTitleId() {
        return this.titleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StringKey getParentTitleId() {
        return this.parentTitleId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIconId() {
        return this.iconId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getColourId() {
        return this.colourId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final StringKey getBodyTextId() {
        return this.bodyTextId;
    }

    public final KeyFactorDetailDefinition copy(KeyFactorDetailType keyFactorDetailType, StringKey titleId, StringKey parentTitleId, int iconId, int headerImage, int colourId, StringKey bodyTextId) {
        Intrinsics.checkNotNullParameter(keyFactorDetailType, "keyFactorDetailType");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(parentTitleId, "parentTitleId");
        Intrinsics.checkNotNullParameter(bodyTextId, "bodyTextId");
        return new KeyFactorDetailDefinition(keyFactorDetailType, titleId, parentTitleId, iconId, headerImage, colourId, bodyTextId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyFactorDetailDefinition)) {
            return false;
        }
        KeyFactorDetailDefinition keyFactorDetailDefinition = (KeyFactorDetailDefinition) other;
        return this.keyFactorDetailType == keyFactorDetailDefinition.keyFactorDetailType && this.titleId == keyFactorDetailDefinition.titleId && this.parentTitleId == keyFactorDetailDefinition.parentTitleId && this.iconId == keyFactorDetailDefinition.iconId && this.headerImage == keyFactorDetailDefinition.headerImage && this.colourId == keyFactorDetailDefinition.colourId && this.bodyTextId == keyFactorDetailDefinition.bodyTextId;
    }

    public final StringKey getBodyTextId() {
        return this.bodyTextId;
    }

    public final int getColourId() {
        return this.colourId;
    }

    public final int getHeaderImage() {
        return this.headerImage;
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final KeyFactorDetailType getKeyFactorDetailType() {
        return this.keyFactorDetailType;
    }

    public final StringKey getParentTitleId() {
        return this.parentTitleId;
    }

    public final StringKey getTitleId() {
        return this.titleId;
    }

    public int hashCode() {
        return this.bodyTextId.hashCode() + F$$ExternalSyntheticOutline0.m(this.colourId, F$$ExternalSyntheticOutline0.m(this.headerImage, F$$ExternalSyntheticOutline0.m(this.iconId, (this.parentTitleId.hashCode() + ((this.titleId.hashCode() + (this.keyFactorDetailType.hashCode() * 31)) * 31)) * 31, 31), 31), 31);
    }

    public String toString() {
        KeyFactorDetailType keyFactorDetailType = this.keyFactorDetailType;
        StringKey stringKey = this.titleId;
        StringKey stringKey2 = this.parentTitleId;
        int i2 = this.iconId;
        int i3 = this.headerImage;
        int i4 = this.colourId;
        StringKey stringKey3 = this.bodyTextId;
        StringBuilder sb = new StringBuilder("KeyFactorDetailDefinition(keyFactorDetailType=");
        sb.append(keyFactorDetailType);
        sb.append(", titleId=");
        sb.append(stringKey);
        sb.append(", parentTitleId=");
        sb.append(stringKey2);
        sb.append(", iconId=");
        sb.append(i2);
        sb.append(", headerImage=");
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", colourId=", ", bodyTextId=", sb);
        sb.append(stringKey3);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
