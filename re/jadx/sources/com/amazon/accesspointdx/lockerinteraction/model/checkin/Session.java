package com.amazon.accesspointdx.lockerinteraction.model.checkin;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class Session {

    @SerializedName("com")
    private List<Command> commands;

    @SerializedName("cpv")
    private Long communicationProtocolVersion;

    @SerializedName("ct")
    private Double connectTimeoutInMs;

    @SerializedName("cid")
    private String connectionIdentifier;

    @SerializedName("dt")
    private Double discoverTimeoutInMs;

    @SerializedName("est")
    private String encryptedSessionExpirationTimeStamp;

    @SerializedName("esid")
    private String encryptedSessionId;

    @SerializedName("sc")
    private SecurityCredentials securityCredentials;

    @SerializedName("sid")
    private String sessionId;

    @SerializedName("slots")
    private List<CheckInSlot> slots;

    public static class SessionBuilder {
        private List<Command> commands;
        private Long communicationProtocolVersion;
        private Double connectTimeoutInMs;
        private String connectionIdentifier;
        private Double discoverTimeoutInMs;
        private String encryptedSessionExpirationTimeStamp;
        private String encryptedSessionId;
        private SecurityCredentials securityCredentials;
        private String sessionId;
        private List<CheckInSlot> slots;

        public Session build() {
            return new Session(this.sessionId, this.encryptedSessionId, this.connectionIdentifier, this.communicationProtocolVersion, this.securityCredentials, this.commands, this.slots, this.connectTimeoutInMs, this.encryptedSessionExpirationTimeStamp, this.discoverTimeoutInMs);
        }

        public SessionBuilder commands(List<Command> list) {
            if (list == null) {
                throw new NullPointerException("commands is marked non-null but is null");
            }
            this.commands = list;
            return this;
        }

        public SessionBuilder communicationProtocolVersion(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("communicationProtocolVersion is marked non-null but is null");
            }
            this.communicationProtocolVersion = l2;
            return this;
        }

        public SessionBuilder connectTimeoutInMs(Double d2) {
            this.connectTimeoutInMs = d2;
            return this;
        }

        public SessionBuilder connectionIdentifier(String str) {
            if (str == null) {
                throw new NullPointerException("connectionIdentifier is marked non-null but is null");
            }
            this.connectionIdentifier = str;
            return this;
        }

        public SessionBuilder discoverTimeoutInMs(Double d2) {
            this.discoverTimeoutInMs = d2;
            return this;
        }

        public SessionBuilder encryptedSessionExpirationTimeStamp(String str) {
            if (str == null) {
                throw new NullPointerException("encryptedSessionExpirationTimeStamp is marked non-null but is null");
            }
            this.encryptedSessionExpirationTimeStamp = str;
            return this;
        }

        public SessionBuilder encryptedSessionId(String str) {
            if (str == null) {
                throw new NullPointerException("encryptedSessionId is marked non-null but is null");
            }
            this.encryptedSessionId = str;
            return this;
        }

        public SessionBuilder securityCredentials(SecurityCredentials securityCredentials) {
            if (securityCredentials == null) {
                throw new NullPointerException("securityCredentials is marked non-null but is null");
            }
            this.securityCredentials = securityCredentials;
            return this;
        }

        public SessionBuilder sessionId(String str) {
            if (str == null) {
                throw new NullPointerException("sessionId is marked non-null but is null");
            }
            this.sessionId = str;
            return this;
        }

        public SessionBuilder slots(List<CheckInSlot> list) {
            if (list == null) {
                throw new NullPointerException("slots is marked non-null but is null");
            }
            this.slots = list;
            return this;
        }

        public String toString() {
            return "Session.SessionBuilder(sessionId=" + this.sessionId + ", encryptedSessionId=" + this.encryptedSessionId + ", connectionIdentifier=" + this.connectionIdentifier + ", communicationProtocolVersion=" + this.communicationProtocolVersion + ", securityCredentials=" + this.securityCredentials + ", commands=" + this.commands + ", slots=" + this.slots + ", connectTimeoutInMs=" + this.connectTimeoutInMs + ", encryptedSessionExpirationTimeStamp=" + this.encryptedSessionExpirationTimeStamp + ", discoverTimeoutInMs=" + this.discoverTimeoutInMs + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public Session(String str, String str2, String str3, Long l2, SecurityCredentials securityCredentials, List<Command> list, List<CheckInSlot> list2, Double d2, String str4, Double d3) {
        if (str == null) {
            throw new NullPointerException("sessionId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("encryptedSessionId is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("connectionIdentifier is marked non-null but is null");
        }
        if (l2 == null) {
            throw new NullPointerException("communicationProtocolVersion is marked non-null but is null");
        }
        if (securityCredentials == null) {
            throw new NullPointerException("securityCredentials is marked non-null but is null");
        }
        if (list == null) {
            throw new NullPointerException("commands is marked non-null but is null");
        }
        if (list2 == null) {
            throw new NullPointerException("slots is marked non-null but is null");
        }
        if (str4 == null) {
            throw new NullPointerException("encryptedSessionExpirationTimeStamp is marked non-null but is null");
        }
        this.sessionId = str;
        this.encryptedSessionId = str2;
        this.connectionIdentifier = str3;
        this.communicationProtocolVersion = l2;
        this.securityCredentials = securityCredentials;
        this.commands = list;
        this.slots = list2;
        this.connectTimeoutInMs = d2;
        this.encryptedSessionExpirationTimeStamp = str4;
        this.discoverTimeoutInMs = d3;
    }

    public static SessionBuilder builder() {
        return new SessionBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Session;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Session)) {
            return false;
        }
        Session session = (Session) obj;
        if (!session.canEqual(this)) {
            return false;
        }
        Long communicationProtocolVersion = getCommunicationProtocolVersion();
        Long communicationProtocolVersion2 = session.getCommunicationProtocolVersion();
        if (communicationProtocolVersion != null ? !communicationProtocolVersion.equals(communicationProtocolVersion2) : communicationProtocolVersion2 != null) {
            return false;
        }
        Double connectTimeoutInMs = getConnectTimeoutInMs();
        Double connectTimeoutInMs2 = session.getConnectTimeoutInMs();
        if (connectTimeoutInMs != null ? !connectTimeoutInMs.equals(connectTimeoutInMs2) : connectTimeoutInMs2 != null) {
            return false;
        }
        Double discoverTimeoutInMs = getDiscoverTimeoutInMs();
        Double discoverTimeoutInMs2 = session.getDiscoverTimeoutInMs();
        if (discoverTimeoutInMs != null ? !discoverTimeoutInMs.equals(discoverTimeoutInMs2) : discoverTimeoutInMs2 != null) {
            return false;
        }
        String sessionId = getSessionId();
        String sessionId2 = session.getSessionId();
        if (sessionId != null ? !sessionId.equals(sessionId2) : sessionId2 != null) {
            return false;
        }
        String encryptedSessionId = getEncryptedSessionId();
        String encryptedSessionId2 = session.getEncryptedSessionId();
        if (encryptedSessionId != null ? !encryptedSessionId.equals(encryptedSessionId2) : encryptedSessionId2 != null) {
            return false;
        }
        String connectionIdentifier = getConnectionIdentifier();
        String connectionIdentifier2 = session.getConnectionIdentifier();
        if (connectionIdentifier != null ? !connectionIdentifier.equals(connectionIdentifier2) : connectionIdentifier2 != null) {
            return false;
        }
        SecurityCredentials securityCredentials = getSecurityCredentials();
        SecurityCredentials securityCredentials2 = session.getSecurityCredentials();
        if (securityCredentials != null ? !securityCredentials.equals(securityCredentials2) : securityCredentials2 != null) {
            return false;
        }
        List<Command> commands = getCommands();
        List<Command> commands2 = session.getCommands();
        if (commands != null ? !commands.equals(commands2) : commands2 != null) {
            return false;
        }
        List<CheckInSlot> slots = getSlots();
        List<CheckInSlot> slots2 = session.getSlots();
        if (slots != null ? !slots.equals(slots2) : slots2 != null) {
            return false;
        }
        String encryptedSessionExpirationTimeStamp = getEncryptedSessionExpirationTimeStamp();
        String encryptedSessionExpirationTimeStamp2 = session.getEncryptedSessionExpirationTimeStamp();
        return encryptedSessionExpirationTimeStamp != null ? encryptedSessionExpirationTimeStamp.equals(encryptedSessionExpirationTimeStamp2) : encryptedSessionExpirationTimeStamp2 == null;
    }

    public List<Command> getCommands() {
        return this.commands;
    }

    public Long getCommunicationProtocolVersion() {
        return this.communicationProtocolVersion;
    }

    public Double getConnectTimeoutInMs() {
        return this.connectTimeoutInMs;
    }

    public String getConnectionIdentifier() {
        return this.connectionIdentifier;
    }

    public Double getDiscoverTimeoutInMs() {
        return this.discoverTimeoutInMs;
    }

    public String getEncryptedSessionExpirationTimeStamp() {
        return this.encryptedSessionExpirationTimeStamp;
    }

    public String getEncryptedSessionId() {
        return this.encryptedSessionId;
    }

    public SecurityCredentials getSecurityCredentials() {
        return this.securityCredentials;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public List<CheckInSlot> getSlots() {
        return this.slots;
    }

    public int hashCode() {
        Long communicationProtocolVersion = getCommunicationProtocolVersion();
        int iHashCode = communicationProtocolVersion == null ? 43 : communicationProtocolVersion.hashCode();
        Double connectTimeoutInMs = getConnectTimeoutInMs();
        int iHashCode2 = ((iHashCode + 59) * 59) + (connectTimeoutInMs == null ? 43 : connectTimeoutInMs.hashCode());
        Double discoverTimeoutInMs = getDiscoverTimeoutInMs();
        int iHashCode3 = (iHashCode2 * 59) + (discoverTimeoutInMs == null ? 43 : discoverTimeoutInMs.hashCode());
        String sessionId = getSessionId();
        int iHashCode4 = (iHashCode3 * 59) + (sessionId == null ? 43 : sessionId.hashCode());
        String encryptedSessionId = getEncryptedSessionId();
        int iHashCode5 = (iHashCode4 * 59) + (encryptedSessionId == null ? 43 : encryptedSessionId.hashCode());
        String connectionIdentifier = getConnectionIdentifier();
        int iHashCode6 = (iHashCode5 * 59) + (connectionIdentifier == null ? 43 : connectionIdentifier.hashCode());
        SecurityCredentials securityCredentials = getSecurityCredentials();
        int iHashCode7 = (iHashCode6 * 59) + (securityCredentials == null ? 43 : securityCredentials.hashCode());
        List<Command> commands = getCommands();
        int iHashCode8 = (iHashCode7 * 59) + (commands == null ? 43 : commands.hashCode());
        List<CheckInSlot> slots = getSlots();
        int i2 = iHashCode8 * 59;
        int iHashCode9 = slots == null ? 43 : slots.hashCode();
        String encryptedSessionExpirationTimeStamp = getEncryptedSessionExpirationTimeStamp();
        return ((i2 + iHashCode9) * 59) + (encryptedSessionExpirationTimeStamp != null ? encryptedSessionExpirationTimeStamp.hashCode() : 43);
    }

    public String toString() {
        return "Session(sessionId=" + getSessionId() + ", connectionIdentifier=" + getConnectionIdentifier() + ", communicationProtocolVersion=" + getCommunicationProtocolVersion() + ", commands=" + getCommands() + ", slots=" + getSlots() + ", connectTimeoutInMs=" + getConnectTimeoutInMs() + ", discoverTimeoutInMs=" + getDiscoverTimeoutInMs() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
