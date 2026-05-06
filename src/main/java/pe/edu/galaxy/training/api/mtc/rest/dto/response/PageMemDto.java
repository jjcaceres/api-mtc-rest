package pe.edu.galaxy.training.api.mtc.rest.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class PageMemDto<T> {
    private List<T> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;

    public PageMemDto(List<T> allElements, int pageNumber, int pageSize) {
        this.totalElements = allElements.size();
        this.pageSize = pageSize;
        this.pageNumber = pageNumber;
        this.totalPages = (int) Math.ceil((double) totalElements / pageSize);

        int fromIndex = pageNumber * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, allElements.size());
        this.content = (fromIndex >= allElements.size())
                ? List.of()
                : allElements.subList(fromIndex, toIndex);
    }
}
