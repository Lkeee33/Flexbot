package com.squareup.okhttp;

import a.G$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import com.squareup.okhttp.internal.Util;

/* JADX INFO: loaded from: classes19.dex */
public final class Challenge {
    public final String realm;
    public final String scheme;

    public Challenge(String str, String str2) {
        this.scheme = str;
        this.realm = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge = (Challenge) obj;
        return Util.equal(this.scheme, challenge.scheme) && Util.equal(this.realm, challenge.realm);
    }

    public final int hashCode() {
        String str = this.realm;
        int iHashCode = (899 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.scheme;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.scheme);
        sb.append(" realm=\"");
        return G$$ExternalSyntheticOutline0.m(sb, this.realm, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
    }
}
