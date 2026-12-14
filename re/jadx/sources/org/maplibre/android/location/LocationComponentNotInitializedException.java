package org.maplibre.android.location;

/* JADX INFO: loaded from: classes21.dex */
public final class LocationComponentNotInitializedException extends RuntimeException {
    public LocationComponentNotInitializedException() {
        super("The LocationComponent has to be activated with one of the LocationComponent#activateLocationComponent overloads before any other methods are invoked.");
    }
}
