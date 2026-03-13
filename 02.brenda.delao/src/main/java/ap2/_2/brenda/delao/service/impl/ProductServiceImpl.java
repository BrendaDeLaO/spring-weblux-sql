package ap2._2.brenda.delao.service.impl;

import ap2._2.brenda.delao.model.Product;
import ap2._2.brenda.delao.repository.ProductRepository;
import ap2._2.brenda.delao.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Flux<Product> findAll() {
        log.info("Mostrando datos");
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> findById(Long id) {
        log.info("Mostrando datos por ID ");
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        log.info("Registrando datos " + product.toString());
        product.setState("A");
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> update(Product product) {
        log.info("Actualizando datos " + product.toString());
        product.setState("A");
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> delete(Long id) {
        log.info("Eliminando lógicamente producto con ID: " + id);
        return productRepository.findById(id)
                .flatMap(product -> {
                    product.setState("I");
                    return productRepository.save(product);
                });
    }

    @Override
    public Mono<Product> activate(Long id) {
        log.info("Activando producto con ID: " + id);
        return productRepository.findById(id)
                .flatMap(product -> {
                    product.setState("A");
                    return productRepository.save(product);
                });
    }

}
