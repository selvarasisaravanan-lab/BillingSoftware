package in.bushansirgur1.BillingSoftware.service;

import in.bushansirgur1.BillingSoftware.io.CategoryRequest;
import in.bushansirgur1.BillingSoftware.io.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryResponse add(CategoryRequest request);
    List<CategoryResponse> read();

    void delete(String categoryId);
}
