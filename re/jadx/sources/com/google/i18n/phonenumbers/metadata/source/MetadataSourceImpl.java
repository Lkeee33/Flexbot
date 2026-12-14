package com.google.i18n.phonenumbers.metadata.source;

import com.google.android.play.core.appupdate.zzk;
import com.google.i18n.phonenumbers.MetadataLoader;
import com.google.i18n.phonenumbers.metadata.init.MetadataParser;

/* JADX INFO: loaded from: classes15.dex */
public final class MetadataSourceImpl implements MetadataSource {
    public final BlockingMetadataBootstrappingGuard bootstrappingGuard;
    public final zzk phoneMetadataFileNameProvider;

    public MetadataSourceImpl(zzk zzkVar, MetadataLoader metadataLoader, MetadataParser metadataParser) {
        BlockingMetadataBootstrappingGuard blockingMetadataBootstrappingGuard = new BlockingMetadataBootstrappingGuard(metadataLoader, metadataParser, new CompositeMetadataContainer());
        this.phoneMetadataFileNameProvider = zzkVar;
        this.bootstrappingGuard = blockingMetadataBootstrappingGuard;
    }
}
