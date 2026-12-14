package com.amazon.rds.list.item;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rds.ContentSpacing;
import com.amazon.rds.list.RDSListItem;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSCustomListItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jd\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u000eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\f\u0010\u001aR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/amazon/rds/list/item/RDSCustomListItem;", "Lcom/amazon/rds/list/RDSListItem;", "contentView", "Lcom/amazon/rds/list/item/RDSCustomListItemContent;", "contentStartEndSpacing", "Lcom/amazon/rds/ContentSpacing;", "contentTopBottomSpacing", "isChevronPresent", "", "isActionable", ViewProps.BACKGROUND_COLOR, "", "isEnabled", "id", "", "<init>", "(Lcom/amazon/rds/list/item/RDSCustomListItemContent;Lcom/amazon/rds/ContentSpacing;Lcom/amazon/rds/ContentSpacing;ZZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getContentView", "()Lcom/amazon/rds/list/item/RDSCustomListItemContent;", "getContentStartEndSpacing", "()Lcom/amazon/rds/ContentSpacing;", "getContentTopBottomSpacing", "()Z", "getBackgroundColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/amazon/rds/list/item/RDSCustomListItemContent;Lcom/amazon/rds/ContentSpacing;Lcom/amazon/rds/ContentSpacing;ZZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/amazon/rds/list/item/RDSCustomListItem;", "equals", "other", "", "hashCode", "toString", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RDSCustomListItem implements RDSListItem {
    private final Integer backgroundColor;
    private final ContentSpacing contentStartEndSpacing;
    private final ContentSpacing contentTopBottomSpacing;
    private final RDSCustomListItemContent contentView;
    private final String id;
    private final boolean isActionable;
    private final boolean isChevronPresent;
    private final Boolean isEnabled;

    public RDSCustomListItem(RDSCustomListItemContent contentView, ContentSpacing contentStartEndSpacing, ContentSpacing contentTopBottomSpacing, boolean z2, boolean z3, Integer num, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(contentStartEndSpacing, "contentStartEndSpacing");
        Intrinsics.checkNotNullParameter(contentTopBottomSpacing, "contentTopBottomSpacing");
        this.contentView = contentView;
        this.contentStartEndSpacing = contentStartEndSpacing;
        this.contentTopBottomSpacing = contentTopBottomSpacing;
        this.isChevronPresent = z2;
        this.isActionable = z3;
        this.backgroundColor = num;
        this.isEnabled = bool;
        this.id = str;
    }

    public /* synthetic */ RDSCustomListItem(RDSCustomListItemContent rDSCustomListItemContent, ContentSpacing contentSpacing, ContentSpacing contentSpacing2, boolean z2, boolean z3, Integer num, Boolean bool, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(rDSCustomListItemContent, (i2 & 2) != 0 ? ContentSpacing.S400 : contentSpacing, (i2 & 4) != 0 ? ContentSpacing.ListVerticalDefault : contentSpacing2, (i2 & 8) != 0 ? true : z2, (i2 & 16) == 0 ? z3 : true, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : bool, (i2 & 128) != 0 ? null : str);
    }

    public static /* synthetic */ RDSCustomListItem copy$default(RDSCustomListItem rDSCustomListItem, RDSCustomListItemContent rDSCustomListItemContent, ContentSpacing contentSpacing, ContentSpacing contentSpacing2, boolean z2, boolean z3, Integer num, Boolean bool, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rDSCustomListItemContent = rDSCustomListItem.contentView;
        }
        if ((i2 & 2) != 0) {
            contentSpacing = rDSCustomListItem.contentStartEndSpacing;
        }
        if ((i2 & 4) != 0) {
            contentSpacing2 = rDSCustomListItem.contentTopBottomSpacing;
        }
        if ((i2 & 8) != 0) {
            z2 = rDSCustomListItem.isChevronPresent;
        }
        if ((i2 & 16) != 0) {
            z3 = rDSCustomListItem.isActionable;
        }
        if ((i2 & 32) != 0) {
            num = rDSCustomListItem.backgroundColor;
        }
        if ((i2 & 64) != 0) {
            bool = rDSCustomListItem.isEnabled;
        }
        if ((i2 & 128) != 0) {
            str = rDSCustomListItem.id;
        }
        Boolean bool2 = bool;
        String str2 = str;
        boolean z4 = z3;
        Integer num2 = num;
        return rDSCustomListItem.copy(rDSCustomListItemContent, contentSpacing, contentSpacing2, z2, z4, num2, bool2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RDSCustomListItemContent getContentView() {
        return this.contentView;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentSpacing getContentStartEndSpacing() {
        return this.contentStartEndSpacing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentSpacing getContentTopBottomSpacing() {
        return this.contentTopBottomSpacing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsChevronPresent() {
        return this.isChevronPresent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsActionable() {
        return this.isActionable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final RDSCustomListItem copy(RDSCustomListItemContent contentView, ContentSpacing contentStartEndSpacing, ContentSpacing contentTopBottomSpacing, boolean isChevronPresent, boolean isActionable, Integer backgroundColor, Boolean isEnabled, String id) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(contentStartEndSpacing, "contentStartEndSpacing");
        Intrinsics.checkNotNullParameter(contentTopBottomSpacing, "contentTopBottomSpacing");
        return new RDSCustomListItem(contentView, contentStartEndSpacing, contentTopBottomSpacing, isChevronPresent, isActionable, backgroundColor, isEnabled, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RDSCustomListItem)) {
            return false;
        }
        RDSCustomListItem rDSCustomListItem = (RDSCustomListItem) other;
        return Intrinsics.areEqual(this.contentView, rDSCustomListItem.contentView) && this.contentStartEndSpacing == rDSCustomListItem.contentStartEndSpacing && this.contentTopBottomSpacing == rDSCustomListItem.contentTopBottomSpacing && this.isChevronPresent == rDSCustomListItem.isChevronPresent && this.isActionable == rDSCustomListItem.isActionable && Intrinsics.areEqual(this.backgroundColor, rDSCustomListItem.backgroundColor) && Intrinsics.areEqual(this.isEnabled, rDSCustomListItem.isEnabled) && Intrinsics.areEqual(this.id, rDSCustomListItem.id);
    }

    @Override // com.amazon.rds.list.RDSListItem
    public Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ContentSpacing getContentStartEndSpacing() {
        return this.contentStartEndSpacing;
    }

    public final ContentSpacing getContentTopBottomSpacing() {
        return this.contentTopBottomSpacing;
    }

    public final RDSCustomListItemContent getContentView() {
        return this.contentView;
    }

    @Override // com.amazon.rds.list.RDSListItem
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.contentTopBottomSpacing.hashCode() + ((this.contentStartEndSpacing.hashCode() + (this.contentView.hashCode() * 31)) * 31)) * 31, 31, this.isChevronPresent), 31, this.isActionable);
        Integer num = this.backgroundColor;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.id;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isActionable() {
        return this.isActionable;
    }

    public final boolean isChevronPresent() {
        return this.isChevronPresent;
    }

    @Override // com.amazon.rds.list.RDSListItem
    public Boolean isEnabled() {
        return this.isEnabled;
    }

    public String toString() {
        return "RDSCustomListItem(contentView=" + this.contentView + ", contentStartEndSpacing=" + this.contentStartEndSpacing + ", contentTopBottomSpacing=" + this.contentTopBottomSpacing + ", isChevronPresent=" + this.isChevronPresent + ", isActionable=" + this.isActionable + ", backgroundColor=" + this.backgroundColor + ", isEnabled=" + this.isEnabled + ", id=" + this.id + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
