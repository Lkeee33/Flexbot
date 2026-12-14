package com.nimbusds.jose.jwk;

import com.nimbusds.jose.util.JSONObjectUtils;
import com.nimbusds.jwt.util.DateUtils;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes17.dex */
public final class KeyRevocation implements Serializable {
    public final Reason reason;
    public final Date revokedAt;

    public static class Reason {
        public final String value;
        public static final Reason UNSPECIFIED = new Reason("unspecified");
        public static final Reason COMPROMISED = new Reason("compromised");
        public static final Reason SUPERSEDED = new Reason("superseded");

        public Reason(String str) {
            Objects.requireNonNull(str);
            this.value = str;
        }

        public static Reason parse(String str) {
            Reason reason = UNSPECIFIED;
            if (reason.value.equals(str)) {
                return reason;
            }
            Reason reason2 = COMPROMISED;
            if (reason2.value.equals(str)) {
                return reason2;
            }
            Reason reason3 = SUPERSEDED;
            return reason3.value.equals(str) ? reason3 : new Reason(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Reason) {
                return Objects.equals(this.value, ((Reason) obj).value);
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hashCode(this.value);
        }

        public final String toString() {
            return this.value;
        }
    }

    public KeyRevocation(Date date, Reason reason) {
        Objects.requireNonNull(date);
        this.revokedAt = date;
        this.reason = reason;
    }

    public static KeyRevocation parse(Map<String, Object> map) throws ParseException {
        return new KeyRevocation(DateUtils.fromSecondsSinceEpoch(JSONObjectUtils.getLong(map, "revoked_at")), map.get("reason") != null ? Reason.parse(JSONObjectUtils.getString(map, "reason")) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyRevocation)) {
            return false;
        }
        KeyRevocation keyRevocation = (KeyRevocation) obj;
        return Objects.equals(this.revokedAt, keyRevocation.revokedAt) && Objects.equals(this.reason, keyRevocation.reason);
    }

    public final int hashCode() {
        return Objects.hash(this.revokedAt, this.reason);
    }
}
