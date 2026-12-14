package lombok.launch;

import javax.annotation.processing.AbstractProcessor;

/* JADX INFO: loaded from: classes20.dex */
public class AnnotationProcessorHider$AnnotationProcessor extends AbstractProcessor {
    public AnnotationProcessorHider$AnnotationProcessor() {
        createWrappedInstance();
    }

    private static AbstractProcessor createWrappedInstance() {
        try {
            return (AbstractProcessor) Main.getShadowClassLoader().loadClass("lombok.core.AnnotationProcessor").getDeclaredConstructor(null).newInstance(null);
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw ((Error) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw new RuntimeException(th);
        }
    }
}
