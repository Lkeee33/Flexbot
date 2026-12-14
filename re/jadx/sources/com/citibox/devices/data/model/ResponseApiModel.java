package com.citibox.devices.data.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResponseApiModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0015\u0016J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0082\u0001\u0002\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/citibox/devices/data/model/ResponseApiModel;", "", "", "isSuccess", "()Z", "", EzetapConstants.CODE, "I", "getCode", "()I", "", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "", ExtendedNewsfeedRow.BODY, "[B", "getBody", "()[B", "Fail", CommunicationMetricFailedReason.SUCCESS, "Lcom/citibox/devices/data/model/ResponseApiModel$Fail;", "Lcom/citibox/devices/data/model/ResponseApiModel$Success;", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ResponseApiModel {
    public final byte[] body;
    public final int code;
    public final Map<String, String> headers;

    /* JADX INFO: compiled from: ResponseApiModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/citibox/devices/data/model/ResponseApiModel$Fail;", "Lcom/citibox/devices/data/model/ResponseApiModel;", EzetapConstants.CODE, "", "headers", "", "", ExtendedNewsfeedRow.BODY, "", "exception", "", "(ILjava/util/Map;[BLjava/lang/Throwable;)V", "getBody", "()[B", "getCode", "()I", "getException", "()Ljava/lang/Throwable;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Fail extends ResponseApiModel {
        public final byte[] body;
        public final int code;
        public final Throwable exception;
        public final Map<String, String> headers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fail(int i2, Map<String, String> headers, byte[] bArr, Throwable th) {
            super(i2, headers, bArr, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.code = i2;
            this.headers = headers;
            this.body = bArr;
            this.exception = th;
        }

        public /* synthetic */ Fail(int i2, Map map, byte[] bArr, Throwable th, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i3 & 4) != 0 ? null : bArr, (i3 & 8) != 0 ? null : th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Fail copy$default(Fail fail, int i2, Map map, byte[] bArr, Throwable th, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = fail.code;
            }
            if ((i3 & 2) != 0) {
                map = fail.headers;
            }
            if ((i3 & 4) != 0) {
                bArr = fail.body;
            }
            if ((i3 & 8) != 0) {
                th = fail.exception;
            }
            return fail.copy(i2, map, bArr, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getException() {
            return this.exception;
        }

        public final Fail copy(int code, Map<String, String> headers, byte[] body, Throwable exception) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Fail(code, headers, body, exception);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fail)) {
                return false;
            }
            Fail fail = (Fail) other;
            return this.code == fail.code && Intrinsics.areEqual(this.headers, fail.headers) && Intrinsics.areEqual(this.body, fail.body) && Intrinsics.areEqual(this.exception, fail.exception);
        }

        @Override // com.citibox.devices.data.model.ResponseApiModel
        public byte[] getBody() {
            return this.body;
        }

        @Override // com.citibox.devices.data.model.ResponseApiModel
        public int getCode() {
            return this.code;
        }

        public final Throwable getException() {
            return this.exception;
        }

        @Override // com.citibox.devices.data.model.ResponseApiModel
        public Map<String, String> getHeaders() {
            return this.headers;
        }

        public int hashCode() {
            int iM = DoubleList$$ExternalSyntheticOutline0.m(this.headers, Integer.hashCode(this.code) * 31, 31);
            byte[] bArr = this.body;
            int iHashCode = (iM + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            Throwable th = this.exception;
            return iHashCode + (th != null ? th.hashCode() : 0);
        }

        public String toString() {
            return "Fail(code=" + this.code + ", headers=" + this.headers + ", body=" + Arrays.toString(this.body) + ", exception=" + this.exception + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ResponseApiModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/citibox/devices/data/model/ResponseApiModel$Success;", "Lcom/citibox/devices/data/model/ResponseApiModel;", EzetapConstants.CODE, "", "headers", "", "", ExtendedNewsfeedRow.BODY, "", "(ILjava/util/Map;[B)V", "getBody", "()[B", "getCode", "()I", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "android-lib-devices-data_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Success extends ResponseApiModel {
        public final byte[] body;
        public final int code;
        public final Map<String, String> headers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(int i2, Map<String, String> headers, byte[] bArr) {
            super(i2, headers, bArr, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.code = i2;
            this.headers = headers;
            this.body = bArr;
        }

        public /* synthetic */ Success(int i2, Map map, byte[] bArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i3 & 4) != 0 ? null : bArr);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, int i2, Map map, byte[] bArr, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = success.code;
            }
            if ((i3 & 2) != 0) {
                map = success.headers;
            }
            if ((i3 & 4) != 0) {
                bArr = success.body;
            }
            return success.copy(i2, map, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        public final Success copy(int code, Map<String, String> headers, byte[] body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Success(code, headers, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.code == success.code && Intrinsics.areEqual(this.headers, success.headers) && Intrinsics.areEqual(this.body, success.body);
        }

        @Override // com.citibox.devices.data.model.ResponseApiModel
        public byte[] getBody() {
            return this.body;
        }

        @Override // com.citibox.devices.data.model.ResponseApiModel
        public int getCode() {
            return this.code;
        }

        @Override // com.citibox.devices.data.model.ResponseApiModel
        public Map<String, String> getHeaders() {
            return this.headers;
        }

        public int hashCode() {
            int iM = DoubleList$$ExternalSyntheticOutline0.m(this.headers, Integer.hashCode(this.code) * 31, 31);
            byte[] bArr = this.body;
            return iM + (bArr == null ? 0 : Arrays.hashCode(bArr));
        }

        public String toString() {
            String string = Arrays.toString(this.body);
            StringBuilder sb = new StringBuilder("Success(code=");
            sb.append(this.code);
            sb.append(", headers=");
            sb.append(this.headers);
            sb.append(", body=");
            return G$$ExternalSyntheticOutline0.m(sb, string, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public ResponseApiModel() {
        throw null;
    }

    public /* synthetic */ ResponseApiModel(int i2, Map map, byte[] bArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, map, (i3 & 4) != 0 ? null : bArr, null);
    }

    public ResponseApiModel(int i2, Map map, byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this.code = i2;
        this.headers = map;
        this.body = bArr;
    }

    public byte[] getBody() {
        return this.body;
    }

    public int getCode() {
        return this.code;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public final boolean isSuccess() {
        return this instanceof Success;
    }
}
