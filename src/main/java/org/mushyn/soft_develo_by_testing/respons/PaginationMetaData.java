package org.mushyn.soft_develo_by_testing.respons;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class PaginationMetaData
    @version 1.0.0
    @since 15.04.2026 - 21.36
*/

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class PaginationMetaData extends BaseMetaData {
    private int number;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean isFirst;
    private boolean isLast;

}
