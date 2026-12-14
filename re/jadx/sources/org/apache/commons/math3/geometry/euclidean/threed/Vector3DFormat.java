package org.apache.commons.math3.geometry.euclidean.threed;

import java.util.Locale;
import org.apache.commons.math3.geometry.VectorFormat;
import org.apache.commons.math3.util.CompositeFormat;

/* JADX INFO: loaded from: classes20.dex */
public class Vector3DFormat extends VectorFormat<Object> {
    public Vector3DFormat() {
        super(CompositeFormat.getDefaultNumberFormat());
    }

    public static Vector3DFormat getInstance() {
        return getInstance(Locale.getDefault());
    }

    public static Vector3DFormat getInstance(Locale locale) {
        return new Vector3DFormat(CompositeFormat.getDefaultNumberFormat(locale));
    }
}
