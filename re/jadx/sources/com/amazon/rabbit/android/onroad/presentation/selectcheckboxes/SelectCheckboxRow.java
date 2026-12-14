package com.amazon.rabbit.android.onroad.presentation.selectcheckboxes;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import com.amazon.treeadapter.TreeNodeValue;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectCheckboxRow.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "<init>", "()V", "Substop", "SelectableCheckboxRow", "SelectableRadioRow", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableCheckboxRow;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableRadioRow;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$Substop;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectCheckboxRow implements TreeNodeValue {

    /* JADX INFO: compiled from: SelectCheckboxRow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableCheckboxRow;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "isSelected", "", "()Z", "setSelected", "(Z)V", "iconStyle", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "getIconStyle", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "setIconStyle", "(Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;)V", "Package", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableCheckboxRow$Package;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class SelectableCheckboxRow extends SelectCheckboxRow {

        /* JADX INFO: compiled from: SelectCheckboxRow.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010 \u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableCheckboxRow$Package;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableCheckboxRow;", "id", "", "isSelected", "", MetricsConstants.DESCRIPTION, OptionalModuleUtils.BARCODE, "iconStyle", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;)V", "getId", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "getDescription", "getBarcode", "getIconStyle", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "setIconStyle", "(Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;)V", "isSameItemAs", "other", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Package extends SelectableCheckboxRow {
            private final String barcode;
            private final String description;
            private IconStyle iconStyle;
            private final String id;
            private boolean isSelected;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Package(String id, boolean z2, String description, String barcode, IconStyle iconStyle) {
                super(null);
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(barcode, "barcode");
                this.id = id;
                this.isSelected = z2;
                this.description = description;
                this.barcode = barcode;
                this.iconStyle = iconStyle;
            }

            public /* synthetic */ Package(String str, boolean z2, String str2, String str3, IconStyle iconStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, z2, str2, str3, (i2 & 16) != 0 ? null : iconStyle);
            }

            public static /* synthetic */ Package copy$default(Package r0, String str, boolean z2, String str2, String str3, IconStyle iconStyle, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = r0.id;
                }
                if ((i2 & 2) != 0) {
                    z2 = r0.isSelected;
                }
                if ((i2 & 4) != 0) {
                    str2 = r0.description;
                }
                if ((i2 & 8) != 0) {
                    str3 = r0.barcode;
                }
                if ((i2 & 16) != 0) {
                    iconStyle = r0.iconStyle;
                }
                IconStyle iconStyle2 = iconStyle;
                String str4 = str2;
                return r0.copy(str, z2, str4, str3, iconStyle2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsSelected() {
                return this.isSelected;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getBarcode() {
                return this.barcode;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final IconStyle getIconStyle() {
                return this.iconStyle;
            }

            public final Package copy(String id, boolean isSelected, String description, String barcode, IconStyle iconStyle) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(barcode, "barcode");
                return new Package(id, isSelected, description, barcode, iconStyle);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Package)) {
                    return false;
                }
                Package r5 = (Package) other;
                return Intrinsics.areEqual(this.id, r5.id) && this.isSelected == r5.isSelected && Intrinsics.areEqual(this.description, r5.description) && Intrinsics.areEqual(this.barcode, r5.barcode) && Intrinsics.areEqual(this.iconStyle, r5.iconStyle);
            }

            public final String getBarcode() {
                return this.barcode;
            }

            public final String getDescription() {
                return this.description;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableCheckboxRow
            public IconStyle getIconStyle() {
                return this.iconStyle;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableCheckboxRow
            public String getId() {
                return this.id;
            }

            public int hashCode() {
                int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.isSelected), 31, this.description), 31, this.barcode);
                IconStyle iconStyle = this.iconStyle;
                return iM + (iconStyle == null ? 0 : iconStyle.hashCode());
            }

            @Override // com.amazon.treeadapter.TreeNodeValue
            public boolean isSameItemAs(Object other) {
                Intrinsics.checkNotNullParameter(other, "other");
                String id = getId();
                Package r3 = other instanceof Package ? (Package) other : null;
                return Intrinsics.areEqual(id, r3 != null ? r3.getId() : null);
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableCheckboxRow
            public boolean isSelected() {
                return this.isSelected;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableCheckboxRow
            public void setIconStyle(IconStyle iconStyle) {
                this.iconStyle = iconStyle;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableCheckboxRow
            public void setSelected(boolean z2) {
                this.isSelected = z2;
            }

            public String toString() {
                String str = this.id;
                boolean z2 = this.isSelected;
                String str2 = this.description;
                String str3 = this.barcode;
                IconStyle iconStyle = this.iconStyle;
                StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("Package(id=", str, ", isSelected=", ", description=", z2);
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", barcode=", str3, ", iconStyle=");
                sbM.append(iconStyle);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        private SelectableCheckboxRow() {
            super(null);
        }

        public /* synthetic */ SelectableCheckboxRow(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract IconStyle getIconStyle();

        public abstract String getId();

        public abstract boolean isSelected();

        public abstract void setIconStyle(IconStyle iconStyle);

        public abstract void setSelected(boolean z2);
    }

    /* JADX INFO: compiled from: SelectCheckboxRow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableRadioRow;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "isSelected", "", "()Z", "setSelected", "(Z)V", "iconStyle", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "getIconStyle", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "setIconStyle", "(Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;)V", "Package", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableRadioRow$Package;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class SelectableRadioRow extends SelectCheckboxRow {

        /* JADX INFO: compiled from: SelectCheckboxRow.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010 \u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableRadioRow$Package;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$SelectableRadioRow;", "id", "", "isSelected", "", MetricsConstants.DESCRIPTION, OptionalModuleUtils.BARCODE, "iconStyle", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;)V", "getId", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "getDescription", "getBarcode", "getIconStyle", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "setIconStyle", "(Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;)V", "isSameItemAs", "other", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Package extends SelectableRadioRow {
            private final String barcode;
            private final String description;
            private IconStyle iconStyle;
            private final String id;
            private boolean isSelected;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Package(String id, boolean z2, String description, String barcode, IconStyle iconStyle) {
                super(null);
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(barcode, "barcode");
                this.id = id;
                this.isSelected = z2;
                this.description = description;
                this.barcode = barcode;
                this.iconStyle = iconStyle;
            }

            public /* synthetic */ Package(String str, boolean z2, String str2, String str3, IconStyle iconStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, z2, str2, str3, (i2 & 16) != 0 ? null : iconStyle);
            }

            public static /* synthetic */ Package copy$default(Package r0, String str, boolean z2, String str2, String str3, IconStyle iconStyle, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = r0.id;
                }
                if ((i2 & 2) != 0) {
                    z2 = r0.isSelected;
                }
                if ((i2 & 4) != 0) {
                    str2 = r0.description;
                }
                if ((i2 & 8) != 0) {
                    str3 = r0.barcode;
                }
                if ((i2 & 16) != 0) {
                    iconStyle = r0.iconStyle;
                }
                IconStyle iconStyle2 = iconStyle;
                String str4 = str2;
                return r0.copy(str, z2, str4, str3, iconStyle2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIsSelected() {
                return this.isSelected;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getBarcode() {
                return this.barcode;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final IconStyle getIconStyle() {
                return this.iconStyle;
            }

            public final Package copy(String id, boolean isSelected, String description, String barcode, IconStyle iconStyle) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(barcode, "barcode");
                return new Package(id, isSelected, description, barcode, iconStyle);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Package)) {
                    return false;
                }
                Package r5 = (Package) other;
                return Intrinsics.areEqual(this.id, r5.id) && this.isSelected == r5.isSelected && Intrinsics.areEqual(this.description, r5.description) && Intrinsics.areEqual(this.barcode, r5.barcode) && Intrinsics.areEqual(this.iconStyle, r5.iconStyle);
            }

            public final String getBarcode() {
                return this.barcode;
            }

            public final String getDescription() {
                return this.description;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableRadioRow
            public IconStyle getIconStyle() {
                return this.iconStyle;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableRadioRow
            public String getId() {
                return this.id;
            }

            public int hashCode() {
                int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.isSelected), 31, this.description), 31, this.barcode);
                IconStyle iconStyle = this.iconStyle;
                return iM + (iconStyle == null ? 0 : iconStyle.hashCode());
            }

            @Override // com.amazon.treeadapter.TreeNodeValue
            public boolean isSameItemAs(Object other) {
                Intrinsics.checkNotNullParameter(other, "other");
                String id = getId();
                Package r3 = other instanceof Package ? (Package) other : null;
                return Intrinsics.areEqual(id, r3 != null ? r3.getId() : null);
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableRadioRow
            public boolean isSelected() {
                return this.isSelected;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableRadioRow
            public void setIconStyle(IconStyle iconStyle) {
                this.iconStyle = iconStyle;
            }

            @Override // com.amazon.rabbit.android.onroad.presentation.selectcheckboxes.SelectCheckboxRow.SelectableRadioRow
            public void setSelected(boolean z2) {
                this.isSelected = z2;
            }

            public String toString() {
                String str = this.id;
                boolean z2 = this.isSelected;
                String str2 = this.description;
                String str3 = this.barcode;
                IconStyle iconStyle = this.iconStyle;
                StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("Package(id=", str, ", isSelected=", ", description=", z2);
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", barcode=", str3, ", iconStyle=");
                sbM.append(iconStyle);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        private SelectableRadioRow() {
            super(null);
        }

        public /* synthetic */ SelectableRadioRow(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract IconStyle getIconStyle();

        public abstract String getId();

        public abstract boolean isSelected();

        public abstract void setIconStyle(IconStyle iconStyle);

        public abstract void setSelected(boolean z2);
    }

    /* JADX INFO: compiled from: SelectCheckboxRow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow$Substop;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow;", LocationFusionMetricConstants.KEY_SUBSTOP_INDEX, "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "recipientName", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getSubstopIndex", "()I", "getAddress", "()Ljava/lang/String;", "getRecipientName", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "copy", "equals", "hashCode", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Substop extends SelectCheckboxRow {
        private final String address;
        private final String recipientName;
        private final int substopIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Substop(int i2, String address, String recipientName) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(recipientName, "recipientName");
            this.substopIndex = i2;
            this.address = address;
            this.recipientName = recipientName;
        }

        public static /* synthetic */ Substop copy$default(Substop substop, int i2, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = substop.substopIndex;
            }
            if ((i3 & 2) != 0) {
                str = substop.address;
            }
            if ((i3 & 4) != 0) {
                str2 = substop.recipientName;
            }
            return substop.copy(i2, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSubstopIndex() {
            return this.substopIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRecipientName() {
            return this.recipientName;
        }

        public final Substop copy(int substopIndex, String address, String recipientName) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(recipientName, "recipientName");
            return new Substop(substopIndex, address, recipientName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Substop)) {
                return false;
            }
            Substop substop = (Substop) other;
            return this.substopIndex == substop.substopIndex && Intrinsics.areEqual(this.address, substop.address) && Intrinsics.areEqual(this.recipientName, substop.recipientName);
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getRecipientName() {
            return this.recipientName;
        }

        public final int getSubstopIndex() {
            return this.substopIndex;
        }

        public int hashCode() {
            return this.recipientName.hashCode() + c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.substopIndex) * 31, 31, this.address);
        }

        @Override // com.amazon.treeadapter.TreeNodeValue
        public boolean isSameItemAs(Object other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        public String toString() {
            int i2 = this.substopIndex;
            String str = this.address;
            return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(i2, "Substop(substopIndex=", ", address=", str, ", recipientName="), this.recipientName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SelectCheckboxRow() {
    }

    public /* synthetic */ SelectCheckboxRow(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
