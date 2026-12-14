package com.amazon.meridian.list;

import a.c$$ExternalSyntheticOutline0;
import android.graphics.drawable.Drawable;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianListItem.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00017B\u0083\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010\"J\u008e\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00101J\u0014\u00102\u001a\u00020\u00102\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"¨\u00068"}, d2 = {"Lcom/amazon/meridian/list/MeridianListItem;", "", "id", "", "type", "Lcom/amazon/meridian/list/MeridianListItem$Type;", "label", "text", "value", "action", "thumbnailDrawable", "Landroid/graphics/drawable/Drawable;", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "customIcon", "checkBox", "", "toggle", "<init>", "(Ljava/lang/String;Lcom/amazon/meridian/list/MeridianListItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/amazon/meridian/icon/MeridianIcon$Icon;Landroid/graphics/drawable/Drawable;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/amazon/meridian/list/MeridianListItem$Type;", "getLabel", "getText", "getValue", "getAction", "getThumbnailDrawable", "()Landroid/graphics/drawable/Drawable;", "getIcon", "()Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "getCustomIcon", "getCheckBox", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getToggle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lcom/amazon/meridian/list/MeridianListItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/amazon/meridian/icon/MeridianIcon$Icon;Landroid/graphics/drawable/Drawable;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/amazon/meridian/list/MeridianListItem;", "equals", "other", "hashCode", "", "toString", "Type", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MeridianListItem {
    private final String action;
    private final Boolean checkBox;
    private final Drawable customIcon;
    private final MeridianIcon.Icon icon;
    private final String id;
    private final String label;
    private final String text;
    private final Drawable thumbnailDrawable;
    private final Boolean toggle;
    private final Type type;
    private final String value;

    /* JADX INFO: compiled from: MeridianListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/meridian/list/MeridianListItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "PARENT", "ACTION", "TOGGLE", "CHECK_BOX", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        PARENT,
        ACTION,
        TOGGLE,
        CHECK_BOX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public MeridianListItem(String str, Type type, String label, String str2, String str3, String str4, Drawable drawable, MeridianIcon.Icon icon, Drawable drawable2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        this.id = str;
        this.type = type;
        this.label = label;
        this.text = str2;
        this.value = str3;
        this.action = str4;
        this.thumbnailDrawable = drawable;
        this.icon = icon;
        this.customIcon = drawable2;
        this.checkBox = bool;
        this.toggle = bool2;
    }

    public /* synthetic */ MeridianListItem(String str, Type type, String str2, String str3, String str4, String str5, Drawable drawable, MeridianIcon.Icon icon, Drawable drawable2, Boolean bool, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, type, str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : drawable, (i2 & 128) != 0 ? null : icon, (i2 & 256) != 0 ? null : drawable2, (i2 & 512) != 0 ? Boolean.FALSE : bool, (i2 & 1024) != 0 ? Boolean.FALSE : bool2);
    }

    public static /* synthetic */ MeridianListItem copy$default(MeridianListItem meridianListItem, String str, Type type, String str2, String str3, String str4, String str5, Drawable drawable, MeridianIcon.Icon icon, Drawable drawable2, Boolean bool, Boolean bool2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = meridianListItem.id;
        }
        if ((i2 & 2) != 0) {
            type = meridianListItem.type;
        }
        if ((i2 & 4) != 0) {
            str2 = meridianListItem.label;
        }
        if ((i2 & 8) != 0) {
            str3 = meridianListItem.text;
        }
        if ((i2 & 16) != 0) {
            str4 = meridianListItem.value;
        }
        if ((i2 & 32) != 0) {
            str5 = meridianListItem.action;
        }
        if ((i2 & 64) != 0) {
            drawable = meridianListItem.thumbnailDrawable;
        }
        if ((i2 & 128) != 0) {
            icon = meridianListItem.icon;
        }
        if ((i2 & 256) != 0) {
            drawable2 = meridianListItem.customIcon;
        }
        if ((i2 & 512) != 0) {
            bool = meridianListItem.checkBox;
        }
        if ((i2 & 1024) != 0) {
            bool2 = meridianListItem.toggle;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        MeridianIcon.Icon icon2 = icon;
        Drawable drawable3 = drawable2;
        String str6 = str5;
        Drawable drawable4 = drawable;
        String str7 = str4;
        String str8 = str2;
        return meridianListItem.copy(str, type, str8, str3, str7, str6, drawable4, icon2, drawable3, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getCheckBox() {
        return this.checkBox;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getToggle() {
        return this.toggle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Drawable getThumbnailDrawable() {
        return this.thumbnailDrawable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Drawable getCustomIcon() {
        return this.customIcon;
    }

    public final MeridianListItem copy(String id, Type type, String label, String text, String value, String action, Drawable thumbnailDrawable, MeridianIcon.Icon icon, Drawable customIcon, Boolean checkBox, Boolean toggle) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(label, "label");
        return new MeridianListItem(id, type, label, text, value, action, thumbnailDrawable, icon, customIcon, checkBox, toggle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeridianListItem)) {
            return false;
        }
        MeridianListItem meridianListItem = (MeridianListItem) other;
        return Intrinsics.areEqual(this.id, meridianListItem.id) && this.type == meridianListItem.type && Intrinsics.areEqual(this.label, meridianListItem.label) && Intrinsics.areEqual(this.text, meridianListItem.text) && Intrinsics.areEqual(this.value, meridianListItem.value) && Intrinsics.areEqual(this.action, meridianListItem.action) && Intrinsics.areEqual(this.thumbnailDrawable, meridianListItem.thumbnailDrawable) && this.icon == meridianListItem.icon && Intrinsics.areEqual(this.customIcon, meridianListItem.customIcon) && Intrinsics.areEqual(this.checkBox, meridianListItem.checkBox) && Intrinsics.areEqual(this.toggle, meridianListItem.toggle);
    }

    public final String getAction() {
        return this.action;
    }

    public final Boolean getCheckBox() {
        return this.checkBox;
    }

    public final Drawable getCustomIcon() {
        return this.customIcon;
    }

    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getText() {
        return this.text;
    }

    public final Drawable getThumbnailDrawable() {
        return this.thumbnailDrawable;
    }

    public final Boolean getToggle() {
        return this.toggle;
    }

    public final Type getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.id;
        int iM = c$$ExternalSyntheticOutline0.m((this.type.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.label);
        String str2 = this.text;
        int iHashCode = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.action;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Drawable drawable = this.thumbnailDrawable;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        MeridianIcon.Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        Drawable drawable2 = this.customIcon;
        int iHashCode6 = (iHashCode5 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Boolean bool = this.checkBox;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.toggle;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        Type type = this.type;
        String str2 = this.label;
        String str3 = this.text;
        String str4 = this.value;
        String str5 = this.action;
        Drawable drawable = this.thumbnailDrawable;
        MeridianIcon.Icon icon = this.icon;
        Drawable drawable2 = this.customIcon;
        Boolean bool = this.checkBox;
        Boolean bool2 = this.toggle;
        StringBuilder sb = new StringBuilder("MeridianListItem(id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(type);
        sb.append(", label=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", text=", str3, ", value=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", action=", str5, ", thumbnailDrawable=");
        sb.append(drawable);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", customIcon=");
        sb.append(drawable2);
        sb.append(", checkBox=");
        sb.append(bool);
        sb.append(", toggle=");
        return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, bool2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
