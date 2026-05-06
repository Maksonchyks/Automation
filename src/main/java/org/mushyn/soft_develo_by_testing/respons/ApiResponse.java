package org.mushyn.soft_develo_by_testing.respons;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class ApiResponse
    @version 1.0.0
    @since 15.04.2026 - 20.45
*/

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;


@Data
@NoArgsConstructor
@SuperBuilder
public class ApiResponse<M extends BaseMetaData, D> {

    private M meta;

    private List<D> data = new ArrayList<>();

    public ApiResponse(M meta, List<D> data) {
        this.meta = meta;
        this.data = data != null ? data : new ArrayList<>();
    }

    public ApiResponse(M meta, D data) {
        this.meta = meta;
        this.data = new ArrayList<>();
        if (data != null) {
            this.data.add(data);
        }
    }
}
