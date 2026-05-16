package com.shilpakala.showcase.repository;

/**
 * Persists user-uploaded sculptures.
 *
 * Storage layout (inside the app's private internal storage):
 *  filesDir/
 *    user_sculptures.json     ← serialized List<Sculpture>
 *    uploads/<uuid>.jpg       ← copied user photos
 *
 * The full file path of each saved photo (prefixed with file://) is written
 * back into [Sculpture.imageUrl] so Glide loads it transparently in the
 * existing gallery / detail screens — no change required downstream.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J`\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0086@\u00a2\u0006\u0002\u0010 J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\"H\u0086@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\n\u00a8\u0006)"}, d2 = {"Lcom/shilpakala/showcase/repository/UserSculptureStore;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "gson", "Lcom/google/gson/Gson;", "jsonFile", "Ljava/io/File;", "getJsonFile", "()Ljava/io/File;", "jsonFile$delegate", "Lkotlin/Lazy;", "uploadsDir", "getUploadsDir", "uploadsDir$delegate", "add", "Lcom/shilpakala/showcase/models/Sculpture;", "title", "", "description", "artist", "region", "material", "style", "heightCm", "", "price", "", "currency", "sourceImage", "Landroid/net/Uri;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Double;Ljava/lang/String;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class UserSculptureStore {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy jsonFile$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy uploadsDir$delegate = null;
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String FILE_NAME = "user_sculptures.json";
    @org.jetbrains.annotations.NotNull()
    @java.lang.Deprecated()
    public static final java.lang.String UPLOADS_DIR = "uploads";
    @org.jetbrains.annotations.NotNull()
    private static final com.shilpakala.showcase.repository.UserSculptureStore.Companion Companion = null;
    
    public UserSculptureStore(@org.jetbrains.annotations.NotNull()
    android.content.Context appContext) {
        super();
    }
    
    private final java.io.File getJsonFile() {
        return null;
    }
    
    private final java.io.File getUploadsDir() {
        return null;
    }
    
    /**
     * Returns all user-added sculptures, newest first.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object loadAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.shilpakala.showcase.models.Sculpture>> $completion) {
        return null;
    }
    
    /**
     * Copies the picked image (referenced by content [uri]) into internal
     * storage and writes the new sculpture record. Returns the saved
     * [Sculpture] (with [Sculpture.imageUrl] pointing at the local file).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object add(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String artist, @org.jetbrains.annotations.NotNull()
    java.lang.String region, @org.jetbrains.annotations.NotNull()
    java.lang.String material, @org.jetbrains.annotations.NotNull()
    java.lang.String style, int heightCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double price, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    android.net.Uri sourceImage, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.shilpakala.showcase.models.Sculpture> $completion) {
        return null;
    }
    
    /**
     * Removes a user sculpture by id (and its photo file). No-op for bundled ids.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object remove(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/shilpakala/showcase/repository/UserSculptureStore$Companion;", "", "()V", "FILE_NAME", "", "UPLOADS_DIR", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
    }
}