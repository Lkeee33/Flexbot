package com.amazon.accesspoint.security.message.security.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.accesspoint.security.message.DeviceResponseCode;
import com.amazon.accesspoint.security.message.SecurityMessageType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes22.dex */
public class CreateSessionResponseFromDevice extends SecurityMessage {

    @JsonProperty("n")
    private DeviceResponseCode responseCode;

    public static class CreateSessionResponseFromDeviceBuilder {
        private DeviceResponseCode responseCode;
        private SecurityMessageType type;
        private int version;

        public CreateSessionResponseFromDevice build() {
            return new CreateSessionResponseFromDevice(this.type, this.version, this.responseCode);
        }

        public CreateSessionResponseFromDeviceBuilder responseCode(DeviceResponseCode deviceResponseCode) {
            this.responseCode = deviceResponseCode;
            return this;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.type);
            int i2 = this.version;
            return G$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "CreateSessionResponseFromDevice.CreateSessionResponseFromDeviceBuilder(type=", strValueOf, ", version=", ", responseCode="), String.valueOf(this.responseCode), CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public CreateSessionResponseFromDeviceBuilder type(SecurityMessageType securityMessageType) {
            this.type = securityMessageType;
            return this;
        }

        public CreateSessionResponseFromDeviceBuilder version(int i2) {
            this.version = i2;
            return this;
        }
    }

    private CreateSessionResponseFromDevice() {
    }

    public CreateSessionResponseFromDevice(SecurityMessageType securityMessageType, int i2, DeviceResponseCode deviceResponseCode) {
        super(securityMessageType, i2);
        this.responseCode = deviceResponseCode;
    }

    public static CreateSessionResponseFromDeviceBuilder builder() {
        return new CreateSessionResponseFromDeviceBuilder();
    }

    @JsonProperty("n")
    public DeviceResponseCode getResponseCode() {
        return this.responseCode;
    }
}
