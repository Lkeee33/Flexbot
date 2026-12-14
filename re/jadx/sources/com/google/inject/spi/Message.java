package com.google.inject.spi;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.inject.internal.ErrorId;
import com.google.inject.internal.GenericErrorDetail;
import com.google.inject.internal.GuiceInternal;
import com.google.inject.internal.MissingConstructorError;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public final class Message implements Serializable {
    private static final long serialVersionUID = 0;
    public final ErrorDetail<?> errorDetail;
    public final ErrorId errorId;

    public Message(ImmutableList immutableList, String str, NullPointerException nullPointerException) {
        this(ErrorId.OTHER, str, nullPointerException, immutableList);
    }

    public Message(ErrorId errorId, ErrorDetail<?> errorDetail) {
        this.errorId = errorId;
        this.errorDetail = errorDetail;
    }

    public Message(ErrorId errorId, String str, Throwable th, List list) {
        this.errorId = errorId;
        this.errorDetail = new GenericErrorDetail(errorId, str, th, list);
    }

    public Message(GuiceInternal guiceInternal, ErrorId errorId, MissingConstructorError missingConstructorError) {
        Preconditions.checkNotNull(guiceInternal);
        this.errorId = errorId;
        this.errorDetail = missingConstructorError;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Message) {
            return this.errorDetail.equals(((Message) obj).errorDetail);
        }
        return false;
    }

    public final int hashCode() {
        return this.errorDetail.hashCode();
    }

    public final String toString() {
        return this.errorDetail.message;
    }
}
