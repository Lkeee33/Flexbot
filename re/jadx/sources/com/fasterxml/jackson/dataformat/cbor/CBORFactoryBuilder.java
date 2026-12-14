package com.fasterxml.jackson.dataformat.cbor;

import com.fasterxml.jackson.core.TSFBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class CBORFactoryBuilder extends TSFBuilder<CBORFactory, CBORFactoryBuilder> {
    protected int _formatParserFeatures = CBORFactory.DEFAULT_CBOR_PARSER_FEATURE_FLAGS;
    protected int _formatGeneratorFeatures = CBORFactory.DEFAULT_CBOR_GENERATOR_FEATURE_FLAGS;
}
