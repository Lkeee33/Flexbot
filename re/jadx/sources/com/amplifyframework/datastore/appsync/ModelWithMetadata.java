package com.amplifyframework.datastore.appsync;

import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;
import com.amazon.rabbit.smartpackage.SmartPackageBuildingMatcherImpl;
import com.amplifyframework.core.model.Model;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class ModelWithMetadata<M extends Model> {
    private final M model;
    private final ModelMetadata syncMetadata;

    public ModelWithMetadata(@NonNull M m2, @NonNull ModelMetadata modelMetadata) {
        Objects.requireNonNull(m2);
        this.model = m2;
        Objects.requireNonNull(modelMetadata);
        this.syncMetadata = new ModelMetadata(m2.getModelName() + SmartPackageBuildingMatcherImpl.PIPE_DELIMITER + m2.getPrimaryKeyString(), modelMetadata.isDeleted(), modelMetadata.getVersion(), modelMetadata.getLastChangedAt());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ModelWithMetadata.class != obj.getClass()) {
            return false;
        }
        ModelWithMetadata modelWithMetadata = (ModelWithMetadata) obj;
        if (ObjectsCompat.equals(this.model, modelWithMetadata.model)) {
            return ObjectsCompat.equals(this.syncMetadata, modelWithMetadata.syncMetadata);
        }
        return false;
    }

    @NonNull
    public M getModel() {
        return this.model;
    }

    @NonNull
    public ModelMetadata getSyncMetadata() {
        return this.syncMetadata;
    }

    public int hashCode() {
        M m2 = this.model;
        int iHashCode = (m2 != null ? m2.hashCode() : 0) * 31;
        ModelMetadata modelMetadata = this.syncMetadata;
        return iHashCode + (modelMetadata != null ? modelMetadata.hashCode() : 0);
    }

    public String toString() {
        return "ModelWithMetadata{model=" + this.model + ", syncMetadata=" + this.syncMetadata + AbstractJsonLexerKt.END_OBJ;
    }
}
