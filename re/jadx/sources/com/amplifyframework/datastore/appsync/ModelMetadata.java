package com.amplifyframework.datastore.appsync;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.core.model.Model;
import com.amplifyframework.core.model.annotations.ModelConfig;
import com.amplifyframework.core.model.annotations.ModelField;
import com.amplifyframework.core.model.temporal.Temporal;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
@ModelConfig
public final class ModelMetadata implements Model {

    @ModelField(targetType = "Boolean")
    private final Boolean _deleted;

    @ModelField(targetType = "AWSTimestamp")
    private final Temporal.Timestamp _lastChangedAt;

    @ModelField(targetType = "Int")
    private final Integer _version;

    @ModelField(isRequired = true, targetType = "ID")
    private final String id;

    public ModelMetadata(@NonNull String str, @Nullable Boolean bool, @Nullable Integer num, @Nullable Temporal.Timestamp timestamp) {
        Objects.requireNonNull(str);
        this.id = str;
        this._deleted = bool;
        this._version = num;
        this._lastChangedAt = timestamp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ModelMetadata.class != obj.getClass()) {
            return false;
        }
        ModelMetadata modelMetadata = (ModelMetadata) obj;
        if (ObjectsCompat.equals(this.id, modelMetadata.id) && ObjectsCompat.equals(this._deleted, modelMetadata._deleted) && ObjectsCompat.equals(this._version, modelMetadata._version)) {
            return ObjectsCompat.equals(this._lastChangedAt, modelMetadata._lastChangedAt);
        }
        return false;
    }

    @Nullable
    public Temporal.Timestamp getLastChangedAt() {
        return this._lastChangedAt;
    }

    @Nullable
    public String getTypename() {
        return this.id.split("\\|")[0];
    }

    @Nullable
    public Integer getVersion() {
        return this._version;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Boolean bool = this._deleted;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Integer num = this._version;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        Temporal.Timestamp timestamp = this._lastChangedAt;
        return iHashCode3 + (timestamp != null ? timestamp.hashCode() : 0);
    }

    @Nullable
    public Boolean isDeleted() {
        return this._deleted;
    }

    @Override // com.amplifyframework.core.model.Model
    @NonNull
    public String resolveIdentifier() {
        return this.id;
    }

    public String toString() {
        return "ModelMetadata{id='" + this.id + "', _deleted=" + this._deleted + ", _version=" + this._version + ", _lastChangedAt=" + this._lastChangedAt + AbstractJsonLexerKt.END_OBJ;
    }
}
