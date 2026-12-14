package com.amplifyframework.auth;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthDevice {
    private final String id;
    private final String name;

    private AuthDevice(String str, String str2) {
        this.id = str;
        this.name = str2;
    }

    public static AuthDevice fromId(@NonNull String str) {
        return fromId(str, null);
    }

    public static AuthDevice fromId(@NonNull String str, @Nullable String str2) {
        Objects.requireNonNull(str);
        return new AuthDevice(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthDevice.class == obj.getClass()) {
            AuthDevice authDevice = (AuthDevice) obj;
            if (ObjectsCompat.equals(getId(), authDevice.getId()) && ObjectsCompat.equals(getName(), authDevice.getName())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getId(), getName());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AuthDevice{id='");
        sb.append(this.id);
        sb.append("', name='");
        return G$$ExternalSyntheticOutline0.m(sb, this.name, "'}");
    }
}
