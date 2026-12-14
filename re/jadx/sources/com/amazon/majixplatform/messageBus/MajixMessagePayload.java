package com.amazon.majixplatform.messageBus;

import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: MessageBusAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", "", "<init>", "()V", "toByteArray", "", "StringPayload", "ByteArrayPayload", "JsonPayload", "EmptyPayload", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$ByteArrayPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$EmptyPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$JsonPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$StringPayload;", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MajixMessagePayload {

    /* JADX INFO: compiled from: MessageBusAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$ByteArrayPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", "payload", "", "<init>", "([B)V", "getPayload", "()[B", "toByteArray", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ByteArrayPayload extends MajixMessagePayload {
        private final byte[] payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ByteArrayPayload(byte[] payload) {
            super(null);
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.payload = payload;
        }

        public static /* synthetic */ ByteArrayPayload copy$default(ByteArrayPayload byteArrayPayload, byte[] bArr, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bArr = byteArrayPayload.payload;
            }
            return byteArrayPayload.copy(bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getPayload() {
            return this.payload;
        }

        public final ByteArrayPayload copy(byte[] payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new ByteArrayPayload(payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ByteArrayPayload) && Intrinsics.areEqual(this.payload, ((ByteArrayPayload) other).payload);
        }

        public final byte[] getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return Arrays.hashCode(this.payload);
        }

        @Override // com.amazon.majixplatform.messageBus.MajixMessagePayload
        public byte[] toByteArray() {
            return this.payload;
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ByteArrayPayload(payload=", Arrays.toString(this.payload), CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: MessageBusAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$EmptyPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", "<init>", "()V", OfferGroupMetricKeys.EMPTY, "", "getEMPTY", "()[B", "toByteArray", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmptyPayload extends MajixMessagePayload {
        public static final EmptyPayload INSTANCE = new EmptyPayload();
        private static final byte[] EMPTY = new byte[0];

        private EmptyPayload() {
            super(null);
        }

        public final byte[] getEMPTY() {
            return EMPTY;
        }

        @Override // com.amazon.majixplatform.messageBus.MajixMessagePayload
        public byte[] toByteArray() {
            return EMPTY;
        }
    }

    /* JADX INFO: compiled from: MessageBusAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$JsonPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", "payload", "Lcom/google/gson/JsonElement;", "<init>", "(Lcom/google/gson/JsonElement;)V", "getPayload", "()Lcom/google/gson/JsonElement;", "toByteArray", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class JsonPayload extends MajixMessagePayload {
        private final JsonElement payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsonPayload(JsonElement payload) {
            super(null);
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.payload = payload;
        }

        public static /* synthetic */ JsonPayload copy$default(JsonPayload jsonPayload, JsonElement jsonElement, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jsonElement = jsonPayload.payload;
            }
            return jsonPayload.copy(jsonElement);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonElement getPayload() {
            return this.payload;
        }

        public final JsonPayload copy(JsonElement payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new JsonPayload(payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JsonPayload) && Intrinsics.areEqual(this.payload, ((JsonPayload) other).payload);
        }

        public final JsonElement getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @Override // com.amazon.majixplatform.messageBus.MajixMessagePayload
        public byte[] toByteArray() {
            String string = this.payload.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }

        public String toString() {
            return "JsonPayload(payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: MessageBusAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/majixplatform/messageBus/MajixMessagePayload$StringPayload;", "Lcom/amazon/majixplatform/messageBus/MajixMessagePayload;", "payload", "", "<init>", "(Ljava/lang/String;)V", "getPayload", "()Ljava/lang/String;", "toByteArray", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StringPayload extends MajixMessagePayload {
        private final String payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringPayload(String payload) {
            super(null);
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.payload = payload;
        }

        public static /* synthetic */ StringPayload copy$default(StringPayload stringPayload, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stringPayload.payload;
            }
            return stringPayload.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public final StringPayload copy(String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new StringPayload(payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringPayload) && Intrinsics.areEqual(this.payload, ((StringPayload) other).payload);
        }

        public final String getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        @Override // com.amazon.majixplatform.messageBus.MajixMessagePayload
        public byte[] toByteArray() {
            byte[] bytes = this.payload.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StringPayload(payload=", this.payload, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private MajixMessagePayload() {
    }

    public /* synthetic */ MajixMessagePayload(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract byte[] toByteArray();
}
