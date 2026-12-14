package org.tensorflow.lite;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes21.dex */
public class InterpreterApi$Options {
    public Boolean useXNNPACK;
    public final TfLiteRuntime runtime = TfLiteRuntime.FROM_APPLICATION_ONLY;
    public int numThreads = -1;
    public final ArrayList delegates = new ArrayList();
    public final ArrayList delegateFactories = new ArrayList();

    public enum TfLiteRuntime {
        FROM_APPLICATION_ONLY,
        FROM_SYSTEM_ONLY,
        PREFER_SYSTEM_OVER_APPLICATION
    }
}
