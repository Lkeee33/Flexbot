package com.amazon.device.crashmanager.processor;

import com.amazon.device.crashmanager.Artifact;
import com.amazon.device.utils.det.DetUtil;
import java.io.BufferedReader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
class DefaultArtifactProcessor extends AbstractDetArtifactProcessor {
    public DefaultArtifactProcessor(DetUtil detUtil, String str, Map<String, String> map) {
        super(detUtil, str, map);
    }

    @Override // com.amazon.device.crashmanager.processor.AbstractDetArtifactProcessor
    public void addSpecificHeaders(Artifact artifact, BufferedReader bufferedReader, Writer writer, String str) throws Exception {
    }

    @Override // com.amazon.device.crashmanager.processor.AbstractDetArtifactProcessor, com.amazon.device.crashmanager.processor.ArtifactProcessor
    public boolean canProcessTag(String str) {
        return true;
    }
}
