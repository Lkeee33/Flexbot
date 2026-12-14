package com.google.i18n.phonenumbers.metadata.source;

import com.google.i18n.phonenumbers.MetadataLoader;
import com.google.i18n.phonenumbers.Phonemetadata$PhoneMetadata;
import com.google.i18n.phonenumbers.internal.GeoEntityUtility;
import com.google.i18n.phonenumbers.metadata.init.ClassPathResourceMetadataLoader;
import com.google.i18n.phonenumbers.metadata.init.MetadataParser;
import com.google.i18n.phonenumbers.metadata.source.MetadataContainer;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes15.dex */
public final class BlockingMetadataBootstrappingGuard<T extends MetadataContainer> {
    public final ConcurrentHashMap loadedFiles = new ConcurrentHashMap();
    public final CompositeMetadataContainer metadataContainer;
    public final MetadataLoader metadataLoader;
    public final MetadataParser metadataParser;

    public BlockingMetadataBootstrappingGuard(MetadataLoader metadataLoader, MetadataParser metadataParser, CompositeMetadataContainer compositeMetadataContainer) {
        this.metadataLoader = metadataLoader;
        this.metadataParser = metadataParser;
        this.metadataContainer = compositeMetadataContainer;
    }

    public final T getOrBootstrap(String str) {
        if (!this.loadedFiles.containsKey(str)) {
            synchronized (this) {
                try {
                    if (!this.loadedFiles.containsKey(str)) {
                        try {
                            for (Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata : this.metadataParser.parse(((ClassPathResourceMetadataLoader) this.metadataLoader).loadMetadata(str))) {
                                CompositeMetadataContainer compositeMetadataContainer = this.metadataContainer;
                                MapBackedMetadataContainer<String> mapBackedMetadataContainer = compositeMetadataContainer.metadataByRegionCode;
                                if (GeoEntityUtility.isGeoEntity(mapBackedMetadataContainer.keyProvider.getKeyOf(phonemetadata$PhoneMetadata))) {
                                    mapBackedMetadataContainer.accept(phonemetadata$PhoneMetadata);
                                } else {
                                    compositeMetadataContainer.metadataByCountryCode.accept(phonemetadata$PhoneMetadata);
                                }
                            }
                            this.loadedFiles.put(str, str);
                        } catch (IllegalArgumentException | IllegalStateException e2) {
                            throw new IllegalStateException("Failed to read file " + str, e2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.metadataContainer;
    }
}
