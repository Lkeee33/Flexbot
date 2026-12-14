package com.apollographql.apollo3.api;

import a.F$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Error.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class Error {
    public final Map<String, Object> extensions;
    public final List<Location> locations;
    public final String message;
    public final Map<String, Object> nonStandardFields;
    public final List<Object> path;

    /* JADX INFO: compiled from: Error.kt */
    public static final class Location {
        public final int column;
        public final int line;

        public Location(int i2, int i3) {
            this.line = i2;
            this.column = i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Location(line = ");
            sb.append(this.line);
            sb.append(", column = ");
            return SieveCache$$ExternalSyntheticOutline0.m(sb, this.column, ')');
        }
    }

    public Error(String message, List list, List list2, Map map, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.locations = list;
        this.path = list2;
        this.extensions = map;
        this.nonStandardFields = linkedHashMap;
    }

    @Deprecated
    public static /* synthetic */ void getCustomAttributes$annotations() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Error(message = ");
        sb.append(this.message);
        sb.append(", locations = ");
        sb.append(this.locations);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", extensions = ");
        sb.append(this.extensions);
        sb.append(", nonStandardFields = ");
        return F$$ExternalSyntheticOutline0.m(sb, (Map) this.nonStandardFields, ')');
    }
}
