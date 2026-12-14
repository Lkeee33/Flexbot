package com.amplifyframework.datastore.events;

import a.G$$ExternalSyntheticOutline0;
import com.amplifyframework.api.graphql.GraphQLResponse;
import com.amplifyframework.datastore.DataStoreChannelEventName;
import com.amplifyframework.hub.HubEvent;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class NonApplicableDataReceivedEvent implements HubEvent.Data<NonApplicableDataReceivedEvent> {
    private final List<GraphQLResponse.Error> errors;
    private final String model;

    public NonApplicableDataReceivedEvent(List<GraphQLResponse.Error> list, String str) {
        this.errors = list;
        this.model = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || NonApplicableDataReceivedEvent.class != obj.getClass()) {
            return false;
        }
        NonApplicableDataReceivedEvent nonApplicableDataReceivedEvent = (NonApplicableDataReceivedEvent) obj;
        if (Objects.equals(this.errors, nonApplicableDataReceivedEvent.errors)) {
            return Objects.equals(this.model, nonApplicableDataReceivedEvent.model);
        }
        return false;
    }

    public List<GraphQLResponse.Error> getErrors() {
        return this.errors;
    }

    public String getModel() {
        return this.model;
    }

    public int hashCode() {
        List<GraphQLResponse.Error> list = this.errors;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.model;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.amplifyframework.hub.HubEvent.Data
    public HubEvent<NonApplicableDataReceivedEvent> toHubEvent() {
        return HubEvent.create(DataStoreChannelEventName.NON_APPLICABLE_DATA_RECEIVED, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NonApplicableDataReceivedEvent{errors=");
        sb.append(this.errors);
        sb.append(", model='");
        return G$$ExternalSyntheticOutline0.m(sb, this.model, "'}");
    }
}
