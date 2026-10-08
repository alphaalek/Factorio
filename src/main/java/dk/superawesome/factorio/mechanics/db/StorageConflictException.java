package dk.superawesome.factorio.mechanics.db;

public class StorageConflictException extends StorageException {

    public StorageConflictException(Exception ex) {
        super(ex);
    }
}