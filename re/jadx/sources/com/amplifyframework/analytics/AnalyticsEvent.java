package com.amplifyframework.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class AnalyticsEvent implements AnalyticsEventBehavior {
    private final String name;
    private final AnalyticsProperties properties;

    public static final class Builder {
        private String name;
        private AnalyticsProperties.Builder propertiesBuilder;

        private Builder() {
            this.propertiesBuilder = AnalyticsProperties.builder();
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        @NonNull
        public Builder addProperty(@NonNull String str, @NonNull Boolean bool) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(bool);
            this.propertiesBuilder.add(str, bool);
            return this;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, @NonNull Double d2) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(d2);
            this.propertiesBuilder.add(str, d2);
            return this;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, @NonNull Integer num) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(num);
            this.propertiesBuilder.add(str, num);
            return this;
        }

        @NonNull
        public Builder addProperty(@NonNull String str, @NonNull String str2) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(str2);
            this.propertiesBuilder.add(str, str2);
            return this;
        }

        @NonNull
        public AnalyticsEvent build() {
            return new AnalyticsEvent(this.name, this.propertiesBuilder.build(), 0);
        }

        @NonNull
        public Builder name(@NonNull String str) {
            Objects.requireNonNull(str);
            this.name = str;
            return this;
        }
    }

    private AnalyticsEvent(String str, AnalyticsProperties analyticsProperties) {
        this.name = str;
        this.properties = analyticsProperties;
    }

    public /* synthetic */ AnalyticsEvent(String str, AnalyticsProperties analyticsProperties, int i2) {
        this(str, analyticsProperties);
    }

    @NonNull
    public static Builder builder() {
        return new Builder(0);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AnalyticsEvent.class != obj.getClass()) {
            return false;
        }
        AnalyticsEvent analyticsEvent = (AnalyticsEvent) obj;
        if (ObjectsCompat.equals(getName(), analyticsEvent.getName())) {
            return ObjectsCompat.equals(getProperties(), analyticsEvent.getProperties());
        }
        return false;
    }

    @Override // com.amplifyframework.analytics.AnalyticsEventBehavior
    @NonNull
    public String getName() {
        return this.name;
    }

    @Override // com.amplifyframework.analytics.AnalyticsEventBehavior
    @NonNull
    public AnalyticsProperties getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return getProperties().hashCode() + (getName().hashCode() * 31);
    }

    @NonNull
    public String toString() {
        return "AnalyticsEvent{name='" + this.name + "', properties=" + this.properties + AbstractJsonLexerKt.END_OBJ;
    }
}
