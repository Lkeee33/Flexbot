package com.withpersona.sdk2.inquiry.network.core.dto;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scandit.djinni.ext.ResultOrError$$ExternalSyntheticLambda4;
import com.squareup.moshi.FromJson;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonClass;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.ToJson;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.InputAddress;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.InputInternationalDb;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class UiComponentError implements Parcelable {
    public static final Companion Companion = new Companion(0);

    public static final class Companion extends JsonAdapter<UiComponentError> {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.moshi.JsonAdapter
        @FromJson
        public UiComponentError fromJson(JsonReader jsonReader) throws IOException {
            String strNextString;
            Moshi moshi = new Moshi(new Moshi.Builder());
            JsonReader jsonReaderPeekJson = jsonReader.peekJson();
            jsonReaderPeekJson.beginObject();
            while (true) {
                if (!jsonReaderPeekJson.hasNext()) {
                    strNextString = null;
                    break;
                }
                if (Intrinsics.areEqual(jsonReaderPeekJson.nextName(), "type")) {
                    strNextString = jsonReaderPeekJson.nextString();
                    break;
                }
                jsonReaderPeekJson.skipValue();
            }
            if (strNextString == null) {
                return null;
            }
            int iHashCode = strNextString.hashCode();
            if (iHashCode != -816959144) {
                if (iHashCode != -212588636) {
                    if (iHashCode == 1658531967 && strNextString.equals(InputAddress.type)) {
                        return (UiComponentError) moshi.adapter(UiInputAddressComponentError.class).fromJson(jsonReader);
                    }
                } else if (strNextString.equals(InputInternationalDb.type)) {
                    return (UiComponentError) moshi.adapter(UiInputInternationalDbComponentError.class).fromJson(jsonReader);
                }
            } else if (strNextString.equals("gov_id_nfc")) {
                return (UiComponentError) moshi.adapter(UiGovernmentIdNfcScanComponentError.class).fromJson(jsonReader);
            }
            return (UiComponentError) moshi.adapter(UiInputComponentError.class).fromJson(jsonReader);
        }

        @Override // com.squareup.moshi.JsonAdapter
        @ToJson
        public void toJson(JsonWriter jsonWriter, UiComponentError uiComponentError) throws IOException {
            Moshi moshi = new Moshi(new Moshi.Builder());
            if (uiComponentError instanceof UiGovernmentIdNfcScanComponentError) {
                moshi.adapter(UiGovernmentIdNfcScanComponentError.class).toJson(jsonWriter, uiComponentError);
                return;
            }
            if (uiComponentError instanceof UiInputAddressComponentError) {
                moshi.adapter(UiInputAddressComponentError.class).toJson(jsonWriter, uiComponentError);
                return;
            }
            if (uiComponentError instanceof UiInputComponentError) {
                moshi.adapter(UiInputComponentError.class).toJson(jsonWriter, uiComponentError);
            } else if (uiComponentError instanceof UiInputInternationalDbComponentError) {
                moshi.adapter(UiInputInternationalDbComponentError.class).toJson(jsonWriter, uiComponentError);
            } else {
                if (uiComponentError != null) {
                    throw new NoWhenBranchMatchedException();
                }
                jsonWriter.nullValue();
            }
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class UiGovernmentIdNfcScanComponentError extends UiComponentError implements Parcelable {
        public static final Parcelable.Creator<UiGovernmentIdNfcScanComponentError> CREATOR = new Creator();
        public Map<String, String> message;
        public final String name;
        public final String type;

        public static final class Creator implements Parcelable.Creator<UiGovernmentIdNfcScanComponentError> {
            @Override // android.os.Parcelable.Creator
            public final UiGovernmentIdNfcScanComponentError createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new UiGovernmentIdNfcScanComponentError(string, string2, linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            public final UiGovernmentIdNfcScanComponentError[] newArray(int i2) {
                return new UiGovernmentIdNfcScanComponentError[i2];
            }
        }

        public UiGovernmentIdNfcScanComponentError(String str, String str2, Map<String, String> map) {
            super(0);
            this.name = str;
            this.type = str2;
            this.message = map;
        }

        public /* synthetic */ UiGovernmentIdNfcScanComponentError(String str, String str2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? "gov_id_nfc" : str2, map);
        }

        public static UiGovernmentIdNfcScanComponentError copy$default(UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError, String str, String str2, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = uiGovernmentIdNfcScanComponentError.name;
            }
            if ((i2 & 2) != 0) {
                str2 = uiGovernmentIdNfcScanComponentError.type;
            }
            if ((i2 & 4) != 0) {
                map = uiGovernmentIdNfcScanComponentError.message;
            }
            uiGovernmentIdNfcScanComponentError.getClass();
            return new UiGovernmentIdNfcScanComponentError(str, str2, map);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiGovernmentIdNfcScanComponentError)) {
                return false;
            }
            UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError = (UiGovernmentIdNfcScanComponentError) obj;
            return Intrinsics.areEqual(this.name, uiGovernmentIdNfcScanComponentError.name) && Intrinsics.areEqual(this.type, uiGovernmentIdNfcScanComponentError.type) && Intrinsics.areEqual(this.message, uiGovernmentIdNfcScanComponentError.message);
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.type);
        }

        public final String toString() {
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.message, MetricSchema$$ExternalSyntheticOutline2.m("UiGovernmentIdNfcScanComponentError(name=", this.name, ", type=", this.type, ", message="));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            Iterator itM = ResultOrError$$ExternalSyntheticLambda4.m(parcel, this.message);
            while (itM.hasNext()) {
                Map.Entry entry = (Map.Entry) itM.next();
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class UiInputAddressComponentError extends UiComponentError implements Parcelable {
        public static final Parcelable.Creator<UiInputAddressComponentError> CREATOR = new Creator();
        public Map<String, String> message;
        public final String name;
        public final String type;

        public static final class Creator implements Parcelable.Creator<UiInputAddressComponentError> {
            @Override // android.os.Parcelable.Creator
            public final UiInputAddressComponentError createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new UiInputAddressComponentError(string, string2, linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            public final UiInputAddressComponentError[] newArray(int i2) {
                return new UiInputAddressComponentError[i2];
            }
        }

        public UiInputAddressComponentError(String str, String str2, Map<String, String> map) {
            super(0);
            this.name = str;
            this.type = str2;
            this.message = map;
        }

        public static UiInputAddressComponentError copy$default(UiInputAddressComponentError uiInputAddressComponentError, String str, String str2, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = uiInputAddressComponentError.name;
            }
            if ((i2 & 2) != 0) {
                str2 = uiInputAddressComponentError.type;
            }
            if ((i2 & 4) != 0) {
                map = uiInputAddressComponentError.message;
            }
            uiInputAddressComponentError.getClass();
            return new UiInputAddressComponentError(str, str2, map);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiInputAddressComponentError)) {
                return false;
            }
            UiInputAddressComponentError uiInputAddressComponentError = (UiInputAddressComponentError) obj;
            return Intrinsics.areEqual(this.name, uiInputAddressComponentError.name) && Intrinsics.areEqual(this.type, uiInputAddressComponentError.type) && Intrinsics.areEqual(this.message, uiInputAddressComponentError.message);
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.type);
        }

        public final String toString() {
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.message, MetricSchema$$ExternalSyntheticOutline2.m("UiInputAddressComponentError(name=", this.name, ", type=", this.type, ", message="));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            Iterator itM = ResultOrError$$ExternalSyntheticLambda4.m(parcel, this.message);
            while (itM.hasNext()) {
                Map.Entry entry = (Map.Entry) itM.next();
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class UiInputComponentError extends UiComponentError implements Parcelable {
        public static final Parcelable.Creator<UiInputComponentError> CREATOR = new Creator();
        public final String message;
        public final String name;
        public final String type;

        public static final class Creator implements Parcelable.Creator<UiInputComponentError> {
            @Override // android.os.Parcelable.Creator
            public final UiInputComponentError createFromParcel(Parcel parcel) {
                return new UiInputComponentError(parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final UiInputComponentError[] newArray(int i2) {
                return new UiInputComponentError[i2];
            }
        }

        public UiInputComponentError(String str, String str2, String str3) {
            super(0);
            this.name = str;
            this.type = str2;
            this.message = str3;
        }

        public static UiInputComponentError copy$default(UiInputComponentError uiInputComponentError, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = uiInputComponentError.name;
            }
            if ((i2 & 2) != 0) {
                str2 = uiInputComponentError.type;
            }
            if ((i2 & 4) != 0) {
                str3 = uiInputComponentError.message;
            }
            uiInputComponentError.getClass();
            return new UiInputComponentError(str, str2, str3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiInputComponentError)) {
                return false;
            }
            UiInputComponentError uiInputComponentError = (UiInputComponentError) obj;
            return Intrinsics.areEqual(this.name, uiInputComponentError.name) && Intrinsics.areEqual(this.type, uiInputComponentError.type) && Intrinsics.areEqual(this.message, uiInputComponentError.message);
        }

        public final String getMessage() {
            return this.message;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.type);
        }

        public final String toString() {
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("UiInputComponentError(name=", this.name, ", type=", this.type, ", message="), this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            parcel.writeString(this.message);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class UiInputInternationalDbComponentError extends UiComponentError implements Parcelable {
        public static final Parcelable.Creator<UiInputInternationalDbComponentError> CREATOR = new Creator();
        public final Map<String, String> message;
        public final String name;
        public final String type;

        public static final class Creator implements Parcelable.Creator<UiInputInternationalDbComponentError> {
            @Override // android.os.Parcelable.Creator
            public final UiInputInternationalDbComponentError createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new UiInputInternationalDbComponentError(string, string2, linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            public final UiInputInternationalDbComponentError[] newArray(int i2) {
                return new UiInputInternationalDbComponentError[i2];
            }
        }

        public UiInputInternationalDbComponentError(String str, String str2, Map<String, String> map) {
            super(0);
            this.name = str;
            this.type = str2;
            this.message = map;
        }

        public static UiInputInternationalDbComponentError copy$default(UiInputInternationalDbComponentError uiInputInternationalDbComponentError, String str, String str2, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = uiInputInternationalDbComponentError.name;
            }
            if ((i2 & 2) != 0) {
                str2 = uiInputInternationalDbComponentError.type;
            }
            if ((i2 & 4) != 0) {
                map = uiInputInternationalDbComponentError.message;
            }
            uiInputInternationalDbComponentError.getClass();
            return new UiInputInternationalDbComponentError(str, str2, map);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiInputInternationalDbComponentError)) {
                return false;
            }
            UiInputInternationalDbComponentError uiInputInternationalDbComponentError = (UiInputInternationalDbComponentError) obj;
            return Intrinsics.areEqual(this.name, uiInputInternationalDbComponentError.name) && Intrinsics.areEqual(this.type, uiInputInternationalDbComponentError.type) && Intrinsics.areEqual(this.message, uiInputInternationalDbComponentError.message);
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.type);
        }

        public final String toString() {
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.message, MetricSchema$$ExternalSyntheticOutline2.m("UiInputInternationalDbComponentError(name=", this.name, ", type=", this.type, ", message="));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            Iterator itM = ResultOrError$$ExternalSyntheticLambda4.m(parcel, this.message);
            while (itM.hasNext()) {
                Map.Entry entry = (Map.Entry) itM.next();
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
    }

    private UiComponentError() {
    }

    public /* synthetic */ UiComponentError(int i2) {
        this();
    }

    public abstract String getName();
}
