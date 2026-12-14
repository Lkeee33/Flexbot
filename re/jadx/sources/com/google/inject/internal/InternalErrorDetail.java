package com.google.inject.internal;

import com.google.common.base.CaseFormat;
import com.google.common.collect.ImmutableSet;
import com.google.inject.spi.ErrorDetail;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes15.dex */
public abstract class InternalErrorDetail<T extends ErrorDetail<T>> extends ErrorDetail<T> {
    private static final ImmutableSet<ErrorId> DOCUMENTED_ERRORS = ImmutableSet.builder().add(ErrorId.BINDING_ALREADY_SET).add(ErrorId.CAN_NOT_PROXY_CLASS).add(ErrorId.CIRCULAR_PROXY_DISABLED).add(ErrorId.DUPLICATE_BINDING_ANNOTATIONS).add(ErrorId.DUPLICATE_ELEMENT).add(ErrorId.DUPLICATE_SCOPES).add(ErrorId.ERROR_INJECTING_CONSTRUCTOR).add(ErrorId.ERROR_INJECTING_METHOD).add(ErrorId.ERROR_IN_CUSTOM_PROVIDER).add(ErrorId.INJECT_INNER_CLASS).add(ErrorId.MISSING_CONSTRUCTOR).add(ErrorId.MISSING_IMPLEMENTATION).add(ErrorId.NULL_INJECTED_INTO_NON_NULLABLE).add(ErrorId.NULL_VALUE_IN_MAP).add(ErrorId.SCOPE_NOT_FOUND).add(ErrorId.TOO_MANY_CONSTRUCTORS).build();
    private static final String DOC_BASE_URL = "https://github.com/google/guice/wiki/";
    public final ErrorId errorId;

    public InternalErrorDetail(ErrorId errorId, String str, Throwable th, List list) {
        super(str, list, th);
        this.errorId = errorId;
    }

    @Override // com.google.inject.spi.ErrorDetail
    public final Optional<String> getErrorIdentifier() {
        ErrorId errorId = ErrorId.OTHER;
        ErrorId errorId2 = this.errorId;
        if (errorId2 == errorId) {
            return Optional.empty();
        }
        return Optional.of("Guice/" + CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, errorId2.name()));
    }

    @Override // com.google.inject.spi.ErrorDetail
    public final Optional<String> getLearnMoreLink() {
        ImmutableSet<ErrorId> immutableSet = DOCUMENTED_ERRORS;
        ErrorId errorId = this.errorId;
        if (!immutableSet.contains(errorId)) {
            return Optional.empty();
        }
        return Optional.of(DOC_BASE_URL + errorId.name());
    }
}
