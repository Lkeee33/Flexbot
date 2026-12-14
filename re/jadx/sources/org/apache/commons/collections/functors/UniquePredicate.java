package org.apache.commons.collections.functors;

import java.io.Serializable;
import java.util.HashSet;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class UniquePredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -3319417438027438040L;
    public final HashSet iSet = new HashSet();

    public static Predicate getInstance() {
        return new UniquePredicate();
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        return this.iSet.add(obj);
    }
}
