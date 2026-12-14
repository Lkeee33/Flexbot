package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class IdentityPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -89901658494523293L;
    public final Object iValue;

    public IdentityPredicate(Object obj) {
        this.iValue = obj;
    }

    public static Predicate getInstance(Object obj) {
        return obj == null ? NullPredicate.INSTANCE : new IdentityPredicate(obj);
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        return this.iValue == obj;
    }
}
