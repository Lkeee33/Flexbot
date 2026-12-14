package com.withpersona.sdk2.inquiry.ui.network;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import com.scandit.djinni.ext.ResultOrError$$ExternalSyntheticLambda4;
import com.squareup.moshi.FromJson;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.ToJson;
import com.withpersona.sdk2.inquiry.nfc.ChipAuthenticationStatus;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ComponentParam.kt */
/* JADX INFO: loaded from: classes19.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "Landroid/os/Parcelable;", "<init>", "()V", "Adapter", "ComponentString", "ComponentStringList", "ComponentBoolean", "ComponentNumber", "Address", "ESignature", "GovernmentIdNfcScan", "JpMyNumberNfcScanParams", "InternationalDbParams", "PhoneNumberSnaParams", "FileUpload", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$Address;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentBoolean;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentNumber;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentString;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentStringList;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ESignature;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$FileUpload;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$GovernmentIdNfcScan;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$InternationalDbParams;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$JpMyNumberNfcScanParams;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$PhoneNumberSnaParams;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ComponentParam implements Parcelable {

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0017¨\u0006\r"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$Adapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "<init>", "()V", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Adapter extends JsonAdapter<ComponentParam> {
        public static final Adapter INSTANCE = new Adapter();

        /* JADX INFO: compiled from: ComponentParam.kt */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ChipAuthenticationStatus.values().length];
                try {
                    iArr[ChipAuthenticationStatus.NotRequested.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChipAuthenticationStatus.NotSupported.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChipAuthenticationStatus.Failed.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChipAuthenticationStatus.Success.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Adapter() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.moshi.JsonAdapter
        @FromJson
        public ComponentParam fromJson(JsonReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return null;
        }

        @Override // com.squareup.moshi.JsonAdapter
        @ToJson
        public void toJson(JsonWriter writer, ComponentParam value) throws IOException {
            String str;
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (value instanceof ComponentString) {
                writer.value(((ComponentString) value).value);
                return;
            }
            if (value instanceof ComponentStringList) {
                writer.beginArray();
                Iterator<String> it = ((ComponentStringList) value).value.iterator();
                while (it.hasNext()) {
                    writer.value(it.next());
                }
                writer.endArray();
                return;
            }
            if (value instanceof Address) {
                writer.beginObject();
                Address address = (Address) value;
                String str2 = address.street1;
                if (str2 != null) {
                    writer.name("street_1");
                    writer.value(str2);
                }
                String str3 = address.street2;
                if (str3 != null) {
                    writer.name("street_2");
                    writer.value(str3);
                }
                String str4 = address.city;
                if (str4 != null) {
                    writer.name("city");
                    writer.value(str4);
                }
                String str5 = address.subdivision;
                if (str5 != null) {
                    writer.name("subdivision");
                    writer.value(str5);
                }
                String str6 = address.postalCode;
                if (str6 != null) {
                    writer.name("postal_code");
                    writer.value(str6);
                }
                writer.endObject();
                return;
            }
            if (value instanceof ComponentBoolean) {
                writer.value(((ComponentBoolean) value).value);
                return;
            }
            if (value instanceof ComponentNumber) {
                writer.value(new BigDecimal(((ComponentNumber) value).value.doubleValue()).toPlainString());
                return;
            }
            if (value instanceof ESignature) {
                writer.value(((ESignature) value).signatureImageString);
                return;
            }
            if (value instanceof GovernmentIdNfcScan) {
                writer.beginObject();
                GovernmentIdNfcScan governmentIdNfcScan = (GovernmentIdNfcScan) value;
                ChipAuthenticationStatus chipAuthenticationStatus = governmentIdNfcScan.chipAuthenticationStatus;
                if (chipAuthenticationStatus != null) {
                    writer.name("caFlag");
                    int i2 = WhenMappings.$EnumSwitchMapping$0[chipAuthenticationStatus.ordinal()];
                    if (i2 == 1) {
                        str = "notRequested";
                    } else if (i2 == 2) {
                        str = "notSupported";
                    } else if (i2 == 3) {
                        str = SingpassFlowHandler.STATUS_FAILED;
                    } else {
                        if (i2 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = "success";
                    }
                    writer.value(str);
                }
                String str7 = governmentIdNfcScan.dg1;
                if (str7 != null) {
                    writer.name("dg1");
                    writer.value(str7);
                }
                String str8 = governmentIdNfcScan.dg2;
                if (str8 != null) {
                    writer.name("dg2");
                    writer.value(str8);
                }
                String str9 = governmentIdNfcScan.sod;
                if (str9 != null) {
                    writer.name("sod");
                    writer.value(str9);
                }
                writer.endObject();
                return;
            }
            if (value instanceof JpMyNumberNfcScanParams) {
                writer.beginObject();
                Map<String, String> map = ((JpMyNumberNfcScanParams) value).value;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getValue().length() > 0) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : MapsKt__MapsJVMKt.toSortedMap(linkedHashMap).entrySet()) {
                    String str10 = (String) entry2.getKey();
                    String str11 = (String) entry2.getValue();
                    writer.name(str10);
                    writer.value(str11);
                }
                writer.endObject();
                return;
            }
            if (value instanceof InternationalDbParams) {
                writer.beginObject();
                InternationalDbParams internationalDbParams = (InternationalDbParams) value;
                String str12 = internationalDbParams.country;
                if (str12 != null) {
                    writer.name(ComponentParamKt.SERVER_KEY_IDB_COUNTRY);
                    writer.value(str12);
                }
                String str13 = internationalDbParams.type;
                if (str13 != null) {
                    writer.name(ComponentParamKt.SERVER_KEY_IDB_TYPE);
                    writer.value(str13);
                }
                String str14 = internationalDbParams.value;
                if (str14 != null) {
                    writer.name(ComponentParamKt.SERVER_KEY_IDB_VALUE);
                    writer.value(str14);
                }
                writer.endObject();
                return;
            }
            if (value instanceof PhoneNumberSnaParams) {
                writer.beginObject();
                PhoneNumberSnaParams phoneNumberSnaParams = (PhoneNumberSnaParams) value;
                String str15 = phoneNumberSnaParams.code;
                if (str15 != null) {
                    writer.name(EzetapConstants.CODE);
                    writer.value(str15);
                }
                String str16 = phoneNumberSnaParams.errorName;
                if (str16 != null) {
                    writer.name("error");
                    writer.beginObject();
                    writer.name("name");
                    writer.value(str16);
                    writer.name("message");
                    String str17 = phoneNumberSnaParams.errorMessage;
                    writer.value(str17 != null ? str17 : "");
                    writer.endObject();
                }
                writer.endObject();
                return;
            }
            if (!(value instanceof FileUpload)) {
                if (value != null) {
                    throw new NoWhenBranchMatchedException();
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            FileUpload fileUpload = (FileUpload) value;
            ArrayList<Uri> arrayList = fileUpload.uris;
            if (fileUpload.hasPrefill && arrayList.isEmpty()) {
                writer.value("USE PREVIOUS FILE");
                return;
            }
            if (arrayList.isEmpty()) {
                writer.beginArray();
                writer.value("");
                writer.endArray();
                return;
            }
            writer.beginArray();
            for (Uri uri : arrayList) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(lastPathSegment, "toString(...)");
                }
                writer.value(lastPathSegment);
            }
            writer.endArray();
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$Address;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Address extends ComponentParam {
        public static final Parcelable.Creator<Address> CREATOR = new Creator();
        public final String city;
        public final String postalCode;
        public final String street1;
        public final String street2;
        public final String subdivision;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Address> {
            @Override // android.os.Parcelable.Creator
            public final Address createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Address(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Address[] newArray(int i2) {
                return new Address[i2];
            }
        }

        public Address(String str, String str2, String str3, String str4, String str5) {
            super(0);
            this.street1 = str;
            this.street2 = str2;
            this.city = str3;
            this.subdivision = str4;
            this.postalCode = str5;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.street1);
            dest.writeString(this.street2);
            dest.writeString(this.city);
            dest.writeString(this.subdivision);
            dest.writeString(this.postalCode);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentBoolean;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ComponentBoolean extends ComponentParam {
        public static final Parcelable.Creator<ComponentBoolean> CREATOR = new Creator();
        public final boolean value;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ComponentBoolean> {
            @Override // android.os.Parcelable.Creator
            public final ComponentBoolean createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ComponentBoolean(parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final ComponentBoolean[] newArray(int i2) {
                return new ComponentBoolean[i2];
            }
        }

        public ComponentBoolean(boolean z2) {
            super(0);
            this.value = z2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.value ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentNumber;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ComponentNumber extends ComponentParam {
        public static final Parcelable.Creator<ComponentNumber> CREATOR = new Creator();
        public final Number value;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ComponentNumber> {
            @Override // android.os.Parcelable.Creator
            public final ComponentNumber createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ComponentNumber((Number) parcel.readSerializable());
            }

            @Override // android.os.Parcelable.Creator
            public final ComponentNumber[] newArray(int i2) {
                return new ComponentNumber[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComponentNumber(Number value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeSerializable(this.value);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentString;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ComponentString extends ComponentParam {
        public static final Parcelable.Creator<ComponentString> CREATOR = new Creator();
        public final String value;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ComponentString> {
            @Override // android.os.Parcelable.Creator
            public final ComponentString createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ComponentString(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final ComponentString[] newArray(int i2) {
                return new ComponentString[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComponentString(String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.value);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ComponentStringList;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ComponentStringList extends ComponentParam {
        public static final Parcelable.Creator<ComponentStringList> CREATOR = new Creator();
        public final List<String> value;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ComponentStringList> {
            @Override // android.os.Parcelable.Creator
            public final ComponentStringList createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ComponentStringList(parcel.createStringArrayList());
            }

            @Override // android.os.Parcelable.Creator
            public final ComponentStringList[] newArray(int i2) {
                return new ComponentStringList[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComponentStringList(List<String> value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.value);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$ESignature;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ESignature extends ComponentParam {
        public static final Parcelable.Creator<ESignature> CREATOR = new Creator();
        public final String signatureImageString;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ESignature> {
            @Override // android.os.Parcelable.Creator
            public final ESignature createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ESignature(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final ESignature[] newArray(int i2) {
                return new ESignature[i2];
            }
        }

        public ESignature(String str) {
            super(0);
            this.signatureImageString = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.signatureImageString);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$FileUpload;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FileUpload extends ComponentParam {
        public static final Parcelable.Creator<FileUpload> CREATOR = new Creator();
        public final boolean hasPrefill;
        public final ArrayList uris;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FileUpload> {
            @Override // android.os.Parcelable.Creator
            public final FileUpload createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int iM = 0;
                while (iM != i2) {
                    iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(FileUpload.class, parcel, arrayList, iM, 1);
                }
                return new FileUpload(arrayList, parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            public final FileUpload[] newArray(int i2) {
                return new FileUpload[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileUpload(ArrayList uris, boolean z2) {
            super(0);
            Intrinsics.checkNotNullParameter(uris, "uris");
            this.uris = uris;
            this.hasPrefill = z2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            ArrayList arrayList = this.uris;
            dest.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                dest.writeParcelable((Parcelable) it.next(), i2);
            }
            dest.writeInt(this.hasPrefill ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$GovernmentIdNfcScan;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GovernmentIdNfcScan extends ComponentParam {
        public static final Parcelable.Creator<GovernmentIdNfcScan> CREATOR = new Creator();
        public final ChipAuthenticationStatus chipAuthenticationStatus;
        public final String dg1;
        public final String dg2;
        public final String sod;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GovernmentIdNfcScan> {
            @Override // android.os.Parcelable.Creator
            public final GovernmentIdNfcScan createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GovernmentIdNfcScan(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : ChipAuthenticationStatus.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            public final GovernmentIdNfcScan[] newArray(int i2) {
                return new GovernmentIdNfcScan[i2];
            }
        }

        public GovernmentIdNfcScan(String str, String str2, String str3, ChipAuthenticationStatus chipAuthenticationStatus) {
            super(0);
            this.dg1 = str;
            this.dg2 = str2;
            this.sod = str3;
            this.chipAuthenticationStatus = chipAuthenticationStatus;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.dg1);
            dest.writeString(this.dg2);
            dest.writeString(this.sod);
            ChipAuthenticationStatus chipAuthenticationStatus = this.chipAuthenticationStatus;
            if (chipAuthenticationStatus == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(chipAuthenticationStatus.name());
            }
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$InternationalDbParams;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InternationalDbParams extends ComponentParam {
        public static final Parcelable.Creator<InternationalDbParams> CREATOR = new Creator();
        public final String country;
        public final String type;
        public final String value;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InternationalDbParams> {
            @Override // android.os.Parcelable.Creator
            public final InternationalDbParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new InternationalDbParams(parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final InternationalDbParams[] newArray(int i2) {
                return new InternationalDbParams[i2];
            }
        }

        public InternationalDbParams(String str, String str2, String str3) {
            super(0);
            this.country = str;
            this.type = str2;
            this.value = str3;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.country);
            dest.writeString(this.type);
            dest.writeString(this.value);
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$JpMyNumberNfcScanParams;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JpMyNumberNfcScanParams extends ComponentParam {
        public static final Parcelable.Creator<JpMyNumberNfcScanParams> CREATOR = new Creator();
        public final Map<String, String> value;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<JpMyNumberNfcScanParams> {
            @Override // android.os.Parcelable.Creator
            public final JpMyNumberNfcScanParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new JpMyNumberNfcScanParams(linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            public final JpMyNumberNfcScanParams[] newArray(int i2) {
                return new JpMyNumberNfcScanParams[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JpMyNumberNfcScanParams(LinkedHashMap value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Iterator itM = ResultOrError$$ExternalSyntheticLambda4.m(dest, this.value);
            while (itM.hasNext()) {
                Map.Entry entry = (Map.Entry) itM.next();
                dest.writeString((String) entry.getKey());
                dest.writeString((String) entry.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: ComponentParam.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$PhoneNumberSnaParams;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PhoneNumberSnaParams extends ComponentParam {
        public static final Parcelable.Creator<PhoneNumberSnaParams> CREATOR = new Creator();
        public final String code;
        public final String errorMessage;
        public final String errorName;

        /* JADX INFO: compiled from: ComponentParam.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PhoneNumberSnaParams> {
            @Override // android.os.Parcelable.Creator
            public final PhoneNumberSnaParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PhoneNumberSnaParams(parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final PhoneNumberSnaParams[] newArray(int i2) {
                return new PhoneNumberSnaParams[i2];
            }
        }

        public PhoneNumberSnaParams(String str, String str2, String str3) {
            super(0);
            this.code = str;
            this.errorName = str2;
            this.errorMessage = str3;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.code);
            dest.writeString(this.errorName);
            dest.writeString(this.errorMessage);
        }
    }

    private ComponentParam() {
    }

    public /* synthetic */ ComponentParam(int i2) {
        this();
    }
}
