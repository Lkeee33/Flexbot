package com.amazon.flex.scheduling.data.offer.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.flex.scheduling.R;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import com.facebook.common.util.UriUtil;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: SchedulingExtension.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "<init>", "()V", "HeaderModification", "RenderCheckInTimeView", "TimeRangeModification", "PriceModification", "DayHeaderModification", "SuppressRejectConfirmationModification", "SuppressSecondaryFooterButtonModification", "ShowOfferExpiryBanner", "PrimaryFooterButtonTypeModification", "MeridianTextSizeOverrides", "RenderWorkOfferDetails", "RenderRouteDetails", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SchedulingUIExtension extends ParcelableSchedulingExtension {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$DayHeaderModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "hideAcceptByVerbiage", "", "<init>", "(Z)V", "getHideAcceptByVerbiage", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DayHeaderModification extends ParcelableSchedulingExtension {
        private final boolean hideAcceptByVerbiage;
        public static final Parcelable.Creator<DayHeaderModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DayHeaderModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DayHeaderModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new DayHeaderModification(parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DayHeaderModification[] newArray(int i2) {
                return new DayHeaderModification[i2];
            }
        }

        public DayHeaderModification(boolean z2) {
            super(null);
            this.hideAcceptByVerbiage = z2;
        }

        public static /* synthetic */ DayHeaderModification copy$default(DayHeaderModification dayHeaderModification, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = dayHeaderModification.hideAcceptByVerbiage;
            }
            return dayHeaderModification.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getHideAcceptByVerbiage() {
            return this.hideAcceptByVerbiage;
        }

        public final DayHeaderModification copy(boolean hideAcceptByVerbiage) {
            return new DayHeaderModification(hideAcceptByVerbiage);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DayHeaderModification) && this.hideAcceptByVerbiage == ((DayHeaderModification) other).hideAcceptByVerbiage;
        }

        public final boolean getHideAcceptByVerbiage() {
            return this.hideAcceptByVerbiage;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hideAcceptByVerbiage);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("DayHeaderModification(hideAcceptByVerbiage=", CrashDetailKeys.CLOSED_PARENTHESIS, this.hideAcceptByVerbiage);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.hideAcceptByVerbiage ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001c\u001d\u001e\u001fB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006 "}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;", "titleRes", "", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;I)V", "getMode", "()Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;", "getTitleRes", "()I", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Mode", "ToolbarButton", "ToolbarButtonType", "ToolbarButtonAction", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HeaderModification extends ParcelableSchedulingExtension {
        private final Mode mode;
        private final int titleRes;
        public static final Parcelable.Creator<HeaderModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<HeaderModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HeaderModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HeaderModification((Mode) parcel.readParcelable(HeaderModification.class.getClassLoader()), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HeaderModification[] newArray(int i2) {
                return new HeaderModification[i2];
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;", "Landroid/os/Parcelable;", "<init>", "()V", "Toolbar", "HeaderWithTitleAndDismissButton", "Hidden", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode$HeaderWithTitleAndDismissButton;", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode$Hidden;", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode$Toolbar;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static abstract class Mode implements Parcelable {
            public static final int $stable = 0;

            /* JADX INFO: compiled from: SchedulingExtension.kt */
            @StabilityInferred(parameters = 0)
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode$HeaderWithTitleAndDismissButton;", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class HeaderWithTitleAndDismissButton extends Mode {
                public static final HeaderWithTitleAndDismissButton INSTANCE = new HeaderWithTitleAndDismissButton();
                public static final Parcelable.Creator<HeaderWithTitleAndDismissButton> CREATOR = new Creator();
                public static final int $stable = 8;

                /* JADX INFO: compiled from: SchedulingExtension.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<HeaderWithTitleAndDismissButton> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final HeaderWithTitleAndDismissButton createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        parcel.readInt();
                        return HeaderWithTitleAndDismissButton.INSTANCE;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final HeaderWithTitleAndDismissButton[] newArray(int i2) {
                        return new HeaderWithTitleAndDismissButton[i2];
                    }
                }

                private HeaderWithTitleAndDismissButton() {
                    super(null);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof HeaderWithTitleAndDismissButton);
                }

                public int hashCode() {
                    return 1330457108;
                }

                public String toString() {
                    return "HeaderWithTitleAndDismissButton";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(1);
                }
            }

            /* JADX INFO: compiled from: SchedulingExtension.kt */
            @StabilityInferred(parameters = 0)
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode$Hidden;", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class Hidden extends Mode {
                public static final Hidden INSTANCE = new Hidden();
                public static final Parcelable.Creator<Hidden> CREATOR = new Creator();
                public static final int $stable = 8;

                /* JADX INFO: compiled from: SchedulingExtension.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<Hidden> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Hidden createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        parcel.readInt();
                        return Hidden.INSTANCE;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Hidden[] newArray(int i2) {
                        return new Hidden[i2];
                    }
                }

                private Hidden() {
                    super(null);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof Hidden);
                }

                public int hashCode() {
                    return -710606496;
                }

                public String toString() {
                    return "Hidden";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(1);
                }
            }

            /* JADX INFO: compiled from: SchedulingExtension.kt */
            @StabilityInferred(parameters = 0)
            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode$Toolbar;", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$Mode;", "toolbarButtons", "", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButton;", "<init>", "(Ljava/util/List;)V", "getToolbarButtons", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class Toolbar extends Mode {
                private final List<ToolbarButton> toolbarButtons;
                public static final Parcelable.Creator<Toolbar> CREATOR = new Creator();
                public static final int $stable = 8;

                /* JADX INFO: compiled from: SchedulingExtension.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class Creator implements Parcelable.Creator<Toolbar> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Toolbar createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        int i2 = parcel.readInt();
                        ArrayList arrayList = new ArrayList(i2);
                        int iM = 0;
                        while (iM != i2) {
                            iM = EesSyncManager$$ExternalSyntheticLambda0.m(ToolbarButton.CREATOR, parcel, arrayList, iM, 1);
                        }
                        return new Toolbar(arrayList);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Toolbar[] newArray(int i2) {
                        return new Toolbar[i2];
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public Toolbar() {
                    this(null, 1, 0 == true ? 1 : 0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Toolbar(List<ToolbarButton> toolbarButtons) {
                    super(null);
                    Intrinsics.checkNotNullParameter(toolbarButtons, "toolbarButtons");
                    this.toolbarButtons = toolbarButtons;
                }

                public /* synthetic */ Toolbar(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Toolbar copy$default(Toolbar toolbar, List list, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        list = toolbar.toolbarButtons;
                    }
                    return toolbar.copy(list);
                }

                public final List<ToolbarButton> component1() {
                    return this.toolbarButtons;
                }

                public final Toolbar copy(List<ToolbarButton> toolbarButtons) {
                    Intrinsics.checkNotNullParameter(toolbarButtons, "toolbarButtons");
                    return new Toolbar(toolbarButtons);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Toolbar) && Intrinsics.areEqual(this.toolbarButtons, ((Toolbar) other).toolbarButtons);
                }

                public final List<ToolbarButton> getToolbarButtons() {
                    return this.toolbarButtons;
                }

                public int hashCode() {
                    return this.toolbarButtons.hashCode();
                }

                public String toString() {
                    return j$a$$ExternalSyntheticOutline1.m("Toolbar(toolbarButtons=", CrashDetailKeys.CLOSED_PARENTHESIS, this.toolbarButtons);
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.toolbarButtons, dest);
                    while (itM.hasNext()) {
                        ((ToolbarButton) itM.next()).writeToParcel(dest, flags);
                    }
                }
            }

            private Mode() {
            }

            public /* synthetic */ Mode(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButton;", "Landroid/os/Parcelable;", "type", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonType;", "action", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonAction;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonType;Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonAction;)V", "getType", "()Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonType;", "getAction", "()Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonAction;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ToolbarButton implements Parcelable {
            private final ToolbarButtonAction action;
            private final ToolbarButtonType type;
            public static final Parcelable.Creator<ToolbarButton> CREATOR = new Creator();
            public static final int $stable = 8;

            /* JADX INFO: compiled from: SchedulingExtension.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ToolbarButton> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ToolbarButton createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new ToolbarButton(ToolbarButtonType.valueOf(parcel.readString()), ToolbarButtonAction.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ToolbarButton[] newArray(int i2) {
                    return new ToolbarButton[i2];
                }
            }

            public ToolbarButton(ToolbarButtonType type, ToolbarButtonAction action) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(action, "action");
                this.type = type;
                this.action = action;
            }

            public static /* synthetic */ ToolbarButton copy$default(ToolbarButton toolbarButton, ToolbarButtonType toolbarButtonType, ToolbarButtonAction toolbarButtonAction, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    toolbarButtonType = toolbarButton.type;
                }
                if ((i2 & 2) != 0) {
                    toolbarButtonAction = toolbarButton.action;
                }
                return toolbarButton.copy(toolbarButtonType, toolbarButtonAction);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ToolbarButtonType getType() {
                return this.type;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ToolbarButtonAction getAction() {
                return this.action;
            }

            public final ToolbarButton copy(ToolbarButtonType type, ToolbarButtonAction action) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(action, "action");
                return new ToolbarButton(type, action);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ToolbarButton)) {
                    return false;
                }
                ToolbarButton toolbarButton = (ToolbarButton) other;
                return this.type == toolbarButton.type && this.action == toolbarButton.action;
            }

            public final ToolbarButtonAction getAction() {
                return this.action;
            }

            public final ToolbarButtonType getType() {
                return this.type;
            }

            public int hashCode() {
                return this.action.hashCode() + (this.type.hashCode() * 31);
            }

            public String toString() {
                return "ToolbarButton(type=" + this.type + ", action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.type.name());
                dest.writeString(this.action.name());
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonAction;", "", "<init>", "(Ljava/lang/String;I)V", "SCREEN_DISMISS", "OFFER_SECONDARY_ACTION", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ToolbarButtonAction {
            SCREEN_DISMISS,
            OFFER_SECONDARY_ACTION;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ToolbarButtonAction> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$HeaderModification$ToolbarButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "BACK_BUTTON", "CLOSE_BUTTON", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ToolbarButtonType {
            BACK_BUTTON,
            CLOSE_BUTTON;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ToolbarButtonType> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public HeaderModification() {
            this(null, 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderModification(Mode mode, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
            this.titleRes = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ HeaderModification(Mode mode, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? new Mode.Toolbar(null, 1, 0 == true ? 1 : 0) : mode, (i3 & 2) != 0 ? R.string.OD_title : i2);
        }

        public static /* synthetic */ HeaderModification copy$default(HeaderModification headerModification, Mode mode, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mode = headerModification.mode;
            }
            if ((i3 & 2) != 0) {
                i2 = headerModification.titleRes;
            }
            return headerModification.copy(mode, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTitleRes() {
            return this.titleRes;
        }

        public final HeaderModification copy(Mode mode, int titleRes) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new HeaderModification(mode, titleRes);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderModification)) {
                return false;
            }
            HeaderModification headerModification = (HeaderModification) other;
            return Intrinsics.areEqual(this.mode, headerModification.mode) && this.titleRes == headerModification.titleRes;
        }

        public final Mode getMode() {
            return this.mode;
        }

        public final int getTitleRes() {
            return this.titleRes;
        }

        public int hashCode() {
            return Integer.hashCode(this.titleRes) + (this.mode.hashCode() * 31);
        }

        public String toString() {
            return "HeaderModification(mode=" + this.mode + ", titleRes=" + this.titleRes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.mode, flags);
            dest.writeInt(this.titleRes);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$MeridianTextSizeOverrides;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "textOverrides", "", "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$MeridianTextSizeOverrides$MeridianTextSizeOverride;", "<init>", "(Ljava/util/List;)V", "getTextOverrides", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MeridianTextSizeOverride", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MeridianTextSizeOverrides extends ParcelableSchedulingExtension {
        private final List<MeridianTextSizeOverride> textOverrides;
        public static final Parcelable.Creator<MeridianTextSizeOverrides> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MeridianTextSizeOverrides> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MeridianTextSizeOverrides createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int iM = 0;
                while (iM != i2) {
                    iM = EesSyncManager$$ExternalSyntheticLambda0.m(MeridianTextSizeOverride.CREATOR, parcel, arrayList, iM, 1);
                }
                return new MeridianTextSizeOverrides(arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MeridianTextSizeOverrides[] newArray(int i2) {
                return new MeridianTextSizeOverrides[i2];
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0003J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$MeridianTextSizeOverrides$MeridianTextSizeOverride;", "Landroid/os/Parcelable;", UriUtil.LOCAL_RESOURCE_SCHEME, "", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/meridian/text/MeridianText$Type;", "<init>", "(ILcom/amazon/meridian/text/MeridianText$Type;)V", "getRes", "()I", "getSize", "()Lcom/amazon/meridian/text/MeridianText$Type;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class MeridianTextSizeOverride implements Parcelable {
            private final int res;
            private final MeridianText.Type size;
            public static final Parcelable.Creator<MeridianTextSizeOverride> CREATOR = new Creator();
            public static final int $stable = 8;

            /* JADX INFO: compiled from: SchedulingExtension.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<MeridianTextSizeOverride> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MeridianTextSizeOverride createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new MeridianTextSizeOverride(parcel.readInt(), MeridianText.Type.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MeridianTextSizeOverride[] newArray(int i2) {
                    return new MeridianTextSizeOverride[i2];
                }
            }

            public MeridianTextSizeOverride(int i2, MeridianText.Type size) {
                Intrinsics.checkNotNullParameter(size, "size");
                this.res = i2;
                this.size = size;
            }

            public static /* synthetic */ MeridianTextSizeOverride copy$default(MeridianTextSizeOverride meridianTextSizeOverride, int i2, MeridianText.Type type, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i2 = meridianTextSizeOverride.res;
                }
                if ((i3 & 2) != 0) {
                    type = meridianTextSizeOverride.size;
                }
                return meridianTextSizeOverride.copy(i2, type);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getRes() {
                return this.res;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MeridianText.Type getSize() {
                return this.size;
            }

            public final MeridianTextSizeOverride copy(int res, MeridianText.Type size) {
                Intrinsics.checkNotNullParameter(size, "size");
                return new MeridianTextSizeOverride(res, size);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MeridianTextSizeOverride)) {
                    return false;
                }
                MeridianTextSizeOverride meridianTextSizeOverride = (MeridianTextSizeOverride) other;
                return this.res == meridianTextSizeOverride.res && this.size == meridianTextSizeOverride.size;
            }

            public final int getRes() {
                return this.res;
            }

            public final MeridianText.Type getSize() {
                return this.size;
            }

            public int hashCode() {
                return this.size.hashCode() + (Integer.hashCode(this.res) * 31);
            }

            public String toString() {
                return "MeridianTextSizeOverride(res=" + this.res + ", size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(this.res);
                dest.writeString(this.size.name());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MeridianTextSizeOverrides(List<MeridianTextSizeOverride> textOverrides) {
            super(null);
            Intrinsics.checkNotNullParameter(textOverrides, "textOverrides");
            this.textOverrides = textOverrides;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MeridianTextSizeOverrides copy$default(MeridianTextSizeOverrides meridianTextSizeOverrides, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = meridianTextSizeOverrides.textOverrides;
            }
            return meridianTextSizeOverrides.copy(list);
        }

        public final List<MeridianTextSizeOverride> component1() {
            return this.textOverrides;
        }

        public final MeridianTextSizeOverrides copy(List<MeridianTextSizeOverride> textOverrides) {
            Intrinsics.checkNotNullParameter(textOverrides, "textOverrides");
            return new MeridianTextSizeOverrides(textOverrides);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MeridianTextSizeOverrides) && Intrinsics.areEqual(this.textOverrides, ((MeridianTextSizeOverrides) other).textOverrides);
        }

        public final List<MeridianTextSizeOverride> getTextOverrides() {
            return this.textOverrides;
        }

        public int hashCode() {
            return this.textOverrides.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("MeridianTextSizeOverrides(textOverrides=", CrashDetailKeys.CLOSED_PARENTHESIS, this.textOverrides);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.textOverrides, dest);
            while (itM.hasNext()) {
                ((MeridianTextSizeOverride) itM.next()).writeToParcel(dest, flags);
            }
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$PriceModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "offerPriceInfo", "Lcom/amazon/flex/scheduling/data/offer/model/OfferPriceInfo;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/OfferPriceInfo;)V", "getOfferPriceInfo", "()Lcom/amazon/flex/scheduling/data/offer/model/OfferPriceInfo;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PriceModification extends ParcelableSchedulingExtension {
        private final OfferPriceInfo offerPriceInfo;
        public static final Parcelable.Creator<PriceModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PriceModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PriceModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PriceModification(OfferPriceInfo.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PriceModification[] newArray(int i2) {
                return new PriceModification[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PriceModification(OfferPriceInfo offerPriceInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(offerPriceInfo, "offerPriceInfo");
            this.offerPriceInfo = offerPriceInfo;
        }

        public static /* synthetic */ PriceModification copy$default(PriceModification priceModification, OfferPriceInfo offerPriceInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offerPriceInfo = priceModification.offerPriceInfo;
            }
            return priceModification.copy(offerPriceInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OfferPriceInfo getOfferPriceInfo() {
            return this.offerPriceInfo;
        }

        public final PriceModification copy(OfferPriceInfo offerPriceInfo) {
            Intrinsics.checkNotNullParameter(offerPriceInfo, "offerPriceInfo");
            return new PriceModification(offerPriceInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceModification) && Intrinsics.areEqual(this.offerPriceInfo, ((PriceModification) other).offerPriceInfo);
        }

        public final OfferPriceInfo getOfferPriceInfo() {
            return this.offerPriceInfo;
        }

        public int hashCode() {
            return this.offerPriceInfo.hashCode();
        }

        public String toString() {
            return "PriceModification(offerPriceInfo=" + this.offerPriceInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.offerPriceInfo.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$PrimaryFooterButtonTypeModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$PrimaryFooterButtonTypeModification$ButtonType;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$PrimaryFooterButtonTypeModification$ButtonType;)V", "getMode", "()Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$PrimaryFooterButtonTypeModification$ButtonType;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ButtonType", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryFooterButtonTypeModification extends ParcelableSchedulingExtension {
        private final ButtonType mode;
        public static final Parcelable.Creator<PrimaryFooterButtonTypeModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$PrimaryFooterButtonTypeModification$ButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "BUTTON", TripSafetyMetricConstants.DISMISS_SOURCE_SWIPE, "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum ButtonType {
            BUTTON,
            SWIPE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<ButtonType> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PrimaryFooterButtonTypeModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PrimaryFooterButtonTypeModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PrimaryFooterButtonTypeModification(ButtonType.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PrimaryFooterButtonTypeModification[] newArray(int i2) {
                return new PrimaryFooterButtonTypeModification[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryFooterButtonTypeModification(ButtonType mode) {
            super(null);
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
        }

        public static /* synthetic */ PrimaryFooterButtonTypeModification copy$default(PrimaryFooterButtonTypeModification primaryFooterButtonTypeModification, ButtonType buttonType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                buttonType = primaryFooterButtonTypeModification.mode;
            }
            return primaryFooterButtonTypeModification.copy(buttonType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ButtonType getMode() {
            return this.mode;
        }

        public final PrimaryFooterButtonTypeModification copy(ButtonType mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new PrimaryFooterButtonTypeModification(mode);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryFooterButtonTypeModification) && this.mode == ((PrimaryFooterButtonTypeModification) other).mode;
        }

        public final ButtonType getMode() {
            return this.mode;
        }

        public int hashCode() {
            return this.mode.hashCode();
        }

        public String toString() {
            return "PrimaryFooterButtonTypeModification(mode=" + this.mode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mode.name());
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$RenderCheckInTimeView;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "timeRemainingInMinutesToCheckIn", "", "<init>", "(I)V", "getTimeRemainingInMinutesToCheckIn", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderCheckInTimeView extends ParcelableSchedulingExtension {
        private final int timeRemainingInMinutesToCheckIn;
        public static final Parcelable.Creator<RenderCheckInTimeView> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RenderCheckInTimeView> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RenderCheckInTimeView createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RenderCheckInTimeView(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RenderCheckInTimeView[] newArray(int i2) {
                return new RenderCheckInTimeView[i2];
            }
        }

        public RenderCheckInTimeView(int i2) {
            super(null);
            this.timeRemainingInMinutesToCheckIn = i2;
        }

        public static /* synthetic */ RenderCheckInTimeView copy$default(RenderCheckInTimeView renderCheckInTimeView, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = renderCheckInTimeView.timeRemainingInMinutesToCheckIn;
            }
            return renderCheckInTimeView.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTimeRemainingInMinutesToCheckIn() {
            return this.timeRemainingInMinutesToCheckIn;
        }

        public final RenderCheckInTimeView copy(int timeRemainingInMinutesToCheckIn) {
            return new RenderCheckInTimeView(timeRemainingInMinutesToCheckIn);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RenderCheckInTimeView) && this.timeRemainingInMinutesToCheckIn == ((RenderCheckInTimeView) other).timeRemainingInMinutesToCheckIn;
        }

        public final int getTimeRemainingInMinutesToCheckIn() {
            return this.timeRemainingInMinutesToCheckIn;
        }

        public int hashCode() {
            return Integer.hashCode(this.timeRemainingInMinutesToCheckIn);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.timeRemainingInMinutesToCheckIn, "RenderCheckInTimeView(timeRemainingInMinutesToCheckIn=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.timeRemainingInMinutesToCheckIn);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$RenderRouteDetails;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "offer", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/Offer;)V", "getOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderRouteDetails extends ParcelableSchedulingExtension {
        private final Offer offer;
        public static final Parcelable.Creator<RenderRouteDetails> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RenderRouteDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RenderRouteDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RenderRouteDetails(Offer.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RenderRouteDetails[] newArray(int i2) {
                return new RenderRouteDetails[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderRouteDetails(Offer offer) {
            super(null);
            Intrinsics.checkNotNullParameter(offer, "offer");
            this.offer = offer;
        }

        public static /* synthetic */ RenderRouteDetails copy$default(RenderRouteDetails renderRouteDetails, Offer offer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                offer = renderRouteDetails.offer;
            }
            return renderRouteDetails.copy(offer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Offer getOffer() {
            return this.offer;
        }

        public final RenderRouteDetails copy(Offer offer) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            return new RenderRouteDetails(offer);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RenderRouteDetails) && Intrinsics.areEqual(this.offer, ((RenderRouteDetails) other).offer);
        }

        public final Offer getOffer() {
            return this.offer;
        }

        public int hashCode() {
            return this.offer.hashCode();
        }

        public String toString() {
            return "RenderRouteDetails(offer=" + this.offer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.offer.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$RenderWorkOfferDetails;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "workOffer", "Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "<init>", "(Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;)V", "getWorkOffer", "()Lcom/amazon/flex/scheduling/data/offer/model/WorkOffer;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderWorkOfferDetails extends ParcelableSchedulingExtension {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RenderWorkOfferDetails> CREATOR = new Creator();
        private final WorkOffer workOffer;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RenderWorkOfferDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RenderWorkOfferDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RenderWorkOfferDetails((WorkOffer) parcel.readParcelable(RenderWorkOfferDetails.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RenderWorkOfferDetails[] newArray(int i2) {
                return new RenderWorkOfferDetails[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderWorkOfferDetails(WorkOffer workOffer) {
            super(null);
            Intrinsics.checkNotNullParameter(workOffer, "workOffer");
            this.workOffer = workOffer;
        }

        public static /* synthetic */ RenderWorkOfferDetails copy$default(RenderWorkOfferDetails renderWorkOfferDetails, WorkOffer workOffer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                workOffer = renderWorkOfferDetails.workOffer;
            }
            return renderWorkOfferDetails.copy(workOffer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WorkOffer getWorkOffer() {
            return this.workOffer;
        }

        public final RenderWorkOfferDetails copy(WorkOffer workOffer) {
            Intrinsics.checkNotNullParameter(workOffer, "workOffer");
            return new RenderWorkOfferDetails(workOffer);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RenderWorkOfferDetails) && Intrinsics.areEqual(this.workOffer, ((RenderWorkOfferDetails) other).workOffer);
        }

        public final WorkOffer getWorkOffer() {
            return this.workOffer;
        }

        public int hashCode() {
            return this.workOffer.hashCode();
        }

        public String toString() {
            return "RenderWorkOfferDetails(workOffer=" + this.workOffer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.workOffer, flags);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$ShowOfferExpiryBanner;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "shouldShowBanner", "", "<init>", "(Z)V", "getShouldShowBanner", "()Z", "component1", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowOfferExpiryBanner extends ParcelableSchedulingExtension {
        private final boolean shouldShowBanner;
        public static final Parcelable.Creator<ShowOfferExpiryBanner> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ShowOfferExpiryBanner> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ShowOfferExpiryBanner createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ShowOfferExpiryBanner(parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ShowOfferExpiryBanner[] newArray(int i2) {
                return new ShowOfferExpiryBanner[i2];
            }
        }

        public ShowOfferExpiryBanner(boolean z2) {
            super(null);
            this.shouldShowBanner = z2;
        }

        public static /* synthetic */ ShowOfferExpiryBanner copy$default(ShowOfferExpiryBanner showOfferExpiryBanner, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = showOfferExpiryBanner.shouldShowBanner;
            }
            return showOfferExpiryBanner.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShouldShowBanner() {
            return this.shouldShowBanner;
        }

        public final ShowOfferExpiryBanner copy(boolean shouldShowBanner) {
            return new ShowOfferExpiryBanner(shouldShowBanner);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowOfferExpiryBanner) && this.shouldShowBanner == ((ShowOfferExpiryBanner) other).shouldShowBanner;
        }

        public final boolean getShouldShowBanner() {
            return this.shouldShowBanner;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldShowBanner);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ShowOfferExpiryBanner(shouldShowBanner=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldShowBanner);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.shouldShowBanner ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$SuppressRejectConfirmationModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SuppressRejectConfirmationModification extends ParcelableSchedulingExtension {
        public static final SuppressRejectConfirmationModification INSTANCE = new SuppressRejectConfirmationModification();
        public static final Parcelable.Creator<SuppressRejectConfirmationModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SuppressRejectConfirmationModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SuppressRejectConfirmationModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return SuppressRejectConfirmationModification.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SuppressRejectConfirmationModification[] newArray(int i2) {
                return new SuppressRejectConfirmationModification[i2];
            }
        }

        private SuppressRejectConfirmationModification() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SuppressRejectConfirmationModification);
        }

        public int hashCode() {
            return 1543409653;
        }

        public String toString() {
            return "SuppressRejectConfirmationModification";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$SuppressSecondaryFooterButtonModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SuppressSecondaryFooterButtonModification extends ParcelableSchedulingExtension {
        public static final SuppressSecondaryFooterButtonModification INSTANCE = new SuppressSecondaryFooterButtonModification();
        public static final Parcelable.Creator<SuppressSecondaryFooterButtonModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SuppressSecondaryFooterButtonModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SuppressSecondaryFooterButtonModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return SuppressSecondaryFooterButtonModification.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SuppressSecondaryFooterButtonModification[] newArray(int i2) {
                return new SuppressSecondaryFooterButtonModification[i2];
            }
        }

        private SuppressSecondaryFooterButtonModification() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SuppressSecondaryFooterButtonModification);
        }

        public int hashCode() {
            return -1540087912;
        }

        public String toString() {
            return "SuppressSecondaryFooterButtonModification";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: SchedulingExtension.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/SchedulingUIExtension$TimeRangeModification;", "Lcom/amazon/flex/scheduling/data/offer/model/ParcelableSchedulingExtension;", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "<init>", "(JJ)V", "getStartTime", "()J", "getEndTime", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TimeRangeModification extends ParcelableSchedulingExtension {
        private final long endTime;
        private final long startTime;
        public static final Parcelable.Creator<TimeRangeModification> CREATOR = new Creator();
        public static final int $stable = 8;

        /* JADX INFO: compiled from: SchedulingExtension.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TimeRangeModification> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TimeRangeModification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new TimeRangeModification(parcel.readLong(), parcel.readLong());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TimeRangeModification[] newArray(int i2) {
                return new TimeRangeModification[i2];
            }
        }

        public TimeRangeModification(long j2, long j3) {
            super(null);
            this.startTime = j2;
            this.endTime = j3;
        }

        public static /* synthetic */ TimeRangeModification copy$default(TimeRangeModification timeRangeModification, long j2, long j3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = timeRangeModification.startTime;
            }
            if ((i2 & 2) != 0) {
                j3 = timeRangeModification.endTime;
            }
            return timeRangeModification.copy(j2, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getEndTime() {
            return this.endTime;
        }

        public final TimeRangeModification copy(long startTime, long endTime) {
            return new TimeRangeModification(startTime, endTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeRangeModification)) {
                return false;
            }
            TimeRangeModification timeRangeModification = (TimeRangeModification) other;
            return this.startTime == timeRangeModification.startTime && this.endTime == timeRangeModification.endTime;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            return Long.hashCode(this.endTime) + (Long.hashCode(this.startTime) * 31);
        }

        public String toString() {
            return PendingValue$$ExternalSyntheticOutline0.m(this.endTime, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.startTime, "TimeRangeModification(startTime=", ", endTime="));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeLong(this.startTime);
            dest.writeLong(this.endTime);
        }
    }

    private SchedulingUIExtension() {
        super(null);
    }

    public /* synthetic */ SchedulingUIExtension(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
