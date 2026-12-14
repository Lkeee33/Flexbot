package com.amplifyframework.api.aws;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amplifyframework.api.ApiException;
import com.amplifyframework.core.model.ModelProvider;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes18.dex */
public final class ModelProviderLocator {
    private static final String DEFAULT_MODEL_PROVIDER_CLASS_NAME = "com.amplifyframework.datastore.generated.model.AmplifyModelProvider";
    private static final String GET_INSTANCE_ACCESSOR_METHOD_NAME = "getInstance";

    private ModelProviderLocator() {
    }

    public static ModelProvider locate() throws ApiException {
        return locate(DEFAULT_MODEL_PROVIDER_CLASS_NAME);
    }

    public static ModelProvider locate(@NonNull String str) throws ApiException {
        Objects.requireNonNull(str);
        try {
            Class<?> cls = Class.forName(str);
            if (!ModelProvider.class.isAssignableFrom(cls)) {
                throw new ApiException("Located class as " + cls.getName() + ", but it does not implement " + ModelProvider.class.getName() + InstructionFileId.DOT, c$$ExternalSyntheticOutline0.m(cls, new StringBuilder("Validate that "), " has not been modified since the time it was code-generated."));
            }
            try {
                try {
                    return (ModelProvider) cls.getDeclaredMethod(GET_INSTANCE_ACCESSOR_METHOD_NAME, null).invoke(null, null);
                } catch (IllegalAccessException e2) {
                    throw new ApiException(c$$ExternalSyntheticOutline0.m(cls, new StringBuilder("Tried to call "), "getInstance, but this method did not have public access."), e2, c$$ExternalSyntheticOutline0.m(cls, new StringBuilder("Validate that "), " has not been modified since the time it was code-generated."));
                } catch (InvocationTargetException e3) {
                    throw new ApiException(c$$ExternalSyntheticOutline0.m(cls, new StringBuilder("An exception was thrown from "), "getInstance while invoking via reflection."), e3, "This is not expected to occur. Contact AWS.");
                }
            } catch (NoSuchMethodException e4) {
                throw new ApiException(c$$ExternalSyntheticOutline0.m(cls, new StringBuilder("Found a code-generated model provider = "), ", however it had no static method named getInstance()!"), e4, c$$ExternalSyntheticOutline0.m(cls, new StringBuilder("Validate that "), " has not been modified since the time it was code-generated."));
            }
        } catch (ClassNotFoundException e5) {
            throw new ApiException("Failed to find code-generated model provider.", e5, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Validate that ", str, " is built into your project."));
        }
    }
}
