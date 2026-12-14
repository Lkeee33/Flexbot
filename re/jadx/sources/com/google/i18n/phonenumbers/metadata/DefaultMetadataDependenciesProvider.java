package com.google.i18n.phonenumbers.metadata;

import com.google.android.play.core.appupdate.zzk;
import com.google.i18n.phonenumbers.metadata.init.ClassPathResourceMetadataLoader;
import com.google.i18n.phonenumbers.metadata.init.MetadataParser;
import com.google.i18n.phonenumbers.metadata.source.CompositeMetadataContainer;
import com.google.i18n.phonenumbers.metadata.source.MapBackedMetadataContainer;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes15.dex */
public final class DefaultMetadataDependenciesProvider {
    private static final DefaultMetadataDependenciesProvider INSTANCE = new DefaultMetadataDependenciesProvider();
    public final MetadataParser metadataParser = MetadataParser.newLenientParser();
    public final ClassPathResourceMetadataLoader metadataLoader = new ClassPathResourceMetadataLoader();
    public final zzk phoneNumberMetadataFileNameProvider = new zzk("/com/google/i18n/phonenumbers/data/PhoneNumberMetadataProto");

    private DefaultMetadataDependenciesProvider() {
        new CompositeMetadataContainer();
        new ConcurrentHashMap();
        "/com/google/i18n/phonenumbers/data/ShortNumberMetadataProto".concat("_");
        MapBackedMetadataContainer.byRegionCode();
        new ConcurrentHashMap();
        "/com/google/i18n/phonenumbers/data/PhoneNumberAlternateFormatsProto".concat("_");
        MapBackedMetadataContainer.byCountryCallingCode();
        new ConcurrentHashMap();
    }

    public static DefaultMetadataDependenciesProvider getInstance() {
        return INSTANCE;
    }
}
