package org.springframework.samples.petclinic.customers.web.mapper;

public interface Mapper<R, E> {
    E map(R request);

    E map(R request, E response);
}
