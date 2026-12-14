package com.withpersona.sdk2.inquiry.shared.inquiryTheme;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryTheme.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/inquiryTheme/InquiryTheme;", "Landroid/os/Parcelable;", "Companion", "IconStyle", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InquiryTheme implements Parcelable {
    public final IconStyle iconStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<InquiryTheme> CREATOR = new Creator();
    private static final InquiryTheme Default = new InquiryTheme(IconStyle.Default);

    /* JADX INFO: compiled from: InquiryTheme.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/inquiryTheme/InquiryTheme$Companion;", "", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: InquiryTheme.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InquiryTheme> {
        @Override // android.os.Parcelable.Creator
        public final InquiryTheme createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InquiryTheme(IconStyle.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final InquiryTheme[] newArray(int i2) {
            return new InquiryTheme[i2];
        }
    }

    /* JADX INFO: compiled from: InquiryTheme.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/inquiryTheme/InquiryTheme$IconStyle;", "", "<init>", "(Ljava/lang/String;I)V", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, StandardDeliveryMetrics.NONE, "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum IconStyle {
        Default,
        None;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<IconStyle> getEntries() {
            return $ENTRIES;
        }
    }

    public InquiryTheme(IconStyle iconStyle) {
        Intrinsics.checkNotNullParameter(iconStyle, "iconStyle");
        this.iconStyle = iconStyle;
    }

    public static InquiryTheme copy$default(InquiryTheme inquiryTheme, IconStyle iconStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iconStyle = inquiryTheme.iconStyle;
        }
        inquiryTheme.getClass();
        Intrinsics.checkNotNullParameter(iconStyle, "iconStyle");
        return new InquiryTheme(iconStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InquiryTheme) && this.iconStyle == ((InquiryTheme) obj).iconStyle;
    }

    public final int hashCode() {
        return this.iconStyle.hashCode();
    }

    public final boolean isDefault() {
        return this == Default;
    }

    public final String toString() {
        return "InquiryTheme(iconStyle=" + this.iconStyle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.iconStyle.name());
    }
}
