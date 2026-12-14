package com.squareup.picasso;

import android.net.Uri;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public final class Request {
    private static final long TOO_LONG_LOG = TimeUnit.SECONDS.toNanos(5);
    public int id;
    public int networkPolicy;
    public final boolean onlyScaleDown;
    public final Picasso.Priority priority;
    public final int resourceId;
    public final String stableKey;
    public long started;
    public final int targetHeight;
    public final int targetWidth;
    public final List<Transformation> transformations;
    public final Uri uri;

    public static final class Builder {
        public boolean onlyScaleDown;
        public Picasso.Priority priority;
        public final int resourceId;
        public String stableKey;
        public int targetHeight;
        public int targetWidth;
        public ArrayList transformations;
        public final Uri uri;

        public Builder(Uri uri, int i2) {
            this.uri = uri;
            this.resourceId = i2;
        }
    }

    public Request(Uri uri, int i2, String str, ArrayList arrayList, int i3, int i4, boolean z2, Picasso.Priority priority) {
        this.uri = uri;
        this.resourceId = i2;
        this.stableKey = str;
        if (arrayList == null) {
            this.transformations = null;
        } else {
            this.transformations = Collections.unmodifiableList(arrayList);
        }
        this.targetWidth = i3;
        this.targetHeight = i4;
        this.onlyScaleDown = z2;
        this.priority = priority;
    }

    public final boolean hasSize() {
        return (this.targetWidth == 0 && this.targetHeight == 0) ? false : true;
    }

    public final String logId() {
        long jNanoTime = System.nanoTime() - this.started;
        if (jNanoTime > TOO_LONG_LOG) {
            return plainId() + '+' + TimeUnit.NANOSECONDS.toSeconds(jNanoTime) + GMTDateParser.SECONDS;
        }
        return plainId() + '+' + TimeUnit.NANOSECONDS.toMillis(jNanoTime) + "ms";
    }

    public final boolean needsMatrixTransform() {
        return hasSize();
    }

    public final String plainId() {
        return SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("[R"), this.id, AbstractJsonLexerKt.END_LIST);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        int i2 = this.resourceId;
        if (i2 > 0) {
            sb.append(i2);
        } else {
            sb.append(this.uri);
        }
        List<Transformation> list = this.transformations;
        if (list != null && !list.isEmpty()) {
            for (Transformation transformation : list) {
                sb.append(' ');
                sb.append(transformation.key());
            }
        }
        String str = this.stableKey;
        if (str != null) {
            sb.append(" stableKey(");
            sb.append(str);
            sb.append(')');
        }
        int i3 = this.targetWidth;
        if (i3 > 0) {
            sb.append(" resize(");
            sb.append(i3);
            sb.append(AbstractJsonLexerKt.COMMA);
            sb.append(this.targetHeight);
            sb.append(')');
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
