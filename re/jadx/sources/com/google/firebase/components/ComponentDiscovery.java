package com.google.firebase.components;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.firebase.inject.Provider;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes14.dex */
public final class ComponentDiscovery<T> {
    private static final String COMPONENT_KEY_PREFIX = "com.google.firebase.components:";
    private static final String COMPONENT_SENTINEL_VALUE = "com.google.firebase.components.ComponentRegistrar";
    static final String TAG = "ComponentDiscovery";
    public final T context;
    public final MetadataRegistrarNameRetriever retriever;

    public static class MetadataRegistrarNameRetriever {
        public final Class<? extends Service> discoveryService;

        public MetadataRegistrarNameRetriever(Class cls) {
            this.discoveryService = cls;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public ComponentDiscovery(Context context, MetadataRegistrarNameRetriever metadataRegistrarNameRetriever) {
        this.context = context;
        this.retriever = metadataRegistrarNameRetriever;
    }

    public static ComponentDiscovery<Context> forContext(Context context, Class<? extends Service> cls) {
        return new ComponentDiscovery<>(context, new MetadataRegistrarNameRetriever(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static ComponentRegistrar instantiate(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new InvalidRegistrarException("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
        } catch (ClassNotFoundException unused) {
            FloatFloatMap$$ExternalSyntheticOutline0.m("Class ", str, " is not an found.", TAG);
            return null;
        } catch (IllegalAccessException e2) {
            throw new InvalidRegistrarException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Could not instantiate ", str, InstructionFileId.DOT), e2);
        } catch (InstantiationException e3) {
            throw new InvalidRegistrarException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Could not instantiate ", str, InstructionFileId.DOT), e3);
        } catch (NoSuchMethodException e4) {
            throw new InvalidRegistrarException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Could not instantiate ", str), e4);
        } catch (InvocationTargetException e5) {
            throw new InvalidRegistrarException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Could not instantiate ", str), e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList discoverLazy() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.context;
        Class<? extends Service> cls = this.retriever.discoveryService;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w(TAG, "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, cls), 128);
                if (serviceInfo == null) {
                    Log.w(TAG, cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w(TAG, "Application info not found.");
        }
        if (bundle == null) {
            Log.w(TAG, "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if (COMPONENT_SENTINEL_VALUE.equals(bundle.get(str)) && str.startsWith(COMPONENT_KEY_PREFIX)) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        for (final String str2 : arrayList) {
            arrayList2.add(new Provider() { // from class: com.google.firebase.components.ComponentDiscovery$$ExternalSyntheticLambda0
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return ComponentDiscovery.instantiate(str2);
                }
            });
        }
        return arrayList2;
    }
}
