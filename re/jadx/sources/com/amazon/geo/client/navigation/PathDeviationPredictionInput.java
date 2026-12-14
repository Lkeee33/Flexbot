package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class PathDeviationPredictionInput {
    final ArrayList<PathDeviationPredictionSequenceInput> mSequence;

    public PathDeviationPredictionInput(ArrayList<PathDeviationPredictionSequenceInput> arrayList) {
        this.mSequence = arrayList;
    }

    public ArrayList<PathDeviationPredictionSequenceInput> getSequence() {
        return this.mSequence;
    }

    public String toString() {
        return SavedStateReader$$ExternalSyntheticOutline0.m(new StringBuilder("PathDeviationPredictionInput{mSequence="), this.mSequence, VectorFormat.DEFAULT_SUFFIX);
    }
}
