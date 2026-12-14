package com.amazon.rabbit.android.config;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigRequestPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0003\u0016\u0017\u0018B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/config/ConfigRequestPayload;", "", "header", "Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Header;", "payload", "Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Body;", "<init>", "(Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Header;Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Body;)V", "getHeader", "()Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Header;", "getPayload", "()Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Body;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Header", "Body", "Companion", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConfigRequestPayload {
    public static final String TYPE_CONFIG_REQUEST = "config_request";
    public static final String VERSION = "1.0";
    private final Header header;
    private final Body payload;

    /* JADX INFO: compiled from: ConfigRequestPayload.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Body;", "", "<init>", "()V", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Body {
        public static final Body INSTANCE = new Body();

        private Body() {
        }
    }

    /* JADX INFO: compiled from: ConfigRequestPayload.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/config/ConfigRequestPayload$Header;", "", "type", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Header {
        private final String type;
        private final String version;

        /* JADX WARN: Multi-variable type inference failed */
        public Header() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Header(String type, String version) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(version, "version");
            this.type = type;
            this.version = version;
        }

        public /* synthetic */ Header(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? ConfigRequestPayload.TYPE_CONFIG_REQUEST : str, (i2 & 2) != 0 ? "1.0" : str2);
        }

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = header.type;
            }
            if ((i2 & 2) != 0) {
                str2 = header.version;
            }
            return header.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public final Header copy(String type, String version) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(version, "version");
            return new Header(type, version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.type, header.type) && Intrinsics.areEqual(this.version, header.version);
        }

        public final String getType() {
            return this.type;
        }

        public final String getVersion() {
            return this.version;
        }

        public int hashCode() {
            return this.version.hashCode() + (this.type.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Header(type=", this.type, ", version=", this.version, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConfigRequestPayload() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ConfigRequestPayload(Header header, Body payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ConfigRequestPayload(Header header, Body body, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            header = new Header(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this(header, (i2 & 2) != 0 ? Body.INSTANCE : body);
    }

    public static /* synthetic */ ConfigRequestPayload copy$default(ConfigRequestPayload configRequestPayload, Header header, Body body, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            header = configRequestPayload.header;
        }
        if ((i2 & 2) != 0) {
            body = configRequestPayload.payload;
        }
        return configRequestPayload.copy(header, body);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Body getPayload() {
        return this.payload;
    }

    public final ConfigRequestPayload copy(Header header, Body payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new ConfigRequestPayload(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigRequestPayload)) {
            return false;
        }
        ConfigRequestPayload configRequestPayload = (ConfigRequestPayload) other;
        return Intrinsics.areEqual(this.header, configRequestPayload.header) && Intrinsics.areEqual(this.payload, configRequestPayload.payload);
    }

    public final Header getHeader() {
        return this.header;
    }

    public final Body getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "ConfigRequestPayload(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
