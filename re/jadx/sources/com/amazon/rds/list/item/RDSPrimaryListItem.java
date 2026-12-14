package com.amazon.rds.list.item;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.graphics.drawable.Drawable;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.icon.RDSIcon;
import com.amazon.rds.list.RDSListItem;
import com.facebook.react.uimanager.ViewProps;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSPrimaryListItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001AB\u009b\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u00108\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¤\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020\u00112\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0083\u0004J\n\u0010?\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u0011X\u0096\u0004¢\u0006\n\n\u0002\u0010+\u001a\u0004\b\u0014\u0010*R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001b¨\u0006B"}, d2 = {"Lcom/amazon/rds/list/item/RDSPrimaryListItem;", "Lcom/amazon/rds/list/RDSListItem;", "type", "Lcom/amazon/rds/list/item/RDSPrimaryListItem$Type;", "label", "", "text", "value", "action", "thumbnailDrawable", "Landroid/graphics/drawable/Drawable;", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "rdsIcon", "Lcom/amazon/rds/icon/RDSIcon;", "customIcon", "isChevronPresent", "", ViewProps.BACKGROUND_COLOR, "", "isEnabled", "id", "<init>", "(Lcom/amazon/rds/list/item/RDSPrimaryListItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/amazon/meridian/icon/MeridianIcon$Icon;Lcom/amazon/rds/icon/RDSIcon;Landroid/graphics/drawable/Drawable;ZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rds/list/item/RDSPrimaryListItem$Type;", "getLabel", "()Ljava/lang/String;", "getText", "getValue", "getAction", "getThumbnailDrawable", "()Landroid/graphics/drawable/Drawable;", "getIcon", "()Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "getRdsIcon", "()Lcom/amazon/rds/icon/RDSIcon;", "getCustomIcon", "()Z", "getBackgroundColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/amazon/rds/list/item/RDSPrimaryListItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/amazon/meridian/icon/MeridianIcon$Icon;Lcom/amazon/rds/icon/RDSIcon;Landroid/graphics/drawable/Drawable;ZLjava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/amazon/rds/list/item/RDSPrimaryListItem;", "equals", "other", "", "hashCode", "toString", "Type", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RDSPrimaryListItem implements RDSListItem {
    private final String action;
    private final Integer backgroundColor;
    private final Drawable customIcon;
    private final MeridianIcon.Icon icon;
    private final String id;
    private final boolean isChevronPresent;
    private final Boolean isEnabled;
    private final String label;
    private final RDSIcon rdsIcon;
    private final String text;
    private final Drawable thumbnailDrawable;
    private final Type type;
    private final String value;

    /* JADX INFO: compiled from: RDSPrimaryListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rds/list/item/RDSPrimaryListItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "PARENT", "ACTION", "TOGGLE", "CHECK_BOX", "RADIO_BUTTON", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        PARENT,
        ACTION,
        TOGGLE,
        CHECK_BOX,
        RADIO_BUTTON;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label) {
        this(type, label, null, null, null, null, null, null, null, false, null, null, null, 8188, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str) {
        this(type, label, str, null, null, null, null, null, null, false, null, null, null, 8184, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2) {
        this(type, label, str, str2, null, null, null, null, null, false, null, null, null, 8176, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3) {
        this(type, label, str, str2, str3, null, null, null, null, false, null, null, null, 8160, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable) {
        this(type, label, str, str2, str3, drawable, null, null, null, false, null, null, null, 8128, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon) {
        this(type, label, str, str2, str3, drawable, icon, null, null, false, null, null, null, 8064, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon) {
        this(type, label, str, str2, str3, drawable, icon, rDSIcon, null, false, null, null, null, 7936, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2) {
        this(type, label, str, str2, str3, drawable, icon, rDSIcon, drawable2, false, null, null, null, 7680, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2, boolean z2) {
        this(type, label, str, str2, str3, drawable, icon, rDSIcon, drawable2, z2, null, null, null, 7168, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2, boolean z2, Integer num) {
        this(type, label, str, str2, str3, drawable, icon, rDSIcon, drawable2, z2, num, null, null, 6144, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2, boolean z2, Integer num, Boolean bool) {
        this(type, label, str, str2, str3, drawable, icon, rDSIcon, drawable2, z2, num, bool, null, 4096, null);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
    }

    public RDSPrimaryListItem(Type type, String label, String str, String str2, String str3, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2, boolean z2, Integer num, Boolean bool, String str4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        this.type = type;
        this.label = label;
        this.text = str;
        this.value = str2;
        this.action = str3;
        this.thumbnailDrawable = drawable;
        this.icon = icon;
        this.rdsIcon = rDSIcon;
        this.customIcon = drawable2;
        this.isChevronPresent = z2;
        this.backgroundColor = num;
        this.isEnabled = bool;
        this.id = str4;
    }

    public /* synthetic */ RDSPrimaryListItem(Type type, String str, String str2, String str3, String str4, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2, boolean z2, Integer num, Boolean bool, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : drawable, (i2 & 64) != 0 ? null : icon, (i2 & 128) != 0 ? null : rDSIcon, (i2 & 256) != 0 ? null : drawable2, (i2 & 512) != 0 ? true : z2, (i2 & 1024) != 0 ? null : num, (i2 & 2048) != 0 ? null : bool, (i2 & 4096) != 0 ? null : str5);
    }

    public static /* synthetic */ RDSPrimaryListItem copy$default(RDSPrimaryListItem rDSPrimaryListItem, Type type, String str, String str2, String str3, String str4, Drawable drawable, MeridianIcon.Icon icon, RDSIcon rDSIcon, Drawable drawable2, boolean z2, Integer num, Boolean bool, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = rDSPrimaryListItem.type;
        }
        return rDSPrimaryListItem.copy(type, (i2 & 2) != 0 ? rDSPrimaryListItem.label : str, (i2 & 4) != 0 ? rDSPrimaryListItem.text : str2, (i2 & 8) != 0 ? rDSPrimaryListItem.value : str3, (i2 & 16) != 0 ? rDSPrimaryListItem.action : str4, (i2 & 32) != 0 ? rDSPrimaryListItem.thumbnailDrawable : drawable, (i2 & 64) != 0 ? rDSPrimaryListItem.icon : icon, (i2 & 128) != 0 ? rDSPrimaryListItem.rdsIcon : rDSIcon, (i2 & 256) != 0 ? rDSPrimaryListItem.customIcon : drawable2, (i2 & 512) != 0 ? rDSPrimaryListItem.isChevronPresent : z2, (i2 & 1024) != 0 ? rDSPrimaryListItem.backgroundColor : num, (i2 & 2048) != 0 ? rDSPrimaryListItem.isEnabled : bool, (i2 & 4096) != 0 ? rDSPrimaryListItem.id : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsChevronPresent() {
        return this.isChevronPresent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Drawable getThumbnailDrawable() {
        return this.thumbnailDrawable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RDSIcon getRdsIcon() {
        return this.rdsIcon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Drawable getCustomIcon() {
        return this.customIcon;
    }

    public final RDSPrimaryListItem copy(Type type, String label, String text, String value, String action, Drawable thumbnailDrawable, MeridianIcon.Icon icon, RDSIcon rdsIcon, Drawable customIcon, boolean isChevronPresent, Integer backgroundColor, Boolean isEnabled, String id) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        return new RDSPrimaryListItem(type, label, text, value, action, thumbnailDrawable, icon, rdsIcon, customIcon, isChevronPresent, backgroundColor, isEnabled, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RDSPrimaryListItem)) {
            return false;
        }
        RDSPrimaryListItem rDSPrimaryListItem = (RDSPrimaryListItem) other;
        return this.type == rDSPrimaryListItem.type && Intrinsics.areEqual(this.label, rDSPrimaryListItem.label) && Intrinsics.areEqual(this.text, rDSPrimaryListItem.text) && Intrinsics.areEqual(this.value, rDSPrimaryListItem.value) && Intrinsics.areEqual(this.action, rDSPrimaryListItem.action) && Intrinsics.areEqual(this.thumbnailDrawable, rDSPrimaryListItem.thumbnailDrawable) && this.icon == rDSPrimaryListItem.icon && this.rdsIcon == rDSPrimaryListItem.rdsIcon && Intrinsics.areEqual(this.customIcon, rDSPrimaryListItem.customIcon) && this.isChevronPresent == rDSPrimaryListItem.isChevronPresent && Intrinsics.areEqual(this.backgroundColor, rDSPrimaryListItem.backgroundColor) && Intrinsics.areEqual(this.isEnabled, rDSPrimaryListItem.isEnabled) && Intrinsics.areEqual(this.id, rDSPrimaryListItem.id);
    }

    public final String getAction() {
        return this.action;
    }

    @Override // com.amazon.rds.list.RDSListItem
    public Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Drawable getCustomIcon() {
        return this.customIcon;
    }

    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    @Override // com.amazon.rds.list.RDSListItem
    public String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final RDSIcon getRdsIcon() {
        return this.rdsIcon;
    }

    public final String getText() {
        return this.text;
    }

    public final Drawable getThumbnailDrawable() {
        return this.thumbnailDrawable;
    }

    public final Type getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.label);
        String str = this.text;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.action;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Drawable drawable = this.thumbnailDrawable;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        MeridianIcon.Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        RDSIcon rDSIcon = this.rdsIcon;
        int iHashCode6 = (iHashCode5 + (rDSIcon == null ? 0 : rDSIcon.hashCode())) * 31;
        Drawable drawable2 = this.customIcon;
        int iM2 = J$$ExternalSyntheticOutline0.m((iHashCode6 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31, 31, this.isChevronPresent);
        Integer num = this.backgroundColor;
        int iHashCode7 = (iM2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isEnabled;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.id;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isChevronPresent() {
        return this.isChevronPresent;
    }

    @Override // com.amazon.rds.list.RDSListItem
    public Boolean isEnabled() {
        return this.isEnabled;
    }

    public String toString() {
        Type type = this.type;
        String str = this.label;
        String str2 = this.text;
        String str3 = this.value;
        String str4 = this.action;
        Drawable drawable = this.thumbnailDrawable;
        MeridianIcon.Icon icon = this.icon;
        RDSIcon rDSIcon = this.rdsIcon;
        Drawable drawable2 = this.customIcon;
        boolean z2 = this.isChevronPresent;
        Integer num = this.backgroundColor;
        Boolean bool = this.isEnabled;
        String str5 = this.id;
        StringBuilder sb = new StringBuilder("RDSPrimaryListItem(type=");
        sb.append(type);
        sb.append(", label=");
        sb.append(str);
        sb.append(", text=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", value=", str3, ", action=");
        sb.append(str4);
        sb.append(", thumbnailDrawable=");
        sb.append(drawable);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", rdsIcon=");
        sb.append(rDSIcon);
        sb.append(", customIcon=");
        sb.append(drawable2);
        sb.append(", isChevronPresent=");
        sb.append(z2);
        sb.append(", backgroundColor=");
        sb.append(num);
        sb.append(", isEnabled=");
        sb.append(bool);
        sb.append(", id=");
        return G$$ExternalSyntheticOutline0.m(sb, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
