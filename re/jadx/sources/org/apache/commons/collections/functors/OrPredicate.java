package org.apache.commons.collections.functors;

import java.io.Serializable;
import org.apache.commons.collections.Predicate;

/* JADX INFO: loaded from: classes20.dex */
public final class OrPredicate implements Predicate, Serializable {
    private static final long serialVersionUID = -8791518325735182855L;
    public final Predicate iPredicate1;
    public final Predicate iPredicate2;

    public OrPredicate(Predicate predicate, Predicate predicate2) {
        this.iPredicate1 = predicate;
        this.iPredicate2 = predicate2;
    }

    public static Predicate getInstance(Predicate predicate, Predicate predicate2) {
        if (predicate == null || predicate2 == null) {
            throw new IllegalArgumentException("Predicate must not be null");
        }
        return new OrPredicate(predicate, predicate2);
    }

    @Override // org.apache.commons.collections.Predicate
    public final boolean evaluate(Object obj) {
        return this.iPredicate1.evaluate(obj) || this.iPredicate2.evaluate(obj);
    }
}
