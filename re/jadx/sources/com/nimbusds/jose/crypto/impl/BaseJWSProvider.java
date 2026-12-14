package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.jca.JCAContext;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes17.dex */
public abstract class BaseJWSProvider {
    public final Set<JWSAlgorithm> algs;
    public final JCAContext jcaContext = new JCAContext();

    public BaseJWSProvider(Set<JWSAlgorithm> set) {
        Objects.requireNonNull(set);
        this.algs = Collections.unmodifiableSet(set);
    }
}
