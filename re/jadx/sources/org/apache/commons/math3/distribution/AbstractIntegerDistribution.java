package org.apache.commons.math3.distribution;

import java.io.Serializable;
import org.apache.commons.math3.random.RandomDataImpl;
import org.apache.commons.math3.random.RandomGenerator;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractIntegerDistribution implements Serializable {
    private static final long serialVersionUID = -1146319659338487221L;
    public final RandomGenerator random;

    @Deprecated
    public AbstractIntegerDistribution() {
        new RandomDataImpl();
        this.random = null;
    }

    public AbstractIntegerDistribution(RandomGenerator randomGenerator) {
        new RandomDataImpl();
        this.random = randomGenerator;
    }
}
