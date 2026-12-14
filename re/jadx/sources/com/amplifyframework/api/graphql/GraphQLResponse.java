package com.amplifyframework.api.graphql;

import a.D$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.api.ApiException;
import com.amplifyframework.util.Immutable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public final class GraphQLResponse<R> {
    private final R data;
    private final List<Error> errors;

    public static final class Error {
        private final Map<String, Object> extensions;
        private final List<GraphQLLocation> locations;
        private final String message;
        private final List<GraphQLPathSegment> path;

        public Error(@NonNull String str, @Nullable List<GraphQLLocation> list, @Nullable List<GraphQLPathSegment> list2, @Nullable Map<String, Object> map) {
            Objects.requireNonNull(str);
            this.message = str;
            this.locations = list;
            this.path = list2;
            this.extensions = map;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Error.class == obj.getClass()) {
                Error error = (Error) obj;
                if (ObjectsCompat.equals(this.message, error.message) && ObjectsCompat.equals(this.locations, error.locations) && ObjectsCompat.equals(this.path, error.path) && ObjectsCompat.equals(this.extensions, error.extensions)) {
                    return true;
                }
            }
            return false;
        }

        @Nullable
        public Map<String, Object> getExtensions() {
            return Immutable.of(this.extensions);
        }

        @Nullable
        public List<GraphQLLocation> getLocations() {
            return Immutable.of(this.locations);
        }

        @NonNull
        public String getMessage() {
            return this.message;
        }

        @Nullable
        public List<GraphQLPathSegment> getPath() {
            return Immutable.of(this.path);
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            List<GraphQLLocation> list = this.locations;
            int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
            List<GraphQLPathSegment> list2 = this.path;
            int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
            Map<String, Object> map = this.extensions;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("GraphQLResponse.Error{message='");
            sb.append(this.message);
            sb.append("', locations='");
            sb.append(this.locations);
            sb.append("', path='");
            sb.append(this.path);
            sb.append("', extensions='");
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m("'}", this.extensions, sb);
        }
    }

    public interface Factory {
        <R> GraphQLResponse<R> buildResponse(GraphQLRequest<R> graphQLRequest, String str) throws ApiException;
    }

    public GraphQLResponse(@Nullable R r2, @Nullable List<Error> list) {
        this.data = r2;
        ArrayList arrayList = new ArrayList();
        this.errors = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GraphQLResponse.class != obj.getClass()) {
            return false;
        }
        GraphQLResponse graphQLResponse = (GraphQLResponse) obj;
        if (ObjectsCompat.equals(this.data, graphQLResponse.data)) {
            return ObjectsCompat.equals(this.errors, graphQLResponse.errors);
        }
        return false;
    }

    public R getData() {
        return this.data;
    }

    @NonNull
    public List<Error> getErrors() {
        return this.errors;
    }

    public boolean hasData() {
        return this.data != null;
    }

    public boolean hasErrors() {
        return this.errors.size() > 0;
    }

    public int hashCode() {
        R r2 = this.data;
        int iHashCode = (r2 != null ? r2.hashCode() : 0) * 31;
        List<Error> list = this.errors;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("GraphQLResponse{data='");
        sb.append(this.data);
        sb.append("', errors='");
        return D$$ExternalSyntheticOutline0.m(sb, this.errors, "'}");
    }
}
