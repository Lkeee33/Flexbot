package com.amazon.requestmatchers;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.lang.reflect.Constructor;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public abstract class StringValuePattern implements NamedValueMatcher<String> {
    public static final AbsentPattern ABSENT = new AbsentPattern(null);
    protected final String expectedValue;

    public StringValuePattern(String str) {
        this.expectedValue = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.expectedValue, ((StringValuePattern) obj).expectedValue);
    }

    @Override // com.amazon.requestmatchers.NamedValueMatcher
    public String getExpected() {
        return getValue();
    }

    @Override // com.amazon.requestmatchers.NamedValueMatcher
    public final String getName() {
        for (Constructor<?> constructor : getClass().getDeclaredConstructors()) {
            if (constructor.getParameterAnnotations().length > 0 && constructor.getParameterAnnotations()[0].length > 0 && (constructor.getParameterAnnotations()[0][0] instanceof JsonProperty)) {
                return ((JsonProperty) constructor.getParameterAnnotations()[0][0]).value();
            }
        }
        throw new IllegalStateException("Constructor must have a first parameter annotatated with JsonProperty(\"<operator name>\")");
    }

    @JsonIgnore
    public String getValue() {
        return this.expectedValue;
    }

    public int hashCode() {
        return Objects.hashCode(this.expectedValue);
    }

    public Boolean isAbsent() {
        if (this != ABSENT) {
            return null;
        }
        return Boolean.TRUE;
    }

    @JsonIgnore
    public boolean isPresent() {
        return this != ABSENT;
    }

    @JsonIgnore
    public Boolean nullSafeIsAbsent() {
        return Boolean.valueOf(this == ABSENT);
    }

    public String toString() {
        return Exif$$ExternalSyntheticOutline0.m(getName(), " ", getValue());
    }
}
