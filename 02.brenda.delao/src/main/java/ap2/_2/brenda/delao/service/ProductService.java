package ap2._2.brenda.delao.service;

import ap2._2.brenda.delao.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();

    Mono<Product> findById(Long id);

    Mono<Product> save(Product product);

    Mono<Product> update(Product product);

    Mono<Product> delete(Long id);

    Mono<Product> activate(Long id);
    
}