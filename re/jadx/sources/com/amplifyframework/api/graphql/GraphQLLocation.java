package com.amplifyframework.api.graphql;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes18.dex */
public final class GraphQLLocation {
    private int column;
    private int line;

    public GraphQLLocation(int i2, int i3) {
        this.line = i2;
        this.column = i3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GraphQLLocation.class == obj.getClass()) {
            GraphQLLocation graphQLLocation = (GraphQLLocation) obj;
            if (this.line == graphQLLocation.line && this.column == graphQLLocation.column) {
                return true;
            }
        }
        return false;
    }

    public int getColumn() {
        return this.column;
    }

    public int getLine() {
        return this.line;
    }

    public int hashCode() {
        return (this.line * 31) + this.column;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("GraphQLLocation{line='");
        sb.append(this.line);
        sb.append("', column='");
        return ExifInterface$$ExternalSyntheticOutline0.m("'}", this.column, sb);
    }
}
