package com.withpersona.sdk2.inquiry.network.dto.ui.components;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.squareup.moshi.JsonClass;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.ui.UiComponentAttributes;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.AttributeStyles$JpMyNumberNfcScanBackgroundColorStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.AttributeStyles$JpMyNumberNfcScanButtonStyles;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.AttributeStyles$JpMyNumberNfcScanFillColorStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.AttributeStyles$JpMyNumberNfcScanStrokeColorStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.AttributeStyles$JpMyNumberNfcScanTextStyles;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0004\u0005\u0002¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "Companion", "JpMyNumberNfcScanStyles", "Attributes", "TransitionComponents", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JpMyNumberNfcScan implements UiComponentConfig {
    public static final String type = "jp_my_number_nfc_scan";
    public final Attributes attributes;
    public final String name;
    public final JpMyNumberNfcScanStyles styles;
    public static final Parcelable.Creator<JpMyNumberNfcScan> CREATOR = new Creator();

    /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$Attributes;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/UiComponentAttributes;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Attributes implements UiComponentAttributes {
        public static final Parcelable.Creator<Attributes> CREATOR = new Creator();
        public final String buttonText;
        public final String closeButtonAccessibilityLabel;
        public final JsonLogicBoolean disabled;
        public final String enableNfcPrompt;
        public final String errorModalChipNotDetectedText;
        public final String errorModalChipNotDetectedTitle;
        public final String errorModalGenericErrorText;
        public final String errorModalGenericErrorTitle;
        public final String errorModalIncorrectIdDetailsText;
        public final String errorModalIncorrectIdDetailsTitle;
        public final String errorModalLostConnectionText;
        public final String errorModalLostConnectionTitle;
        public final String errorModalTryAgainButtonText;
        public final String hashAlgorithm;
        public final JsonLogicBoolean hidden;
        public final String name;
        public final String nonce;
        public final String operation;
        public final List<String> passwords;
        public final Boolean preferVendorMocks;
        public final String readingNfcMessage;
        public final TransitionComponents transitionComponents;

        /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Attributes> {
            @Override // android.os.Parcelable.Creator
            public final Attributes createFromParcel(Parcel parcel) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                JsonLogicBoolean jsonLogicBooleanCreateFromParcel = parcel.readInt() == 0 ? null : JsonLogicBoolean.CREATOR.createFromParcel(parcel);
                JsonLogicBoolean jsonLogicBooleanCreateFromParcel2 = parcel.readInt() == 0 ? null : JsonLogicBoolean.CREATOR.createFromParcel(parcel);
                String string = parcel.readString();
                String string2 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new Attributes(jsonLogicBooleanCreateFromParcel, jsonLogicBooleanCreateFromParcel2, string, string2, arrayListCreateStringArrayList, string3, string4, boolValueOf, parcel.readInt() != 0 ? TransitionComponents.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Attributes[] newArray(int i2) {
                return new Attributes[i2];
            }
        }

        public Attributes() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
        }

        public Attributes(JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, String str, String str2, List<String> list, String str3, String str4, Boolean bool, TransitionComponents transitionComponents, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
            this.hidden = jsonLogicBoolean;
            this.disabled = jsonLogicBoolean2;
            this.name = str;
            this.operation = str2;
            this.passwords = list;
            this.nonce = str3;
            this.hashAlgorithm = str4;
            this.preferVendorMocks = bool;
            this.transitionComponents = transitionComponents;
            this.buttonText = str5;
            this.enableNfcPrompt = str6;
            this.readingNfcMessage = str7;
            this.errorModalTryAgainButtonText = str8;
            this.errorModalChipNotDetectedTitle = str9;
            this.errorModalChipNotDetectedText = str10;
            this.errorModalLostConnectionTitle = str11;
            this.errorModalLostConnectionText = str12;
            this.errorModalIncorrectIdDetailsTitle = str13;
            this.errorModalIncorrectIdDetailsText = str14;
            this.errorModalGenericErrorTitle = str15;
            this.errorModalGenericErrorText = str16;
            this.closeButtonAccessibilityLabel = str17;
        }

        public /* synthetic */ Attributes(JsonLogicBoolean jsonLogicBoolean, JsonLogicBoolean jsonLogicBoolean2, String str, String str2, List list, String str3, String str4, Boolean bool, TransitionComponents transitionComponents, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : jsonLogicBoolean, (i2 & 2) != 0 ? null : jsonLogicBoolean2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : bool, (i2 & 256) != 0 ? null : transitionComponents, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6, (i2 & 2048) != 0 ? null : str7, (i2 & 4096) != 0 ? null : str8, (i2 & 8192) != 0 ? null : str9, (i2 & 16384) != 0 ? null : str10, (i2 & 32768) != 0 ? null : str11, (i2 & 65536) != 0 ? null : str12, (i2 & 131072) != 0 ? null : str13, (i2 & 262144) != 0 ? null : str14, (i2 & 524288) != 0 ? null : str15, (i2 & 1048576) != 0 ? null : str16, (i2 & 2097152) != 0 ? null : str17);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            JsonLogicBoolean jsonLogicBoolean = this.hidden;
            if (jsonLogicBoolean == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                jsonLogicBoolean.writeToParcel(dest, i2);
            }
            JsonLogicBoolean jsonLogicBoolean2 = this.disabled;
            if (jsonLogicBoolean2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                jsonLogicBoolean2.writeToParcel(dest, i2);
            }
            dest.writeString(this.name);
            dest.writeString(this.operation);
            dest.writeStringList(this.passwords);
            dest.writeString(this.nonce);
            dest.writeString(this.hashAlgorithm);
            Boolean bool = this.preferVendorMocks;
            if (bool == null) {
                dest.writeInt(0);
            } else {
                GraphLocation$$ExternalSyntheticOutline0.m(dest, 1, bool);
            }
            TransitionComponents transitionComponents = this.transitionComponents;
            if (transitionComponents == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                transitionComponents.writeToParcel(dest, i2);
            }
            dest.writeString(this.buttonText);
            dest.writeString(this.enableNfcPrompt);
            dest.writeString(this.readingNfcMessage);
            dest.writeString(this.errorModalTryAgainButtonText);
            dest.writeString(this.errorModalChipNotDetectedTitle);
            dest.writeString(this.errorModalChipNotDetectedText);
            dest.writeString(this.errorModalLostConnectionTitle);
            dest.writeString(this.errorModalLostConnectionText);
            dest.writeString(this.errorModalIncorrectIdDetailsTitle);
            dest.writeString(this.errorModalIncorrectIdDetailsText);
            dest.writeString(this.errorModalGenericErrorTitle);
            dest.writeString(this.errorModalGenericErrorText);
            dest.writeString(this.closeButtonAccessibilityLabel);
        }
    }

    /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JpMyNumberNfcScan> {
        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcScan createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JpMyNumberNfcScan(parcel.readString(), parcel.readInt() == 0 ? null : Attributes.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? JpMyNumberNfcScanStyles.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcScan[] newArray(int i2) {
            return new JpMyNumberNfcScan[i2];
        }
    }

    /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$JpMyNumberNfcScanStyles;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JpMyNumberNfcScanStyles implements Parcelable {
        public static final Parcelable.Creator<JpMyNumberNfcScanStyles> CREATOR = new Creator();
        public final AttributeStyles$JpMyNumberNfcScanBackgroundColorStyle backgroundColor;
        public final AttributeStyles$JpMyNumberNfcScanButtonStyles buttonPrimaryStyle;
        public final AttributeStyles$JpMyNumberNfcScanButtonStyles buttonSecondaryStyle;
        public final AttributeStyles$JpMyNumberNfcScanFillColorStyle fillColor;
        public final AttributeStyles$JpMyNumberNfcScanStrokeColorStyle strokeColor;
        public final AttributeStyles$JpMyNumberNfcScanTextStyles textStyle;
        public final AttributeStyles$JpMyNumberNfcScanTextStyles titleStyle;

        /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<JpMyNumberNfcScanStyles> {
            @Override // android.os.Parcelable.Creator
            public final JpMyNumberNfcScanStyles createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new JpMyNumberNfcScanStyles(parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanButtonStyles.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanButtonStyles.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanTextStyles.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanTextStyles.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanStrokeColorStyle.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanBackgroundColorStyle.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AttributeStyles$JpMyNumberNfcScanFillColorStyle.CREATOR.createFromParcel(parcel) : null);
            }

            @Override // android.os.Parcelable.Creator
            public final JpMyNumberNfcScanStyles[] newArray(int i2) {
                return new JpMyNumberNfcScanStyles[i2];
            }
        }

        public JpMyNumberNfcScanStyles(AttributeStyles$JpMyNumberNfcScanButtonStyles attributeStyles$JpMyNumberNfcScanButtonStyles, AttributeStyles$JpMyNumberNfcScanButtonStyles attributeStyles$JpMyNumberNfcScanButtonStyles2, AttributeStyles$JpMyNumberNfcScanTextStyles attributeStyles$JpMyNumberNfcScanTextStyles, AttributeStyles$JpMyNumberNfcScanTextStyles attributeStyles$JpMyNumberNfcScanTextStyles2, AttributeStyles$JpMyNumberNfcScanStrokeColorStyle attributeStyles$JpMyNumberNfcScanStrokeColorStyle, AttributeStyles$JpMyNumberNfcScanBackgroundColorStyle attributeStyles$JpMyNumberNfcScanBackgroundColorStyle, AttributeStyles$JpMyNumberNfcScanFillColorStyle attributeStyles$JpMyNumberNfcScanFillColorStyle) {
            this.buttonPrimaryStyle = attributeStyles$JpMyNumberNfcScanButtonStyles;
            this.buttonSecondaryStyle = attributeStyles$JpMyNumberNfcScanButtonStyles2;
            this.titleStyle = attributeStyles$JpMyNumberNfcScanTextStyles;
            this.textStyle = attributeStyles$JpMyNumberNfcScanTextStyles2;
            this.strokeColor = attributeStyles$JpMyNumberNfcScanStrokeColorStyle;
            this.backgroundColor = attributeStyles$JpMyNumberNfcScanBackgroundColorStyle;
            this.fillColor = attributeStyles$JpMyNumberNfcScanFillColorStyle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            AttributeStyles$JpMyNumberNfcScanButtonStyles attributeStyles$JpMyNumberNfcScanButtonStyles = this.buttonPrimaryStyle;
            if (attributeStyles$JpMyNumberNfcScanButtonStyles == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanButtonStyles.writeToParcel(dest, i2);
            }
            AttributeStyles$JpMyNumberNfcScanButtonStyles attributeStyles$JpMyNumberNfcScanButtonStyles2 = this.buttonSecondaryStyle;
            if (attributeStyles$JpMyNumberNfcScanButtonStyles2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanButtonStyles2.writeToParcel(dest, i2);
            }
            AttributeStyles$JpMyNumberNfcScanTextStyles attributeStyles$JpMyNumberNfcScanTextStyles = this.titleStyle;
            if (attributeStyles$JpMyNumberNfcScanTextStyles == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanTextStyles.writeToParcel(dest, i2);
            }
            AttributeStyles$JpMyNumberNfcScanTextStyles attributeStyles$JpMyNumberNfcScanTextStyles2 = this.textStyle;
            if (attributeStyles$JpMyNumberNfcScanTextStyles2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanTextStyles2.writeToParcel(dest, i2);
            }
            AttributeStyles$JpMyNumberNfcScanStrokeColorStyle attributeStyles$JpMyNumberNfcScanStrokeColorStyle = this.strokeColor;
            if (attributeStyles$JpMyNumberNfcScanStrokeColorStyle == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanStrokeColorStyle.writeToParcel(dest, i2);
            }
            AttributeStyles$JpMyNumberNfcScanBackgroundColorStyle attributeStyles$JpMyNumberNfcScanBackgroundColorStyle = this.backgroundColor;
            if (attributeStyles$JpMyNumberNfcScanBackgroundColorStyle == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanBackgroundColorStyle.writeToParcel(dest, i2);
            }
            AttributeStyles$JpMyNumberNfcScanFillColorStyle attributeStyles$JpMyNumberNfcScanFillColorStyle = this.fillColor;
            if (attributeStyles$JpMyNumberNfcScanFillColorStyle == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                attributeStyles$JpMyNumberNfcScanFillColorStyle.writeToParcel(dest, i2);
            }
        }
    }

    /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$TransitionComponents;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TransitionComponents implements Parcelable {
        public static final Parcelable.Creator<TransitionComponents> CREATOR = new Creator();
        public final String chipLocked;
        public final String dlReadError;
        public final String error;
        public final String mnDlCombinedReadError;
        public final String mnDlReadError;
        public final String mnReadError;
        public final String mnReadWithVerNumberBError;
        public final String mnSignError;
        public final String mnSignForAuthError;
        public final String resReadError;
        public final String success;

        /* JADX INFO: compiled from: JpMyNumberNfcScan.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TransitionComponents> {
            @Override // android.os.Parcelable.Creator
            public final TransitionComponents createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new TransitionComponents(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final TransitionComponents[] newArray(int i2) {
                return new TransitionComponents[i2];
            }
        }

        public TransitionComponents() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public TransitionComponents(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
            this.mnSignForAuthError = str;
            this.mnSignError = str2;
            this.mnReadWithVerNumberBError = str3;
            this.mnReadError = str4;
            this.dlReadError = str5;
            this.mnDlReadError = str6;
            this.mnDlCombinedReadError = str7;
            this.resReadError = str8;
            this.chipLocked = str9;
            this.success = str10;
            this.error = str11;
        }

        public /* synthetic */ TransitionComponents(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : str10, (i2 & 1024) != 0 ? null : str11);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mnSignForAuthError);
            dest.writeString(this.mnSignError);
            dest.writeString(this.mnReadWithVerNumberBError);
            dest.writeString(this.mnReadError);
            dest.writeString(this.dlReadError);
            dest.writeString(this.mnDlReadError);
            dest.writeString(this.mnDlCombinedReadError);
            dest.writeString(this.resReadError);
            dest.writeString(this.chipLocked);
            dest.writeString(this.success);
            dest.writeString(this.error);
        }
    }

    public JpMyNumberNfcScan(String name, Attributes attributes, JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.attributes = attributes;
        this.styles = jpMyNumberNfcScanStyles;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.withpersona.sdk2.inquiry.network.dto.ui.components.UiComponentConfig
    public final String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        Attributes attributes = this.attributes;
        if (attributes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributes.writeToParcel(dest, i2);
        }
        JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles = this.styles;
        if (jpMyNumberNfcScanStyles == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            jpMyNumberNfcScanStyles.writeToParcel(dest, i2);
        }
    }
}
