package dagger.internal;

import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public final class ThrowingErrorHandler implements Linker.ErrorHandler {
    @Override // dagger.internal.Linker.ErrorHandler
    public void handleErrors(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("Errors creating object graph:");
        for (String str : list) {
            sb.append("\n  ");
            sb.append(str);
        }
        throw new IllegalStateException(sb.toString());
    }
}
