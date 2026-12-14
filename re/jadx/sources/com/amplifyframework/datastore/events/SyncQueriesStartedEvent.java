package com.amplifyframework.datastore.events;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class SyncQueriesStartedEvent {
    private final String[] models;

    public SyncQueriesStartedEvent(String[] strArr) {
        this.models = (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SyncQueriesStartedEvent.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.models, ((SyncQueriesStartedEvent) obj).models);
    }

    public String[] getModels() {
        return this.models;
    }

    public int hashCode() {
        return Arrays.hashCode(this.models);
    }

    @NonNull
    public String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(AbstractJsonLexerKt.END_OBJ, Arrays.toString(this.models), new StringBuilder("SyncQueriesStartedEvent{models="));
    }
}
