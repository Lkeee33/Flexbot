package com.amazon.accesspoint.security.message.security.model;

import com.amazon.accesspoint.security.message.SecurityMessageType;
import com.amazon.rabbit.android.presentation.pnv.LaunchPNVStateMachineActivity;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/* JADX INFO: loaded from: classes22.dex */
@JsonSubTypes({@JsonSubTypes.Type(name = "1", value = ChallengeRequestForDevice.class), @JsonSubTypes.Type(name = "2", value = ChallengeResponseFromDevice.class), @JsonSubTypes.Type(name = "3", value = CreateSessionRequestForDevice.class), @JsonSubTypes.Type(name = LaunchPNVStateMachineActivity.DEFAULT_LAST_K_DIGITS_TO_VERIFY, value = CreateSessionResponseFromDevice.class), @JsonSubTypes.Type(name = "5", value = ChallengeRequestForMobile.class), @JsonSubTypes.Type(name = "6", value = ChallengeResponseFromMobile.class)})
@JsonTypeInfo(include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "a", use = JsonTypeInfo.Id.NAME, visible = true)
public abstract class SecurityMessage {

    @JsonProperty("a")
    protected SecurityMessageType securityMessageType;

    @JsonProperty("b")
    protected int version;

    public SecurityMessage() {
    }

    public SecurityMessage(@JsonProperty("a") SecurityMessageType securityMessageType, @JsonProperty("b") int i2) {
        if (securityMessageType == null) {
            throw new NullPointerException("securityMessageType is marked non-null but is null");
        }
        this.securityMessageType = securityMessageType;
        this.version = i2;
    }

    @JsonProperty("a")
    public SecurityMessageType getSecurityMessageType() {
        return this.securityMessageType;
    }

    @JsonProperty("b")
    public int getVersion() {
        return this.version;
    }

    @JsonProperty("a")
    public void setSecurityMessageType(@JsonProperty("a") SecurityMessageType securityMessageType) {
        if (securityMessageType == null) {
            throw new NullPointerException("securityMessageType is marked non-null but is null");
        }
        this.securityMessageType = securityMessageType;
    }
}
