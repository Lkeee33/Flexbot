package org.slf4j.helpers;

import org.slf4j.ILoggerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: loaded from: classes21.dex */
public class SubstituteServiceProvider implements SLF4JServiceProvider {
    public final SubstituteLoggerFactory loggerFactory = new SubstituteLoggerFactory();
    public final BasicMDCAdapter mdcAdapter;

    public SubstituteServiceProvider() {
        new BasicMarkerFactory();
        this.mdcAdapter = new BasicMDCAdapter();
    }

    @Override // org.slf4j.spi.SLF4JServiceProvider
    public final ILoggerFactory getLoggerFactory() {
        return this.loggerFactory;
    }

    @Override // org.slf4j.spi.SLF4JServiceProvider
    public final MDCAdapter getMDCAdapter() {
        return this.mdcAdapter;
    }

    @Override // org.slf4j.spi.SLF4JServiceProvider
    public final String getRequestedApiVersion() {
        throw new UnsupportedOperationException();
    }
}
