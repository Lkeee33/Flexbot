package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: classes20.dex */
public class DatabaseObjectNotClosedException extends RuntimeException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f9021s = "Application did not close the cursor or database object that was opened here";

    public DatabaseObjectNotClosedException() {
        super(f9021s);
    }
}
