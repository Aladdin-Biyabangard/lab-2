package az.ingress.model.dto.page;

import lombok.AllArgsConstructor;

import java.util.List;
@AllArgsConstructor
public class CustomPage<T> {

    private List<T> content;
    private int page;
    private int size;
}
