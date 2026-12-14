package com.amplifyframework.auth;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthUser {
    private String userId;
    private String username;

    public AuthUser(@NonNull String str, @NonNull String str2) {
        Objects.requireNonNull(str);
        this.userId = str;
        Objects.requireNonNull(str2);
        this.username = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthUser.class == obj.getClass()) {
            AuthUser authUser = (AuthUser) obj;
            if (ObjectsCompat.equals(getUserId(), authUser.getUserId()) && ObjectsCompat.equals(getUsername(), authUser.getUsername())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getUserId() {
        return this.userId;
    }

    @NonNull
    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getUserId(), getUsername());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AuthUser{userId='");
        sb.append(this.userId);
        sb.append("', username='");
        return G$$ExternalSyntheticOutline0.m(sb, this.username, "'}");
    }
}
