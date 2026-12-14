package com.amazon.rabbit.android.presentation.displayactionabletext;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayActionableTextInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displayactionabletext/DisplayActionableTextViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/presentation/displayactionabletext/DisplayActionableTextViewState$Setup;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayActionableTextViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DisplayActionableTextInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\bHÀ\u0003¢\u0006\u0002\b!J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b#J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\fHÀ\u0003¢\u0006\u0002\b'JY\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displayactionabletext/DisplayActionableTextViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/displayactionabletext/DisplayActionableTextViewState;", "header", "", "headerType", "Lcom/amazon/rabbit/android/presentation/displayactionabletext/HeaderType;", ExtendedNewsfeedRow.BODY, "buttonType", "Lcom/amazon/rabbit/android/presentation/displayactionabletext/ButtonType;", "primaryButtonText", "secondaryButtonText", "buttonOrientation", "Lcom/amazon/rabbit/android/presentation/displayactionabletext/ButtonOrientation;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/displayactionabletext/HeaderType;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/displayactionabletext/ButtonType;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/displayactionabletext/ButtonOrientation;)V", "getHeader$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getHeaderType$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/displayactionabletext/HeaderType;", "getBody$RabbitAndroidCommon_release", "getButtonType$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/displayactionabletext/ButtonType;", "getPrimaryButtonText$RabbitAndroidCommon_release", "getSecondaryButtonText$RabbitAndroidCommon_release", "getButtonOrientation$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/displayactionabletext/ButtonOrientation;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "component4", "component4$RabbitAndroidCommon_release", "component5", "component5$RabbitAndroidCommon_release", "component6", "component6$RabbitAndroidCommon_release", "component7", "component7$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DisplayActionableTextViewState {
        public static final int $stable = 0;
        private final String body;
        private final ButtonOrientation buttonOrientation;
        private final ButtonType buttonType;
        private final String header;
        private final HeaderType headerType;
        private final String primaryButtonText;
        private final String secondaryButtonText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String str, HeaderType headerType, String str2, ButtonType buttonType, String str3, String str4, ButtonOrientation buttonOrientation) {
            super(null);
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
            this.header = str;
            this.headerType = headerType;
            this.body = str2;
            this.buttonType = buttonType;
            this.primaryButtonText = str3;
            this.secondaryButtonText = str4;
            this.buttonOrientation = buttonOrientation;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, HeaderType headerType, String str2, ButtonType buttonType, String str3, String str4, ButtonOrientation buttonOrientation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.header;
            }
            if ((i2 & 2) != 0) {
                headerType = setup.headerType;
            }
            if ((i2 & 4) != 0) {
                str2 = setup.body;
            }
            if ((i2 & 8) != 0) {
                buttonType = setup.buttonType;
            }
            if ((i2 & 16) != 0) {
                str3 = setup.primaryButtonText;
            }
            if ((i2 & 32) != 0) {
                str4 = setup.secondaryButtonText;
            }
            if ((i2 & 64) != 0) {
                buttonOrientation = setup.buttonOrientation;
            }
            String str5 = str4;
            ButtonOrientation buttonOrientation2 = buttonOrientation;
            String str6 = str3;
            String str7 = str2;
            return setup.copy(str, headerType, str7, buttonType, str6, str5, buttonOrientation2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
        public final HeaderType getHeaderType() {
            return this.headerType;
        }

        /* JADX INFO: renamed from: component3$RabbitAndroidCommon_release, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component4$RabbitAndroidCommon_release, reason: from getter */
        public final ButtonType getButtonType() {
            return this.buttonType;
        }

        /* JADX INFO: renamed from: component5$RabbitAndroidCommon_release, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component6$RabbitAndroidCommon_release, reason: from getter */
        public final String getSecondaryButtonText() {
            return this.secondaryButtonText;
        }

        /* JADX INFO: renamed from: component7$RabbitAndroidCommon_release, reason: from getter */
        public final ButtonOrientation getButtonOrientation() {
            return this.buttonOrientation;
        }

        public final Setup copy(String header, HeaderType headerType, String body, ButtonType buttonType, String primaryButtonText, String secondaryButtonText, ButtonOrientation buttonOrientation) {
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
            return new Setup(header, headerType, body, buttonType, primaryButtonText, secondaryButtonText, buttonOrientation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.header, setup.header) && this.headerType == setup.headerType && Intrinsics.areEqual(this.body, setup.body) && this.buttonType == setup.buttonType && Intrinsics.areEqual(this.primaryButtonText, setup.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, setup.secondaryButtonText) && this.buttonOrientation == setup.buttonOrientation;
        }

        public final String getBody$RabbitAndroidCommon_release() {
            return this.body;
        }

        public final ButtonOrientation getButtonOrientation$RabbitAndroidCommon_release() {
            return this.buttonOrientation;
        }

        public final ButtonType getButtonType$RabbitAndroidCommon_release() {
            return this.buttonType;
        }

        public final String getHeader$RabbitAndroidCommon_release() {
            return this.header;
        }

        public final HeaderType getHeaderType$RabbitAndroidCommon_release() {
            return this.headerType;
        }

        public final String getPrimaryButtonText$RabbitAndroidCommon_release() {
            return this.primaryButtonText;
        }

        public final String getSecondaryButtonText$RabbitAndroidCommon_release() {
            return this.secondaryButtonText;
        }

        public int hashCode() {
            String str = this.header;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            HeaderType headerType = this.headerType;
            int iHashCode2 = (iHashCode + (headerType == null ? 0 : headerType.hashCode())) * 31;
            String str2 = this.body;
            int iHashCode3 = (this.buttonType.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.primaryButtonText;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.secondaryButtonText;
            return this.buttonOrientation.hashCode() + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.header;
            HeaderType headerType = this.headerType;
            String str2 = this.body;
            ButtonType buttonType = this.buttonType;
            String str3 = this.primaryButtonText;
            String str4 = this.secondaryButtonText;
            ButtonOrientation buttonOrientation = this.buttonOrientation;
            StringBuilder sb = new StringBuilder("Setup(header=");
            sb.append(str);
            sb.append(", headerType=");
            sb.append(headerType);
            sb.append(", body=");
            sb.append(str2);
            sb.append(", buttonType=");
            sb.append(buttonType);
            sb.append(", primaryButtonText=");
            MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", secondaryButtonText=", str4, ", buttonOrientation=");
            sb.append(buttonOrientation);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    private DisplayActionableTextViewState() {
    }

    public /* synthetic */ DisplayActionableTextViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
