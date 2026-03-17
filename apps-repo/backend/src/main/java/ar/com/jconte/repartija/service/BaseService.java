package ar.com.jconte.repartija.service;

import java.util.List;
import java.util.function.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class BaseService<T, ID> {
    protected abstract JpaRepository<T, ID> getRepository();

    protected abstract Supplier<? extends RuntimeException> notFoundException();

    public List<T> getAll() {
        return getRepository().findAll();
    }

    public T getById(ID id) {
        return getRepository().findById(id).orElseThrow(notFoundException());
    }
}
