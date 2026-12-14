package com.withpersona.sdk2.inquiry.network.core;

import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonClass;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class InternalErrorInfo implements Parcelable {
    public static final Companion Companion = new Companion(0);
    private static final JsonAdapter<Object> fallbackAdapter = new JsonAdapter<Object>() { // from class: com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$Companion$fallbackAdapter$1
        @Override // com.squareup.moshi.JsonAdapter
        public final Object fromJson(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            jsonReader.endObject();
            return null;
        }

        @Override // com.squareup.moshi.JsonAdapter
        public final void toJson(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.beginObject().name("message").value("Error with class '" + (obj != null ? obj.getClass().getCanonicalName() : null) + "' does not have a json adapter registered.").endObject();
        }
    }.nullSafe();

    @JsonClass(generateAdapter = true)
    public static final class CameraErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<CameraErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<CameraErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final CameraErrorInfo createFromParcel(Parcel parcel) {
                return new CameraErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final CameraErrorInfo[] newArray(int i2) {
                return new CameraErrorInfo[i2];
            }
        }

        public CameraErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public static CameraErrorInfo copy$default(CameraErrorInfo cameraErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = cameraErrorInfo.message;
            }
            cameraErrorInfo.getClass();
            return new CameraErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CameraErrorInfo) && Intrinsics.areEqual(this.message, ((CameraErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CameraErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class ConfigurationErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<ConfigurationErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<ConfigurationErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final ConfigurationErrorInfo createFromParcel(Parcel parcel) {
                return new ConfigurationErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final ConfigurationErrorInfo[] newArray(int i2) {
                return new ConfigurationErrorInfo[i2];
            }
        }

        public ConfigurationErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public static ConfigurationErrorInfo copy$default(ConfigurationErrorInfo configurationErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = configurationErrorInfo.message;
            }
            configurationErrorInfo.getClass();
            return new ConfigurationErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfigurationErrorInfo) && Intrinsics.areEqual(this.message, ((ConfigurationErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ConfigurationErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class IntegrationErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<IntegrationErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<IntegrationErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final IntegrationErrorInfo createFromParcel(Parcel parcel) {
                return new IntegrationErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final IntegrationErrorInfo[] newArray(int i2) {
                return new IntegrationErrorInfo[i2];
            }
        }

        public IntegrationErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public static IntegrationErrorInfo copy$default(IntegrationErrorInfo integrationErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = integrationErrorInfo.message;
            }
            integrationErrorInfo.getClass();
            return new IntegrationErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IntegrationErrorInfo) && Intrinsics.areEqual(this.message, ((IntegrationErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("IntegrationErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class InvalidOneTimeLinkCode extends InternalErrorInfo {
        public static final Parcelable.Creator<InvalidOneTimeLinkCode> CREATOR = new Creator();
        public final String oneTimeLinkCode;

        public static final class Creator implements Parcelable.Creator<InvalidOneTimeLinkCode> {
            @Override // android.os.Parcelable.Creator
            public final InvalidOneTimeLinkCode createFromParcel(Parcel parcel) {
                return new InvalidOneTimeLinkCode(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final InvalidOneTimeLinkCode[] newArray(int i2) {
                return new InvalidOneTimeLinkCode[i2];
            }
        }

        public InvalidOneTimeLinkCode(String str) {
            super(0);
            this.oneTimeLinkCode = str;
        }

        public static InvalidOneTimeLinkCode copy$default(InvalidOneTimeLinkCode invalidOneTimeLinkCode, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = invalidOneTimeLinkCode.oneTimeLinkCode;
            }
            invalidOneTimeLinkCode.getClass();
            return new InvalidOneTimeLinkCode(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InvalidOneTimeLinkCode) && Intrinsics.areEqual(this.oneTimeLinkCode, ((InvalidOneTimeLinkCode) obj).oneTimeLinkCode);
        }

        public final int hashCode() {
            return this.oneTimeLinkCode.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("InvalidOneTimeLinkCode(oneTimeLinkCode=", this.oneTimeLinkCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.oneTimeLinkCode);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class NetworkErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<NetworkErrorInfo> CREATOR = new Creator();
        public final int code;
        public final boolean isRecoverable;
        public final String message;
        public final ErrorResponse.Error responseError;

        public static final class Creator implements Parcelable.Creator<NetworkErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final NetworkErrorInfo createFromParcel(Parcel parcel) {
                return new NetworkErrorInfo(parcel.readInt(), parcel.readString(), parcel.readInt() != 0, (ErrorResponse.Error) parcel.readParcelable(NetworkErrorInfo.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            public final NetworkErrorInfo[] newArray(int i2) {
                return new NetworkErrorInfo[i2];
            }
        }

        public NetworkErrorInfo(int i2, String str, boolean z2, ErrorResponse.Error error) {
            super(0);
            this.code = i2;
            this.message = str;
            this.isRecoverable = z2;
            this.responseError = error;
        }

        public /* synthetic */ NetworkErrorInfo(int i2, String str, boolean z2, ErrorResponse.Error error, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, str, z2, (i3 & 8) != 0 ? null : error);
        }

        public static NetworkErrorInfo copy$default(NetworkErrorInfo networkErrorInfo, int i2, String str, boolean z2, ErrorResponse.Error error, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = networkErrorInfo.code;
            }
            if ((i3 & 2) != 0) {
                str = networkErrorInfo.message;
            }
            if ((i3 & 4) != 0) {
                z2 = networkErrorInfo.isRecoverable;
            }
            if ((i3 & 8) != 0) {
                error = networkErrorInfo.responseError;
            }
            networkErrorInfo.getClass();
            return new NetworkErrorInfo(i2, str, z2, error);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetworkErrorInfo)) {
                return false;
            }
            NetworkErrorInfo networkErrorInfo = (NetworkErrorInfo) obj;
            return this.code == networkErrorInfo.code && Intrinsics.areEqual(this.message, networkErrorInfo.message) && this.isRecoverable == networkErrorInfo.isRecoverable && Intrinsics.areEqual(this.responseError, networkErrorInfo.responseError);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.code) * 31;
            String str = this.message;
            int iM = J$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isRecoverable);
            ErrorResponse.Error error = this.responseError;
            return iM + (error != null ? error.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(this.code, "NetworkErrorInfo(code=", ", message=", this.message, ", isRecoverable=");
            sbM.append(this.isRecoverable);
            sbM.append(", responseError=");
            sbM.append(this.responseError);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.code);
            parcel.writeString(this.message);
            parcel.writeInt(this.isRecoverable ? 1 : 0);
            parcel.writeParcelable(this.responseError, i2);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class NoDiskSpaceErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<NoDiskSpaceErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<NoDiskSpaceErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final NoDiskSpaceErrorInfo createFromParcel(Parcel parcel) {
                return new NoDiskSpaceErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final NoDiskSpaceErrorInfo[] newArray(int i2) {
                return new NoDiskSpaceErrorInfo[i2];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public NoDiskSpaceErrorInfo() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public NoDiskSpaceErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public /* synthetic */ NoDiskSpaceErrorInfo(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "No disk space available." : str);
        }

        public static NoDiskSpaceErrorInfo copy$default(NoDiskSpaceErrorInfo noDiskSpaceErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = noDiskSpaceErrorInfo.message;
            }
            noDiskSpaceErrorInfo.getClass();
            return new NoDiskSpaceErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NoDiskSpaceErrorInfo) && Intrinsics.areEqual(this.message, ((NoDiskSpaceErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("NoDiskSpaceErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class PermissionErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<PermissionErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<PermissionErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final PermissionErrorInfo createFromParcel(Parcel parcel) {
                return new PermissionErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final PermissionErrorInfo[] newArray(int i2) {
                return new PermissionErrorInfo[i2];
            }
        }

        public PermissionErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public static PermissionErrorInfo copy$default(PermissionErrorInfo permissionErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = permissionErrorInfo.message;
            }
            permissionErrorInfo.getClass();
            return new PermissionErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PermissionErrorInfo) && Intrinsics.areEqual(this.message, ((PermissionErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PermissionErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class UnknownErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<UnknownErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<UnknownErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final UnknownErrorInfo createFromParcel(Parcel parcel) {
                return new UnknownErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final UnknownErrorInfo[] newArray(int i2) {
                return new UnknownErrorInfo[i2];
            }
        }

        public UnknownErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public static UnknownErrorInfo copy$default(UnknownErrorInfo unknownErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = unknownErrorInfo.message;
            }
            unknownErrorInfo.getClass();
            return new UnknownErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UnknownErrorInfo) && Intrinsics.areEqual(this.message, ((UnknownErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UnknownErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    @JsonClass(generateAdapter = true)
    public static final class WebRtcIntegrationErrorInfo extends InternalErrorInfo {
        public static final Parcelable.Creator<WebRtcIntegrationErrorInfo> CREATOR = new Creator();
        public final String message;

        public static final class Creator implements Parcelable.Creator<WebRtcIntegrationErrorInfo> {
            @Override // android.os.Parcelable.Creator
            public final WebRtcIntegrationErrorInfo createFromParcel(Parcel parcel) {
                return new WebRtcIntegrationErrorInfo(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final WebRtcIntegrationErrorInfo[] newArray(int i2) {
                return new WebRtcIntegrationErrorInfo[i2];
            }
        }

        public WebRtcIntegrationErrorInfo(String str) {
            super(0);
            this.message = str;
        }

        public static WebRtcIntegrationErrorInfo copy$default(WebRtcIntegrationErrorInfo webRtcIntegrationErrorInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = webRtcIntegrationErrorInfo.message;
            }
            webRtcIntegrationErrorInfo.getClass();
            return new WebRtcIntegrationErrorInfo(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof WebRtcIntegrationErrorInfo) && Intrinsics.areEqual(this.message, ((WebRtcIntegrationErrorInfo) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("WebRtcIntegrationErrorInfo(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.message);
        }
    }

    private InternalErrorInfo() {
    }

    public /* synthetic */ InternalErrorInfo(int i2) {
        this();
    }
}
