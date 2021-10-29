package ir.aliakbar.store.data.repository;

public interface RepositoryCallback<T> {
    void onComplete(Result<T> result);
}
