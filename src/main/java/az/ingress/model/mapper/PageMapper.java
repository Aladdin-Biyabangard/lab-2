package az.ingress.model.mapper;

import az.ingress.model.dto.page.CustomPage;
import org.springframework.data.domain.Page;

import java.util.function.Function;

public enum PageMapper {
    PAGE_MAPPER;

    public <E, D> CustomPage<D> toCustomPage(Page<E> data, Function<E, D> mapperFunction) {
        return new CustomPage<>(
                data.stream().map(mapperFunction).toList(),
                data.getNumber(),
                data.getSize()
        );
    }
}
