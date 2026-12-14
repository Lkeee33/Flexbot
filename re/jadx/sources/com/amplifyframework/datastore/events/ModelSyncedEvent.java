package com.amplifyframework.datastore.events;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.datastore.DataStoreChannelEventName;
import com.amplifyframework.hub.HubEvent;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class ModelSyncedEvent implements HubEvent.Data<ModelSyncedEvent> {
    private final int added;
    private final int deleted;
    private final boolean isDeltaSync;
    private final boolean isFullSync;
    private final String model;
    private final int updated;

    public ModelSyncedEvent(String str, boolean z2, int i2, int i3, int i4) {
        this.added = i2;
        this.updated = i3;
        this.deleted = i4;
        this.model = str;
        this.isFullSync = z2;
        this.isDeltaSync = !z2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ModelSyncedEvent.class != obj.getClass()) {
            return false;
        }
        ModelSyncedEvent modelSyncedEvent = (ModelSyncedEvent) obj;
        if (ObjectsCompat.equals(this.model, modelSyncedEvent.model) && ObjectsCompat.equals(Boolean.valueOf(this.isFullSync), Boolean.valueOf(modelSyncedEvent.isFullSync)) && ObjectsCompat.equals(Boolean.valueOf(this.isDeltaSync), Boolean.valueOf(modelSyncedEvent.isDeltaSync)) && ObjectsCompat.equals(Integer.valueOf(this.added), Integer.valueOf(modelSyncedEvent.added)) && ObjectsCompat.equals(Integer.valueOf(this.updated), Integer.valueOf(modelSyncedEvent.updated))) {
            return ObjectsCompat.equals(Integer.valueOf(this.deleted), Integer.valueOf(modelSyncedEvent.deleted));
        }
        return false;
    }

    public int getAdded() {
        return this.added;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getModel() {
        return this.model;
    }

    public int getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        String str = this.model;
        return ((((((Boolean.valueOf(this.isDeltaSync).hashCode() + ((Boolean.valueOf(this.isFullSync).hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31)) * 31) + this.added) * 31) + this.updated) * 31) + this.deleted;
    }

    public boolean isDeltaSync() {
        return this.isDeltaSync;
    }

    public boolean isFullSync() {
        return this.isFullSync;
    }

    @Override // com.amplifyframework.hub.HubEvent.Data
    public HubEvent<ModelSyncedEvent> toHubEvent() {
        return HubEvent.create(DataStoreChannelEventName.MODEL_SYNCED, this);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ModelSyncedEvent{model=");
        sb.append(this.model);
        sb.append(", isFullSync=");
        sb.append(this.isFullSync);
        sb.append(", isDeltaSync=");
        sb.append(this.isDeltaSync);
        sb.append(", added=");
        sb.append(this.added);
        sb.append(", updated=");
        sb.append(this.updated);
        sb.append(", deleted=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.deleted, AbstractJsonLexerKt.END_OBJ);
    }
}
