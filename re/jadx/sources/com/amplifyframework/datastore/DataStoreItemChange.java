package com.amplifyframework.datastore;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.amplifyframework.core.model.Model;
import java.util.Objects;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class DataStoreItemChange<T extends Model> {
    private final Initiator initiator;
    private final T item;
    private final Class<T> itemClass;
    private final Type type;
    private final UUID uuid;

    public static final class Builder<T extends Model> {
        private Initiator initiator;
        private T item;
        private Class<T> itemClass;
        private Type type;
        private UUID uuid;

        @NonNull
        @SuppressLint({"SyntheticAccessor"})
        public DataStoreItemChange<T> build() {
            UUID uuidRandomUUID = this.uuid;
            if (uuidRandomUUID == null) {
                uuidRandomUUID = UUID.randomUUID();
            }
            UUID uuid = uuidRandomUUID;
            randomUuid();
            Objects.requireNonNull(uuid);
            Type type = this.type;
            Objects.requireNonNull(type);
            T t2 = this.item;
            Objects.requireNonNull(t2);
            Class<T> cls = this.itemClass;
            Objects.requireNonNull(cls);
            Initiator initiator = this.initiator;
            Objects.requireNonNull(initiator);
            return new DataStoreItemChange<>(uuid, type, t2, cls, initiator, 0);
        }

        @NonNull
        public Builder<T> initiator(@NonNull Initiator initiator) {
            Objects.requireNonNull(initiator);
            this.initiator = initiator;
            return this;
        }

        @NonNull
        public Builder<T> item(@NonNull T t2) {
            Objects.requireNonNull(t2);
            this.item = t2;
            return this;
        }

        @NonNull
        public Builder<T> itemClass(@NonNull Class<T> cls) {
            Objects.requireNonNull(cls);
            this.itemClass = cls;
            return this;
        }

        @NonNull
        public Builder<T> randomUuid() {
            this.uuid = null;
            return this;
        }

        @NonNull
        public Builder<T> type(@NonNull Type type) {
            Objects.requireNonNull(type);
            this.type = type;
            return this;
        }

        @NonNull
        public Builder<T> uuid(@NonNull String str) {
            Objects.requireNonNull(str);
            this.uuid = UUID.fromString(str);
            return this;
        }
    }

    public enum Initiator {
        LOCAL,
        REMOTE
    }

    public enum Type {
        CREATE,
        UPDATE,
        DELETE
    }

    private DataStoreItemChange(UUID uuid, Type type, T t2, Class<T> cls, Initiator initiator) {
        this.uuid = uuid;
        this.type = type;
        this.item = t2;
        this.itemClass = cls;
        this.initiator = initiator;
    }

    public /* synthetic */ DataStoreItemChange(UUID uuid, Type type, Model model, Class cls, Initiator initiator, int i2) {
        this(uuid, type, model, cls, initiator);
    }

    @NonNull
    public static <T extends Model> Builder<T> builder() {
        return new Builder<>();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DataStoreItemChange.class == obj.getClass()) {
            DataStoreItemChange dataStoreItemChange = (DataStoreItemChange) obj;
            if (this.uuid.equals(dataStoreItemChange.uuid) && this.type == dataStoreItemChange.type && this.item.equals(dataStoreItemChange.item) && this.itemClass.equals(dataStoreItemChange.itemClass) && this.initiator == dataStoreItemChange.initiator) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.initiator.hashCode() + ((this.itemClass.hashCode() + ((this.item.hashCode() + ((this.type.hashCode() + (this.uuid.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @NonNull
    public Initiator initiator() {
        return this.initiator;
    }

    @NonNull
    public T item() {
        return this.item;
    }

    @NonNull
    public Class<T> itemClass() {
        return this.itemClass;
    }

    public String toString() {
        return "DataStoreItemChange{uuid=" + this.uuid + ", type=" + this.type + ", item=" + this.item + ", itemClass=" + this.itemClass + ", initiator=" + this.initiator + AbstractJsonLexerKt.END_OBJ;
    }

    @NonNull
    public Type type() {
        return this.type;
    }

    @NonNull
    public UUID uuid() {
        return this.uuid;
    }
}
