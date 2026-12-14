package com.amplifyframework.core.model;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public interface Model {

    public enum Type {
        USER,
        SYSTEM
    }

    @NonNull
    default String getModelName() {
        return getClass().getSimpleName();
    }

    @NonNull
    default String getPrimaryKeyString() {
        try {
            return resolveIdentifier() instanceof ModelIdentifier ? ((ModelIdentifier) resolveIdentifier()).getIdentifier() : resolveIdentifier().toString();
        } catch (Exception e2) {
            throw new IllegalStateException("Invalid Primary Key", e2);
        }
    }

    @NonNull
    default Serializable resolveIdentifier() {
        try {
            Object objInvoke = getClass().getMethod("getId", null).invoke(this, null);
            Objects.requireNonNull(objInvoke);
            return (Serializable) objInvoke;
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Primary key field Id not found.", e2);
        } catch (NoSuchMethodException e3) {
            throw new IllegalStateException("Primary key field Id not found.", e3);
        } catch (InvocationTargetException e4) {
            throw new IllegalStateException("Primary key field Id not found.", e4);
        }
    }
}
