package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
class MetadataBackendRegistry implements BackendRegistry {
    private static final String BACKEND_KEY_PREFIX = "backend:";
    private static final String TAG = "BackendRegistry";
    public final BackendFactoryProvider backendFactoryProvider;
    public final HashMap backends;
    public final CreationContextFactory creationContextFactory;

    public static class BackendFactoryProvider {
        public final Context applicationContext;
        public Map<String, String> backendProviders = null;

        public BackendFactoryProvider(Context context) {
            this.applicationContext = context;
        }

        private static Bundle getMetadata(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(MetadataBackendRegistry.TAG, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(MetadataBackendRegistry.TAG, "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(MetadataBackendRegistry.TAG, "Application info not found.");
                return null;
            }
        }

        @Nullable
        public final BackendFactory get(String str) {
            Map<String, String> map;
            if (this.backendProviders == null) {
                Bundle metadata = getMetadata(this.applicationContext);
                if (metadata == null) {
                    Log.w(MetadataBackendRegistry.TAG, "Could not retrieve metadata, returning empty list of transport backends.");
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    for (String str2 : metadata.keySet()) {
                        Object obj = metadata.get(str2);
                        if ((obj instanceof String) && str2.startsWith(MetadataBackendRegistry.BACKEND_KEY_PREFIX)) {
                            for (String str3 : ((String) obj).split(",", -1)) {
                                String strTrim = str3.trim();
                                if (!strTrim.isEmpty()) {
                                    map2.put(strTrim, str2.substring(8));
                                }
                            }
                        }
                    }
                    map = map2;
                }
                this.backendProviders = map;
            }
            String str4 = this.backendProviders.get(str);
            if (str4 == null) {
                return null;
            }
            try {
                return (BackendFactory) Class.forName(str4).asSubclass(BackendFactory.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e2) {
                Log.w(MetadataBackendRegistry.TAG, "Class " + str4 + " is not found.", e2);
                return null;
            } catch (IllegalAccessException e3) {
                Log.w(MetadataBackendRegistry.TAG, "Could not instantiate " + str4 + InstructionFileId.DOT, e3);
                return null;
            } catch (InstantiationException e4) {
                Log.w(MetadataBackendRegistry.TAG, "Could not instantiate " + str4 + InstructionFileId.DOT, e4);
                return null;
            } catch (NoSuchMethodException e5) {
                Log.w(MetadataBackendRegistry.TAG, "Could not instantiate ".concat(str4), e5);
                return null;
            } catch (InvocationTargetException e6) {
                Log.w(MetadataBackendRegistry.TAG, "Could not instantiate ".concat(str4), e6);
                return null;
            }
        }
    }

    @Inject
    public MetadataBackendRegistry(Context context, CreationContextFactory creationContextFactory) {
        BackendFactoryProvider backendFactoryProvider = new BackendFactoryProvider(context);
        this.backends = new HashMap();
        this.backendFactoryProvider = backendFactoryProvider;
        this.creationContextFactory = creationContextFactory;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRegistry
    @Nullable
    public final synchronized TransportBackend get(String str) {
        if (this.backends.containsKey(str)) {
            return (TransportBackend) this.backends.get(str);
        }
        BackendFactory backendFactory = this.backendFactoryProvider.get(str);
        if (backendFactory == null) {
            return null;
        }
        CreationContextFactory creationContextFactory = this.creationContextFactory;
        TransportBackend transportBackendCreate = backendFactory.create(CreationContext.create(creationContextFactory.applicationContext, creationContextFactory.wallClock, creationContextFactory.monotonicClock, str));
        this.backends.put(str, transportBackendCreate);
        return transportBackendCreate;
    }
}
