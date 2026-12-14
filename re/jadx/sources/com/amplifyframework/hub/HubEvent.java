package com.amplifyframework.hub;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class HubEvent<T> {
    private final T data;
    private final String name;
    private final UUID uuid = UUID.randomUUID();

    public interface Data<T> {
        HubEvent<T> toHubEvent();
    }

    private HubEvent(@NonNull String str, @Nullable T t2) {
        this.name = str;
        this.data = t2;
    }

    @NonNull
    public static <E extends Enum<E>> HubEvent<?> create(@NonNull E e2) {
        Objects.requireNonNull(e2);
        return new HubEvent<>(e2.toString(), null);
    }

    @NonNull
    public static <T, E extends Enum<E>> HubEvent<T> create(@NonNull E e2, @NonNull T t2) {
        Objects.requireNonNull(e2);
        Objects.requireNonNull(t2);
        return new HubEvent<>(e2.toString(), t2);
    }

    @NonNull
    public static HubEvent<?> create(@NonNull String str) {
        return new HubEvent<>(str, null);
    }

    @NonNull
    public static <T> HubEvent<T> create(@NonNull String str, @NonNull T t2) {
        return new HubEvent<>(str, t2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HubEvent.class != obj.getClass()) {
            return false;
        }
        HubEvent hubEvent = (HubEvent) obj;
        if (ObjectsCompat.equals(this.name, hubEvent.name) && ObjectsCompat.equals(this.data, hubEvent.data)) {
            return ObjectsCompat.equals(this.uuid, hubEvent.uuid);
        }
        return false;
    }

    @Nullable
    public T getData() {
        return this.data;
    }

    @NonNull
    public UUID getId() {
        return this.uuid;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        T t2 = this.data;
        int iHashCode2 = (iHashCode + (t2 != null ? t2.hashCode() : 0)) * 31;
        UUID uuid = this.uuid;
        return iHashCode2 + (uuid != null ? uuid.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return "HubEvent{name='" + this.name + "', data=" + this.data + ", uuid=" + this.uuid + AbstractJsonLexerKt.END_OBJ;
    }
}
