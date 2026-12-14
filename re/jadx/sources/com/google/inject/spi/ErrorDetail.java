package com.google.inject.spi;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.inject.internal.Messages;
import com.google.inject.spi.ErrorDetail;
import java.io.Serializable;
import java.util.Collection;
import java.util.Formatter;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes15.dex */
public abstract class ErrorDetail<SelfT extends ErrorDetail<SelfT>> implements Serializable {
    public final Throwable cause;
    public final String message;
    public final ImmutableList<Object> sources;

    public ErrorDetail(String str, List<Object> list, Throwable th) {
        this.message = str;
        this.sources = ImmutableList.copyOf((Collection) list);
        this.cause = th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$format$0(String str) {
        return "[" + Messages.redBold(str) + "]: ";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ErrorDetail)) {
            return false;
        }
        ErrorDetail errorDetail = (ErrorDetail) obj;
        if (this.message.equals(errorDetail.message) && Objects.equal(this.cause, errorDetail.cause)) {
            ImmutableList<Object> immutableList = errorDetail.sources;
            ImmutableList<Object> immutableList2 = this.sources;
            immutableList2.getClass();
            if (Lists.equalsImpl(immutableList2, immutableList)) {
                return true;
            }
        }
        return false;
    }

    public abstract void formatDetail(List<ErrorDetail<?>> list, Formatter formatter);

    public Optional<String> getErrorIdentifier() {
        return Optional.empty();
    }

    public Optional<String> getLearnMoreLink() {
        return Optional.empty();
    }

    public final int hashCode() {
        return Objects.hashCode(this.message, this.cause, this.sources);
    }

    public boolean isMergeable(ErrorDetail<?> errorDetail) {
        return false;
    }

    public abstract ErrorDetail withSources(ImmutableList immutableList);
}
